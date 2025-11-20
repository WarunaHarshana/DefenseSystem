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
public class Tank extends SuperDefence {
    
    private JButton btnShoot;
    private JButton btnMissile;
    private JButton btnRedar;
    private JButton btnRotateShoot;
    
    
    private Strength currentStrength = Strength.CLOSED; 
    
    public Tank(){
        super("Tank");
        
        btnShoot = new JButton("Shoot");
        btnShoot.setBounds(20, 50, 150, 30);
        add(btnShoot);
        
        btnMissile = new JButton("Missile Operation");
        btnMissile.setBounds(180, 50, 150, 30);
        add(btnMissile);
        
        btnRedar = new JButton("Redar Operation");
        btnRedar.setBounds(20, 90, 150, 30);
        add(btnRedar);
        
        btnRotateShoot = new JButton("Rotate Shoot");
        btnRotateShoot.setBounds(180, 90, 150, 30);
        add(btnRotateShoot);
        
       
        
        btnShoot.addActionListener(e -> {
            int currentAmmo = (int) spnrAmmo.getValue();
            if (currentAmmo > 0) spnrAmmo.setValue(currentAmmo - 1);
        });
        
        btnMissile.addActionListener(e -> {
            int currentAmmo = (int) spnrAmmo.getValue();
            if (currentAmmo >= 10) spnrAmmo.setValue(currentAmmo - 10);
        });
        
        btnRotateShoot.addActionListener(e -> { 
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
            btnRedar.setEnabled(false);
            btnRotateShoot.setEnabled(false);
            return; 
        }
        
        
        btnShoot.setEnabled(true);
        btnRedar.setEnabled(true);

        
        boolean strengthForMissile = (currentStrength == Strength.MEDIUM || 
                                      currentStrength == Strength.HIGH || 
                                      currentStrength == Strength.STRONG);
                                      
        if (isPositioned && strengthForMissile) {
            btnMissile.setEnabled(true);
        } else {
            btnMissile.setEnabled(false);
        }

       
        boolean strengthForRotate = (currentStrength == Strength.HIGH || 
                                     currentStrength == Strength.STRONG);
                                     
        if (isPositioned && strengthForRotate) {
            btnRotateShoot.setEnabled(true);
        } else {
            btnRotateShoot.setEnabled(false);
        }
    }
}