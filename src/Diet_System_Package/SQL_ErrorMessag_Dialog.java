/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */

package Diet_System_Package;

import java.awt.Component;


/**
 *
 * @author Mos3b
 */
public class SQL_ErrorMessag_Dialog extends javax.swing.JDialog 
{
    public SQL_ErrorMessag_Dialog(Component parent ,String Message,String image) 
    { 
        initComponents();
        MyMessage = "";
        MyMessage = Message;
        jTextArea1.setText(MyMessage);
        String imageIconLcation = image;
        
        Show_Image_Label.setIcon(new javax.swing.ImageIcon(getClass().getResource(imageIconLcation)));
        
    }

    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        Show_Message_Dialoge_Panel = new javax.swing.JPanel();
        Show_Message_Dialoge_Separator = new javax.swing.JSeparator();
        Show_Message_Dialoge_OkBt = new javax.swing.JButton();
        Show_Image_Label = new javax.swing.JLabel();
        jScrollPane1 = new javax.swing.JScrollPane();
        jTextArea1 = new javax.swing.JTextArea();
        jLabel1 = new javax.swing.JLabel();

        setDefaultCloseOperation(javax.swing.WindowConstants.DISPOSE_ON_CLOSE);
        setTitle("Error Message Dialog");
        setLocation(new java.awt.Point(200, 200));
        setModal(true);

        Show_Message_Dialoge_OkBt.setFont(new java.awt.Font("Tahoma", 0, 18)); // NOI18N
        Show_Message_Dialoge_OkBt.setText("OK");
        Show_Message_Dialoge_OkBt.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                Show_Message_Dialoge_OkBtActionPerformed(evt);
            }
        });

        jTextArea1.setEditable(false);
        jTextArea1.setColumns(20);
        jTextArea1.setFont(new java.awt.Font("SansSerif", 1, 14)); // NOI18N
        jTextArea1.setLineWrap(true);
        jTextArea1.setRows(5);
        jScrollPane1.setViewportView(jTextArea1);

        jLabel1.setFont(new java.awt.Font("SansSerif", 1, 12)); // NOI18N
        jLabel1.setText("Error Message :");

        javax.swing.GroupLayout Show_Message_Dialoge_PanelLayout = new javax.swing.GroupLayout(Show_Message_Dialoge_Panel);
        Show_Message_Dialoge_Panel.setLayout(Show_Message_Dialoge_PanelLayout);
        Show_Message_Dialoge_PanelLayout.setHorizontalGroup(
            Show_Message_Dialoge_PanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(Show_Message_Dialoge_PanelLayout.createSequentialGroup()
                .addComponent(Show_Message_Dialoge_Separator)
                .addContainerGap())
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, Show_Message_Dialoge_PanelLayout.createSequentialGroup()
                .addContainerGap(352, Short.MAX_VALUE)
                .addComponent(Show_Message_Dialoge_OkBt, javax.swing.GroupLayout.PREFERRED_SIZE, 100, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(313, 313, 313))
            .addGroup(Show_Message_Dialoge_PanelLayout.createSequentialGroup()
                .addContainerGap()
                .addGroup(Show_Message_Dialoge_PanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(Show_Message_Dialoge_PanelLayout.createSequentialGroup()
                        .addComponent(Show_Image_Label, javax.swing.GroupLayout.PREFERRED_SIZE, 51, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                        .addComponent(jLabel1, javax.swing.GroupLayout.PREFERRED_SIZE, 106, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(0, 0, Short.MAX_VALUE))
                    .addComponent(jScrollPane1, javax.swing.GroupLayout.Alignment.TRAILING))
                .addContainerGap())
        );
        Show_Message_Dialoge_PanelLayout.setVerticalGroup(
            Show_Message_Dialoge_PanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(Show_Message_Dialoge_PanelLayout.createSequentialGroup()
                .addGroup(Show_Message_Dialoge_PanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                    .addGroup(Show_Message_Dialoge_PanelLayout.createSequentialGroup()
                        .addContainerGap()
                        .addComponent(jLabel1, javax.swing.GroupLayout.PREFERRED_SIZE, 38, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addComponent(Show_Image_Label, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addComponent(jScrollPane1, javax.swing.GroupLayout.DEFAULT_SIZE, 183, Short.MAX_VALUE)
                .addGap(18, 18, 18)
                .addComponent(Show_Message_Dialoge_Separator, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(18, 18, 18)
                .addComponent(Show_Message_Dialoge_OkBt, javax.swing.GroupLayout.PREFERRED_SIZE, 35, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(23, 23, 23))
        );

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addContainerGap()
                .addComponent(Show_Message_Dialoge_Panel, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addContainerGap())
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, layout.createSequentialGroup()
                .addContainerGap()
                .addComponent(Show_Message_Dialoge_Panel, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void Show_Message_Dialoge_OkBtActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_Show_Message_Dialoge_OkBtActionPerformed
        dispose();
    }//GEN-LAST:event_Show_Message_Dialoge_OkBtActionPerformed

    private String MyMessage;
    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JLabel Show_Image_Label;
    private javax.swing.JButton Show_Message_Dialoge_OkBt;
    private javax.swing.JPanel Show_Message_Dialoge_Panel;
    private javax.swing.JSeparator Show_Message_Dialoge_Separator;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JScrollPane jScrollPane1;
    private javax.swing.JTextArea jTextArea1;
    // End of variables declaration//GEN-END:variables
}
