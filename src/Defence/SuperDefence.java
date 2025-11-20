/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Defence;

/**
 *
 * @author warun
 */

import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import javax.swing.*;

public abstract class SuperDefence extends JFrame implements Observer {
    
    protected JButton btnSend;
    protected JTextField txtMsg;
    protected JTextArea areaMsg;
    protected JLabel lblAreaMsg;
    protected JSpinner spnrSoldier;
    protected JSpinner spnrAmmo;
    protected JCheckBox chkPosition;
    protected JLabel lblSoldier;
    protected JLabel lblAmmo;
    protected JSlider sliderPosition;
    
    protected MainController mainController;
    
    public SuperDefence(String name){
    
        super(name);
        
        setSize(640, 420);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        setLayout(null);
        
        lblAreaMsg = new JLabel("Area Not Cleared");
        lblAreaMsg.setBounds(20, 20, 150, 20);
        add(lblAreaMsg);
        
        txtMsg = new JTextField();
        txtMsg.setBounds(20, 330, 400, 30);
        add(txtMsg);
        
        btnSend = new JButton("Send");
        btnSend.setBounds(430, 330, 100, 30);
        add(btnSend);
        
        areaMsg = new JTextArea();
        areaMsg.setBounds(20, 160, 520, 160);
        areaMsg.setEditable(false);
        areaMsg.setBackground(java.awt.Color.BLACK);
        areaMsg.setForeground(java.awt.Color.GREEN);
        areaMsg.setFont(new java.awt.Font("Courier New", java.awt.Font.BOLD, 14));
        areaMsg.setBorder(javax.swing.BorderFactory.createLineBorder(java.awt.Color.GREEN));
        add(areaMsg);
        
        lblSoldier = new JLabel("Soldier Count");
        lblSoldier.setBounds(350, 20, 130, 20);
        add(lblSoldier);
        
        SpinnerNumberModel soldierModel = new SpinnerNumberModel(0, 0, 500, 1);
        spnrSoldier = new JSpinner(soldierModel);
        spnrSoldier.setBounds(490, 20, 60, 20);
        add(spnrSoldier);
        
        lblAmmo = new JLabel("Ammo Count");
        lblAmmo.setBounds(350, 50, 130, 20);
        add(lblAmmo);
        
        SpinnerNumberModel ammoModel = new SpinnerNumberModel(0, 0, 1000, 1);
        spnrAmmo = new JSpinner(ammoModel);
        spnrAmmo.setBounds(490, 50, 60, 20);
        add(spnrAmmo);
        
        chkPosition = new JCheckBox("Position");
        chkPosition.setBounds(350, 80, 130, 20);
        add(chkPosition);
        
        sliderPosition = new JSlider(JSlider.VERTICAL, 0, 100, 0);
        sliderPosition.setMajorTickSpacing(20);
        sliderPosition.setMinorTickSpacing(10); 
        sliderPosition.setPaintTicks(true);
        sliderPosition.setPaintLabels(true); 
        sliderPosition.setBounds(560, 20, 50, 350);
        add(sliderPosition);
        
        btnSend.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                String msgContent = txtMsg.getText(); 
                
                if (!msgContent.isEmpty()) {
                    areaMsg.append("Me: " + msgContent + "\n"); 
                    
                    
                    String msgToSend = getTitle() + ": " + msgContent;
                    if (mainController != null) {
                        mainController.receiveMessage(msgToSend);
                    }
                    
                    txtMsg.setText(""); 
                }
            }
        });
        
        
        javax.swing.event.ChangeListener changeListener = new javax.swing.event.ChangeListener() {
            @Override
            public void stateChanged(javax.swing.event.ChangeEvent e) {
                if (mainController != null) {
                    
                    int sCount = (int) spnrSoldier.getValue();
                    int aCount = (int) spnrAmmo.getValue();
                    int fuel = sliderPosition.getValue(); 
                   
                    mainController.updateStats(getTitle(), sCount, aCount, fuel);
                }
            }
        };
        
        spnrSoldier.addChangeListener(changeListener);
        spnrAmmo.addChangeListener(changeListener);
        sliderPosition.addChangeListener(changeListener);
        
        
        chkPosition.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                boolean isPositioned = chkPosition.isSelected();
                
            }
        });
        
     
        
        
    }
    
    
    @Override
    public void updateArea(boolean isCleared){
    
        if (isCleared) {
            
            lblAreaMsg.setText("Area Cleared");
        }else{
            lblAreaMsg.setText("Area Not Cleared");
        }
    }
    
    @Override
    public void sendMsg(String msg){
    
        areaMsg.append(msg+"\n");
    }
    
    public void setMainController(MainController controller) {
        this.mainController = controller;
    }
    
    @Override
    public void sendMyDetails() {
        
        if (mainController != null) {
            int sCount = (int) spnrSoldier.getValue();
            int aCount = (int) spnrAmmo.getValue();
            int fuel = sliderPosition.getValue();
            
            mainController.updateStats(getTitle(), sCount, aCount, fuel);
        }
    }
    
    
    public void applyMilitaryTheme() {
        java.awt.Color darkBg = new java.awt.Color(25, 35, 25); 
        java.awt.Color brightGreen = new java.awt.Color(0, 255, 0); 
        java.awt.Color buttonBg = new java.awt.Color(40, 60, 40); 
        java.awt.Font myFont = new java.awt.Font("Courier New", java.awt.Font.BOLD, 13); 

        getContentPane().setBackground(darkBg);

        for (java.awt.Component c : getContentPane().getComponents()) {
            c.setFont(myFont);

            if (c instanceof javax.swing.JLabel) {
                c.setForeground(brightGreen);
            } 
            else if (c instanceof javax.swing.JButton) {
                c.setBackground(buttonBg);
                c.setForeground(java.awt.Color.WHITE);
                ((javax.swing.JButton) c).setFocusPainted(false);
                ((javax.swing.JButton) c).setBorder(javax.swing.BorderFactory.createLineBorder(brightGreen));
            } 
            else if (c instanceof javax.swing.JTextArea || c instanceof javax.swing.JTextField) {
                c.setBackground(java.awt.Color.BLACK);
                c.setForeground(brightGreen);
                ((javax.swing.JComponent) c).setBorder(javax.swing.BorderFactory.createLineBorder(brightGreen));
            }
            else if (c instanceof javax.swing.JCheckBox) {
                c.setBackground(darkBg);
                c.setForeground(brightGreen);
            }
            
            else if (c instanceof javax.swing.JSlider) {
                javax.swing.JSlider slider = (javax.swing.JSlider) c;
                slider.setBackground(darkBg);
                slider.setForeground(java.awt.Color.WHITE); 
                
                
                java.util.Dictionary labelTable = slider.getLabelTable();
                if (labelTable != null) {
                    java.util.Enumeration keys = labelTable.keys();
                    while (keys.hasMoreElements()) {
                        Object key = keys.nextElement();
                        javax.swing.JLabel label = (javax.swing.JLabel) labelTable.get(key);
                        label.setForeground(java.awt.Color.WHITE); 
                        label.setFont(new java.awt.Font("Courier New", java.awt.Font.BOLD, 10)); 
                    }
                }
            }
        }
    } 
    
}

