/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Defence;

import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import javax.swing.JButton;

/**
 *
 * @author warun
 */
public class Helicopter extends SuperDefence {
    
    private JButton btnShoot;
    private JButton btnMissile;
    private JButton btnLaser;
    
    
    private Strength currentStrength = Strength.CLOSED; 
    
    public Helicopter(){
        super("Helicopter");
        
        btnShoot = new JButton("Shoot");
        btnShoot.setBounds(20, 50, 150, 30);
        add(btnShoot);
        
        btnMissile = new JButton("Missile");
        btnMissile.setBounds(180, 50, 150, 30);
        add(btnMissile);
        
        btnLaser = new JButton("Laser");
        btnLaser.setBounds(20, 90, 150, 30);
        add(btnLaser);
        
        
        btnShoot.addActionListener(e -> {
            int currentAmmo = (int) spnrAmmo.getValue();
            if (currentAmmo > 0) spnrAmmo.setValue(currentAmmo - 1);
        });
        
        btnMissile.addActionListener(e -> {
            int currentAmmo = (int) spnrAmmo.getValue();
            if (currentAmmo >= 10) spnrAmmo.setValue(currentAmmo - 10);
        });
        
        btnLaser.addActionListener(e -> {
            int currentAmmo = (int) spnrAmmo.getValue();
            if (currentAmmo >= 5) spnrAmmo.setValue(currentAmmo - 5);
        });

        
        chkPosition.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                
                updateButtons(); 
            }
        });
        
        
        updateButtons();
        
        applyMilitaryTheme();
        setVisible(true);
    }
    
    
    @Override
    public void setStrength(Strength strength) {
        this.currentStrength = strength;
        
        updateButtons();
        
       
        if (strength == Strength.CLOSED) {
            spnrSoldier.setValue(0);
            spnrAmmo.setValue(0);
            sliderPosition.setValue(0); 
        } 
        else if (strength == Strength.LOW) {
            spnrSoldier.setValue(50);  
            spnrAmmo.setValue(100);    
            sliderPosition.setValue(20);
        }
        else if (strength == Strength.MEDIUM) {
            spnrSoldier.setValue(250); 
            spnrAmmo.setValue(500);   
            sliderPosition.setValue(60); 
        }
        else if (strength == Strength.HIGH || strength == Strength.STRONG) {
            spnrSoldier.setValue(500);  
            spnrAmmo.setValue(1000);   
            sliderPosition.setValue(100); 
        }
    }
    
    
    private void updateButtons() {
        
        boolean isPositioned = chkPosition.isSelected();
        
        
        if (currentStrength == Strength.CLOSED) {
            btnShoot.setEnabled(false);
            btnMissile.setEnabled(false);
            btnLaser.setEnabled(false);
            return; 
        }
        
       
        btnShoot.setEnabled(true);

        
        boolean strengthForMissile = (currentStrength == Strength.MEDIUM || 
                                      currentStrength == Strength.HIGH || 
                                      currentStrength == Strength.STRONG);
                                      
        if (isPositioned && strengthForMissile) {
            btnMissile.setEnabled(true);
        } else {
            btnMissile.setEnabled(false);
        }

       
        boolean strengthForLaser = (currentStrength == Strength.HIGH || 
                                    currentStrength == Strength.STRONG);
                                     
        if (isPositioned && strengthForLaser) {
            btnLaser.setEnabled(true);
        } else {
            btnLaser.setEnabled(false);
        }
    }
}
