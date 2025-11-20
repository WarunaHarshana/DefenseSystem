/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Defence;

import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import javax.swing.*;


/**
 *
 * @author warun
 */
public class Submarine extends SuperDefence {

    private JButton btnShoot;
    private JButton btnSonar;
    private JButton btnTomahawk;
    private JButton btnTrident;
    
    private JLabel lblEnergy;
    private JLabel lblOxigen;
    private JSlider sliderEnergy;
    private JSlider sliderOxigen;
    
    // 1. Strength variable
    private Strength currentStrength = Strength.CLOSED;

    public Submarine() {
        super("Submarine");

        sliderPosition.setVisible(false); 

        btnShoot = new JButton("Shoot");
        btnShoot.setBounds(20, 50, 150, 30);
        add(btnShoot);

        btnSonar = new JButton("Sonar Operation");
        btnSonar.setBounds(180, 50, 150, 30);
        add(btnSonar);

        btnTomahawk = new JButton("Tomahawk Missile");
        btnTomahawk.setBounds(20, 90, 150, 30);
        add(btnTomahawk);

        btnTrident = new JButton("Trident-2 Missile");
        btnTrident.setBounds(180, 90, 150, 30);
        add(btnTrident);

        
        lblEnergy = new JLabel("Energy");
        lblEnergy.setBounds(400, 115, 80, 20); 
        add(lblEnergy);
        
        lblOxigen = new JLabel("Oxigen");
        lblOxigen.setBounds(480, 115, 80, 20); 
        add(lblOxigen);
        
        sliderEnergy = new JSlider(JSlider.VERTICAL, 0, 100, 100);
        sliderEnergy.setBounds(400, 140, 60, 200); 
        sliderEnergy.setMajorTickSpacing(20);
        sliderEnergy.setMinorTickSpacing(10);
        sliderEnergy.setPaintTicks(true);
        sliderEnergy.setPaintLabels(true);
        add(sliderEnergy);
        
        sliderOxigen = new JSlider(JSlider.VERTICAL, 0, 100, 100);
        sliderOxigen.setBounds(480, 140, 60, 200); 
        sliderOxigen.setMajorTickSpacing(20);
        sliderOxigen.setMinorTickSpacing(10);
        sliderOxigen.setPaintTicks(true);
        sliderOxigen.setPaintLabels(true); 
        add(sliderOxigen);
        
        areaMsg.setBounds(20, 160, 360, 160); 
        txtMsg.setBounds(20, 330, 260, 30);   
        btnSend.setBounds(290, 330, 80, 30);  

        
        btnShoot.addActionListener(e -> {
            int currentAmmo = (int) spnrAmmo.getValue();
            if (currentAmmo > 0) spnrAmmo.setValue(currentAmmo - 1);
        });
        
        btnTomahawk.addActionListener(e -> {
            int currentAmmo = (int) spnrAmmo.getValue();
            if (currentAmmo >= 15) spnrAmmo.setValue(currentAmmo - 15);
        });
        
        btnTrident.addActionListener(e -> {
            int currentAmmo = (int) spnrAmmo.getValue();
            if (currentAmmo >= 10) spnrAmmo.setValue(currentAmmo - 10);
        });
        
        
        chkPosition.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                updateButtons(); 
            }
        });
        
     
        javax.swing.event.ChangeListener subChangeListener = new javax.swing.event.ChangeListener() {
            @Override
            public void stateChanged(javax.swing.event.ChangeEvent e) {
                if (mainController != null) {
                    int sCount = (int) spnrSoldier.getValue();
                    int aCount = (int) spnrAmmo.getValue();
                    int energy = sliderEnergy.getValue(); 
                    mainController.updateStats(getTitle(), sCount, aCount, energy);
                }
            }
        };
        sliderEnergy.addChangeListener(subChangeListener);
        sliderOxigen.addChangeListener(subChangeListener);
        
        
        updateButtons();
        
        applyMilitaryTheme();
        
        setVisible(true);
    }
    
    @Override
    public void sendMyDetails() {
        if (mainController != null) { 
            int sCount = (int) spnrSoldier.getValue();
            int aCount = (int) spnrAmmo.getValue();
            int energy = sliderEnergy.getValue(); 
            mainController.updateStats(getTitle(), sCount, aCount, energy);
        }
    }
    
    
    @Override
    public void setStrength(Strength strength) {
        this.currentStrength = strength;
        updateButtons();

        if (strength == Strength.CLOSED) {
            spnrSoldier.setValue(0);
            spnrAmmo.setValue(0);
            sliderEnergy.setValue(0);  
            sliderOxigen.setValue(0);  
        } 
        else if (strength == Strength.LOW) {
            spnrSoldier.setValue(50);
            spnrAmmo.setValue(100);
            sliderEnergy.setValue(20);
            sliderOxigen.setValue(20);
        }
        else if (strength == Strength.MEDIUM) {
            spnrSoldier.setValue(250);
            spnrAmmo.setValue(500);
            sliderEnergy.setValue(60);
            sliderOxigen.setValue(60);
        }
        else if (strength == Strength.HIGH || strength == Strength.STRONG) {
            spnrSoldier.setValue(500);
            spnrAmmo.setValue(1000);
            sliderEnergy.setValue(100); 
            sliderOxigen.setValue(100); 
        }
    }
    
   
    private void updateButtons() {
        boolean isPositioned = chkPosition.isSelected();
       
        if (currentStrength == Strength.CLOSED) {
            btnShoot.setEnabled(false);
            btnSonar.setEnabled(false);
            btnTomahawk.setEnabled(false);
            btnTrident.setEnabled(false);
            return; 
        }
        
        
        btnShoot.setEnabled(true);
        btnSonar.setEnabled(true);

       
        boolean strengthForTomahawk = (currentStrength == Strength.MEDIUM || 
                                       currentStrength == Strength.HIGH || 
                                       currentStrength == Strength.STRONG);
                                      
        if (isPositioned && strengthForTomahawk) {
            btnTomahawk.setEnabled(true);
        } else {
            btnTomahawk.setEnabled(false);
        }

        
        boolean strengthForTrident = (currentStrength == Strength.HIGH || 
                                      currentStrength == Strength.STRONG);
                                     
        if (isPositioned && strengthForTrident) {
            btnTrident.setEnabled(true);
        } else {
            btnTrident.setEnabled(false);
        }
    }
}
