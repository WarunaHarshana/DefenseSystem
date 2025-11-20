/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Defence;

import javax.swing.*;
import java.awt.event.*;
import java.util.ArrayList;
/**
 *
 * @author warun
 */

public class MainController extends JFrame {
    
 
    private JComboBox<String> cmbSelectDefense;
    private JButton btnCollectInfo;
    private JCheckBox chkAreaClear;
    private JTextArea txtMsgArea;
    private JTextField txtSendMsg;
    private JButton btnSend;
    private JLabel lblSoldierCount;
    private JLabel lblFuelAmount;
    private JLabel lblAmmoAmount;
    private JSlider sliderPosition;
    
    
    private boolean helicopterStatus = false;
    private boolean tankStatus = false;
    private boolean submarineStatus = false;
    
    private ArrayList<Observer> observerList = new ArrayList<>();

    public MainController() {
        setTitle("Main Controller");
        setSize(600, 400);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE); 
        setLayout(null);
        
        // ComboBox
        String[] defenses = {"Select Defence","Helicopter", "Tank", "Submarine","Select All"};
        cmbSelectDefense = new JComboBox<>(defenses);
        cmbSelectDefense.setBounds(20, 20, 150, 30);
        add(cmbSelectDefense);
        
        // Collect Information Button
        btnCollectInfo = new JButton("Collect Informations");
        btnCollectInfo.setBounds(180, 20, 180, 30);
        add(btnCollectInfo);
        
        // Area Clear Checkbox 
        chkAreaClear = new JCheckBox("Area Clear");
        chkAreaClear.setBounds(400, 20, 150, 30);
        chkAreaClear.setEnabled(false);
        add(chkAreaClear);
        
        // Labels
        lblSoldierCount = new JLabel("Soldier Count: 0");
        lblSoldierCount.setBounds(20, 70, 150, 20);
        add(lblSoldierCount);
        
        lblFuelAmount = new JLabel("Fuel Amount: 0");
        lblFuelAmount.setBounds(20, 100, 150, 20);
        add(lblFuelAmount);
        
        lblAmmoAmount = new JLabel("Ammo Amount: 0");
        lblAmmoAmount.setBounds(20, 130, 150, 20);
        add(lblAmmoAmount);
        
        // Position Slider
        JLabel lblPos = new JLabel("Strength");
        lblPos.setBounds(20, 200, 100, 20);
        add(lblPos);
        
        sliderPosition = new JSlider(0, 100, 0);
        sliderPosition.setBounds(20, 225, 250, 40);
        sliderPosition.setMajorTickSpacing(20);
        sliderPosition.setPaintTicks(true);
        sliderPosition.setPaintLabels(true);
        add(sliderPosition);
        
        // Message Sending Area
        txtMsgArea = new JTextArea();
        txtMsgArea.setEditable(false);
        txtMsgArea.setBackground(java.awt.Color.BLACK);
        txtMsgArea.setForeground(java.awt.Color.GREEN);
        txtMsgArea.setFont(new java.awt.Font("Courier New", java.awt.Font.BOLD, 14));
        JScrollPane scrollPane = new JScrollPane(txtMsgArea);
        scrollPane.setBorder(javax.swing.BorderFactory.createLineBorder(java.awt.Color.GREEN));
        scrollPane.setBounds(300, 70, 250, 150);
        add(scrollPane);
        
        JCheckBox chkSendPrivate = new JCheckBox("Send Private");
        chkSendPrivate.setBounds(300, 230, 150, 20);
        add(chkSendPrivate);

        txtSendMsg = new JTextField();
        txtSendMsg.setBounds(300, 260, 150, 30);
        add(txtSendMsg);
        
        btnSend = new JButton("Send");
        btnSend.setBounds(460, 260, 80, 30);
        add(btnSend);

        
        
        
        cmbSelectDefense.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                String selected = cmbSelectDefense.getSelectedItem().toString();
                
                
                if (selected.equals("Select Defence") || selected.equals("Select All")) {
                    chkSendPrivate.setEnabled(false); 
                    chkSendPrivate.setSelected(false); 
                } else {
                    chkSendPrivate.setEnabled(true);
                    chkSendPrivate.setSelected(false); 
                }

                
                if (selected.equals("Select Defence")) {
                    chkAreaClear.setSelected(false);
                    chkAreaClear.setEnabled(false);
                } 
                else {
                    chkAreaClear.setEnabled(true);
                    if (selected.equals("Select All")) {
                        chkAreaClear.setSelected(false); 
                    } else if (selected.equals("Helicopter")) {
                        chkAreaClear.setSelected(helicopterStatus);
                    } else if (selected.equals("Tank")) {
                        chkAreaClear.setSelected(tankStatus);
                    } else if (selected.equals("Submarine")) {
                        chkAreaClear.setSelected(submarineStatus);
                    }
                }
                
                
                for (Observer ob : observerList) {
                    if (selected.equals("Helicopter") && ob instanceof Helicopter) {
                        ob.sendMyDetails();
                    } else if (selected.equals("Tank") && ob instanceof Tank) {
                        ob.sendMyDetails();
                    } else if (selected.equals("Submarine") && ob instanceof Submarine) {
                        ob.sendMyDetails();
                    }
                }
            }
        });
        
        
        // Checkbox 
        chkAreaClear.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                boolean checked = chkAreaClear.isSelected();
                String selectedName = cmbSelectDefense.getSelectedItem().toString();

               
                if (selectedName.equals("Select Defence")) {
                    return; 
                }

                
                if (selectedName.equals("Select All")) {
                    
                    helicopterStatus = checked;
                    tankStatus = checked;
                    submarineStatus = checked;
                } else if (selectedName.equals("Helicopter")) {
                    helicopterStatus = checked;
                } else if (selectedName.equals("Tank")) {
                    tankStatus = checked;
                } else if (selectedName.equals("Submarine")) {
                    submarineStatus = checked;
                }
                
                
                for (Observer ob : observerList) {
                    
                    if (selectedName.equals("Select All")) {
                        ob.updateArea(checked); 
                    } 
                    else if (selectedName.equals("Helicopter") && ob instanceof Helicopter) {
                        ob.updateArea(checked);
                    }
                    else if (selectedName.equals("Tank") && ob instanceof Tank) {
                        ob.updateArea(checked);
                    }
                    else if (selectedName.equals("Submarine") && ob instanceof Submarine) {
                        ob.updateArea(checked);
                    }
                }
            }
        });
        
        btnSend.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                String msg = txtSendMsg.getText();
                String selectedUnit = cmbSelectDefense.getSelectedItem().toString();
                boolean isPrivate = chkSendPrivate.isSelected();
                
                
                if (msg.isEmpty() || selectedUnit.equals("Select Defence")) {
                    return; 
                }

              
                txtMsgArea.append("Command Center: " + msg + "\n");

               
                String messageToSend = "Command Center: " + msg;
                
                for (Observer ob : observerList) {
                    
                    
                    if (isPrivate) {
                        
                        String privateMsg = "Command Center (Private): " + msg;
                        
                        if (selectedUnit.equals("Helicopter") && ob instanceof Helicopter) {
                            ob.sendMsg(privateMsg);
                        } 
                        else if (selectedUnit.equals("Tank") && ob instanceof Tank) {
                            ob.sendMsg(privateMsg);
                        }
                        else if (selectedUnit.equals("Submarine") && ob instanceof Submarine) {
                            ob.sendMsg(privateMsg);
                        }
                    } 
                    
                    
                    else {
                        
                        ob.sendMsg(messageToSend);
                    }
                }
                
                txtSendMsg.setText("");
            }
        });
        
        
        btnCollectInfo.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                String selected = cmbSelectDefense.getSelectedItem().toString();
                
                for (Observer ob : observerList) {
                    if (selected.equals("Helicopter") && ob instanceof Helicopter) {
                        ob.sendMyDetails();
                    } else if (selected.equals("Tank") && ob instanceof Tank) {
                        ob.sendMyDetails();
                    } else if (selected.equals("Submarine") && ob instanceof Submarine) {
                        ob.sendMyDetails();
                    }
                }
            }
        });
        
        
        // Strength Slider Change Listener
        sliderPosition.addChangeListener(new javax.swing.event.ChangeListener() {
            @Override
            public void stateChanged(javax.swing.event.ChangeEvent e) {
                
                int value = sliderPosition.getValue();
                
                Strength strengthLevel = Strength.CLOSED; 

                
                if (value <= 20) {
                    strengthLevel = Strength.CLOSED;
                } else if (value <= 40) {
                    strengthLevel = Strength.LOW;
                } else if (value <= 60) {
                    strengthLevel = Strength.MEDIUM;
                } else if (value <= 80) {
                    strengthLevel = Strength.HIGH;
                } else {
                    strengthLevel = Strength.STRONG;
                }
                
                for (Observer ob : observerList) {
                    ob.setStrength(strengthLevel);
                }
                
            }
        });
        
        applyMilitaryTheme();
        
        setVisible(true);
    }

    
    public void addObserver(Observer ob) {
        observerList.add(ob);
    }
    
    public void receiveMessage(String msg) {
        txtMsgArea.append(msg + "\n"); 
    }
    
    public void updateStats(String unitName, int soldier, int ammo, int fuel) {
        String selected = cmbSelectDefense.getSelectedItem().toString();
        
        if (selected.equals(unitName)) {
            
            lblSoldierCount.setText("Soldier Count: " + soldier);
            
            lblAmmoAmount.setText("Ammo Amount: " + ammo);
            
            if (unitName.equals("Submarine")) {
                lblFuelAmount.setText("Energy Level: " + fuel);
            } else {
                lblFuelAmount.setText("Fuel Amount: " + fuel);
            }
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