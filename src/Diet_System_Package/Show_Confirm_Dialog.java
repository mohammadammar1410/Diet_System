/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */

package Diet_System_Package;

import java.awt.Component;
import java.awt.event.KeyEvent;
import java.awt.event.KeyListener;
import java.util.Random;
import javax.swing.JTextField;

/**
 *
 * @author Mos3b
 */
public class Show_Confirm_Dialog extends javax.swing.JDialog 
{
    public Show_Confirm_Dialog(Component parent,String Message,String image) 
    { 
        initComponents();
        Confirm_Message = "";
        Confirm_Message = Message;
        Show_Confirm_Dialoge_Meassage_Lbl.setText(Confirm_Message);
        String imageIconLcation = image;
        
        Show_Confirm_Dialoge_Icon_Lbl.setIcon(new javax.swing.ImageIcon(getClass().getResource(imageIconLcation)));
        
        Random rand = new Random(); 
        rand_int = rand.nextInt(9999 + 1 - 1111) + 1111;
        Verevication_Code_Lbl.setText(rand_int+"");
        
        Show_Confirm_Dialoge_OkBt.setEnabled(false);
        
        Enter_Verevication_Code_Field.addKeyListener(
            new KeyListener()
            {
                @Override
                public void keyPressed(KeyEvent e)
                {   
                }

                @Override
                public void keyTyped(KeyEvent e) 
                {
                    char ch=e.getKeyChar();
                    if(ch < '0' || ch >'9' )
                    e.consume();
                 
                }

                @Override
                public void keyReleased(KeyEvent e) 
                {
                    Enter_Verevication_Code_Field = (JTextField) e.getSource();
                    int enteredCode = Integer.parseInt(Enter_Verevication_Code_Field.getText());
                    if( enteredCode == rand_int )
                    {
                        Show_Confirm_Dialoge_OkBt.setEnabled(true);
                    } 
                    else
                    {
                        Show_Confirm_Dialoge_OkBt.setEnabled(false);
                    }
                }
            }
        );
        setVisible(true);
    }
    public boolean getConfirmation()
    {
        return confirmed;
    }

    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        Show_Confirm_Dialoge_Meassage_Lbl = new javax.swing.JLabel();
        Enter_Verevication_Code_Lbl = new javax.swing.JLabel();
        Enter_Verevication_Code_Field = new javax.swing.JTextField();
        Show_Confirm_Dialoge_Icon_Lbl = new javax.swing.JLabel();
        Show_Confirm_Dialoge_OkBt = new javax.swing.JButton();
        Show_Confirm_Dialoge_CancelBt = new javax.swing.JButton();
        jSeparator1 = new javax.swing.JSeparator();
        Verevication_Code_Lbl = new javax.swing.JLabel();

        setDefaultCloseOperation(javax.swing.WindowConstants.DISPOSE_ON_CLOSE);
        setLocation(new java.awt.Point(200, 200));
        setModal(true);

        Show_Confirm_Dialoge_Meassage_Lbl.setFont(new java.awt.Font("SansSerif", 1, 14)); // NOI18N
        Show_Confirm_Dialoge_Meassage_Lbl.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);

        Enter_Verevication_Code_Lbl.setFont(new java.awt.Font("SansSerif", 1, 14)); // NOI18N
        Enter_Verevication_Code_Lbl.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        Enter_Verevication_Code_Lbl.setText("Enter verivication code");

        Enter_Verevication_Code_Field.setFont(new java.awt.Font("SansSerif", 1, 14)); // NOI18N
        Enter_Verevication_Code_Field.setHorizontalAlignment(javax.swing.JTextField.CENTER);
        Enter_Verevication_Code_Field.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                Enter_Verevication_Code_FieldActionPerformed(evt);
            }
        });

        Show_Confirm_Dialoge_Icon_Lbl.setFont(new java.awt.Font("SansSerif", 1, 20)); // NOI18N
        Show_Confirm_Dialoge_Icon_Lbl.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);

        Show_Confirm_Dialoge_OkBt.setFont(new java.awt.Font("SansSerif", 1, 14)); // NOI18N
        Show_Confirm_Dialoge_OkBt.setText("OK");
        Show_Confirm_Dialoge_OkBt.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                Show_Confirm_Dialoge_OkBtActionPerformed(evt);
            }
        });

        Show_Confirm_Dialoge_CancelBt.setFont(new java.awt.Font("SansSerif", 1, 14)); // NOI18N
        Show_Confirm_Dialoge_CancelBt.setText("Cancel");
        Show_Confirm_Dialoge_CancelBt.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                Show_Confirm_Dialoge_CancelBtActionPerformed(evt);
            }
        });

        Verevication_Code_Lbl.setFont(new java.awt.Font("SansSerif", 1, 14)); // NOI18N
        Verevication_Code_Lbl.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, layout.createSequentialGroup()
                .addGap(0, 0, Short.MAX_VALUE)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, layout.createSequentialGroup()
                        .addComponent(Verevication_Code_Lbl, javax.swing.GroupLayout.PREFERRED_SIZE, 181, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(295, 295, 295))
                    .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, layout.createSequentialGroup()
                        .addComponent(Show_Confirm_Dialoge_Icon_Lbl, javax.swing.GroupLayout.PREFERRED_SIZE, 115, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(Enter_Verevication_Code_Lbl, javax.swing.GroupLayout.PREFERRED_SIZE, 181, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                        .addComponent(Enter_Verevication_Code_Field, javax.swing.GroupLayout.PREFERRED_SIZE, 127, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(248, 248, 248))))
            .addGroup(layout.createSequentialGroup()
                .addContainerGap()
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, layout.createSequentialGroup()
                        .addGap(0, 27, Short.MAX_VALUE)
                        .addComponent(Show_Confirm_Dialoge_Meassage_Lbl, javax.swing.GroupLayout.PREFERRED_SIZE, 718, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(33, 33, 33))
                    .addGroup(layout.createSequentialGroup()
                        .addComponent(jSeparator1)
                        .addContainerGap())))
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, layout.createSequentialGroup()
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addComponent(Show_Confirm_Dialoge_OkBt, javax.swing.GroupLayout.PREFERRED_SIZE, 100, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(39, 39, 39)
                .addComponent(Show_Confirm_Dialoge_CancelBt, javax.swing.GroupLayout.PREFERRED_SIZE, 100, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(300, 300, 300))
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, layout.createSequentialGroup()
                .addGap(21, 21, 21)
                .addComponent(Show_Confirm_Dialoge_Meassage_Lbl, javax.swing.GroupLayout.PREFERRED_SIZE, 30, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addComponent(Verevication_Code_Lbl, javax.swing.GroupLayout.PREFERRED_SIZE, 30, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                    .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                        .addComponent(Enter_Verevication_Code_Field, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addComponent(Enter_Verevication_Code_Lbl, javax.swing.GroupLayout.PREFERRED_SIZE, 30, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addComponent(Show_Confirm_Dialoge_Icon_Lbl, javax.swing.GroupLayout.PREFERRED_SIZE, 30, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(20, 20, 20)
                .addComponent(jSeparator1, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(18, 18, 18)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(Show_Confirm_Dialoge_CancelBt, javax.swing.GroupLayout.PREFERRED_SIZE, 35, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(Show_Confirm_Dialoge_OkBt, javax.swing.GroupLayout.PREFERRED_SIZE, 35, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void Show_Confirm_Dialoge_CancelBtActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_Show_Confirm_Dialoge_CancelBtActionPerformed

        dispose();
    }//GEN-LAST:event_Show_Confirm_Dialoge_CancelBtActionPerformed

    private void Show_Confirm_Dialoge_OkBtActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_Show_Confirm_Dialoge_OkBtActionPerformed
        confirmed = true;
        dispose();
    }//GEN-LAST:event_Show_Confirm_Dialoge_OkBtActionPerformed

    private void Enter_Verevication_Code_FieldActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_Enter_Verevication_Code_FieldActionPerformed

    }//GEN-LAST:event_Enter_Verevication_Code_FieldActionPerformed

    private int rand_int;
    private String Confirm_Message;
    private boolean confirmed = false;
    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JTextField Enter_Verevication_Code_Field;
    private javax.swing.JLabel Enter_Verevication_Code_Lbl;
    private javax.swing.JButton Show_Confirm_Dialoge_CancelBt;
    private javax.swing.JLabel Show_Confirm_Dialoge_Icon_Lbl;
    private javax.swing.JLabel Show_Confirm_Dialoge_Meassage_Lbl;
    private javax.swing.JButton Show_Confirm_Dialoge_OkBt;
    private javax.swing.JLabel Verevication_Code_Lbl;
    private javax.swing.JSeparator jSeparator1;
    // End of variables declaration//GEN-END:variables
}
