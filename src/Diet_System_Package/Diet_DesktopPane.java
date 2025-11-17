/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package Diet_System_Package;
import java.awt.*;
import java.awt.Image;
import java.awt.Graphics;
import javax.swing.ImageIcon;

public class Diet_DesktopPane extends javax.swing.JFrame {

    public Diet_DesktopPane() 
    {
        
        Toolkit kit = Toolkit.getDefaultToolkit();
        screenSize = kit.getScreenSize();
        Login_Dialog login_dialog = new Login_Dialog(this);
        
        loggedinUserName = login_dialog.getUserName();
        if(login_dialog.IsLoginSucceded())
        {
            initComponents();
            
            setSize(screenSize.width,screenSize.height-50);
        }
        else
            System.exit(0);
    }

    
   @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        jPanel2 = new javax.swing.JPanel();
        jdpDesktop = new javax.swing.JDesktopPane(){

            ImageIcon icon = new ImageIcon(getClass().getResource("/Diet_System_Package/cover.png"));
            Image image = icon.getImage();
            //Image img1 = image.getScaledInstance(1400, 690, Image.SCALE_SMOOTH);
            public void paintComponent(Graphics g)
            {
                g.drawImage(image,0,0,getWidth(),getHeight(),this);
            }
        };
        Main_NewPatient_bt = new javax.swing.JButton();
        Main_ViewAllPatients_Bt = new javax.swing.JButton();
        menuBar = new javax.swing.JMenuBar();
        UsersMenu = new javax.swing.JMenu();
        ChangePasswordItem = new javax.swing.JMenuItem();
        PatientMenu = new javax.swing.JMenu();
        NewPatientMenu = new javax.swing.JMenuItem();
        ViewPatientsMenu = new javax.swing.JMenuItem();
        exitMenu = new javax.swing.JMenu();
        exitItem = new javax.swing.JMenuItem();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);
        setTitle("Vacation Desktop Program");
        setBackground(new java.awt.Color(0, 153, 153));
        setName("MenuFrame"); // NOI18N

        jPanel2.setBackground(new java.awt.Color(0, 153, 153));

        jdpDesktop.setToolTipText("Diet Desktop");

        javax.swing.GroupLayout jdpDesktopLayout = new javax.swing.GroupLayout(jdpDesktop);
        jdpDesktop.setLayout(jdpDesktopLayout);
        jdpDesktopLayout.setHorizontalGroup(
            jdpDesktopLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 1181, Short.MAX_VALUE)
        );
        jdpDesktopLayout.setVerticalGroup(
            jdpDesktopLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 650, Short.MAX_VALUE)
        );

        Main_NewPatient_bt.setBackground(new java.awt.Color(255, 153, 153));
        Main_NewPatient_bt.setFont(new java.awt.Font("Tahoma", 1, 24)); // NOI18N
        Main_NewPatient_bt.setText("New Patient");
        Main_NewPatient_bt.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                Main_NewPatient_btActionPerformed(evt);
            }
        });

        Main_ViewAllPatients_Bt.setBackground(new java.awt.Color(255, 153, 153));
        Main_ViewAllPatients_Bt.setFont(new java.awt.Font("Tahoma", 1, 24)); // NOI18N
        Main_ViewAllPatients_Bt.setText("View All Patients");
        Main_ViewAllPatients_Bt.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                Main_ViewAllPatients_BtActionPerformed(evt);
            }
        });

        javax.swing.GroupLayout jPanel2Layout = new javax.swing.GroupLayout(jPanel2);
        jPanel2.setLayout(jPanel2Layout);
        jPanel2Layout.setHorizontalGroup(
            jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel2Layout.createSequentialGroup()
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addComponent(jdpDesktop, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
            .addGroup(jPanel2Layout.createSequentialGroup()
                .addGap(379, 379, 379)
                .addComponent(Main_NewPatient_bt, javax.swing.GroupLayout.PREFERRED_SIZE, 260, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(99, 99, 99)
                .addComponent(Main_ViewAllPatients_Bt, javax.swing.GroupLayout.PREFERRED_SIZE, 260, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );
        jPanel2Layout.setVerticalGroup(
            jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel2Layout.createSequentialGroup()
                .addGap(60, 60, 60)
                .addComponent(jdpDesktop, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(31, 31, 31)
                .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(Main_NewPatient_bt, javax.swing.GroupLayout.PREFERRED_SIZE, 45, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(Main_ViewAllPatients_Bt, javax.swing.GroupLayout.PREFERRED_SIZE, 45, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addContainerGap(72, Short.MAX_VALUE))
        );

        menuBar.setBackground(new java.awt.Color(204, 204, 204));
        //menuBar.setComponentOrientation(ComponentOrientation.RIGHT_TO_LEFT);
        menuBar.setCursor(new java.awt.Cursor(java.awt.Cursor.DEFAULT_CURSOR));
        menuBar.setPreferredSize(new java.awt.Dimension(125, 30));

        UsersMenu.setText("Users");
        UsersMenu.setFont(new java.awt.Font("SansSerif", 1, 24)); // NOI18N
        UsersMenu.setMargin(new java.awt.Insets(0, 5, 0, 5));
        UsersMenu.setComponentOrientation(ComponentOrientation.RIGHT_TO_LEFT);

        ChangePasswordItem.setFont(new java.awt.Font("SansSerif", 0, 24)); // NOI18N
        ChangePasswordItem.setText("Change Password");
        //ChangePasswordItem.setComponentOrientation(ComponentOrientation.RIGHT_TO_LEFT);
        ChangePasswordItem.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                ChangePasswordItemActionPerformed(evt);
            }
        });
        UsersMenu.add(ChangePasswordItem);

        menuBar.add(UsersMenu);

        PatientMenu.setText("Patients");
        PatientMenu.setFont(new java.awt.Font("SansSerif", 1, 24)); // NOI18N
        PatientMenu.setMargin(new java.awt.Insets(0, 5, 0, 5));
        //dataMenu.setComponentOrientation(ComponentOrientation.RIGHT_TO_LEFT);

        NewPatientMenu.setFont(new java.awt.Font("SansSerif", 0, 24)); // NOI18N
        NewPatientMenu.setText("New Patient");
        //queryDataItem.setComponentOrientation(ComponentOrientation.RIGHT_TO_LEFT);
        NewPatientMenu.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                NewPatientMenuActionPerformed(evt);
            }
        });
        PatientMenu.add(NewPatientMenu);

        ViewPatientsMenu.setFont(new java.awt.Font("SansSerif", 0, 24)); // NOI18N
        ViewPatientsMenu.setText("View Patients");
        //queryDataItem.setComponentOrientation(ComponentOrientation.RIGHT_TO_LEFT);
        ViewPatientsMenu.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                ViewPatientsMenuActionPerformed(evt);
            }
        });
        PatientMenu.add(ViewPatientsMenu);

        menuBar.add(PatientMenu);

        exitMenu.setText("Close");
        exitMenu.setFont(new java.awt.Font("SansSerif", 1, 24)); // NOI18N
        exitMenu.setMargin(new java.awt.Insets(0, 5, 0, 5));
        //exitMenu.setComponentOrientation(ComponentOrientation.RIGHT_TO_LEFT);

        exitItem.setFont(new java.awt.Font("SansSerif", 0, 24)); // NOI18N
        exitItem.setText("Close");
        //exitItem.setComponentOrientation(ComponentOrientation.RIGHT_TO_LEFT);
        exitItem.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                exitItemActionPerformed(evt);
            }
        });
        exitMenu.add(exitItem);

        menuBar.add(exitMenu);

        setJMenuBar(menuBar);

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, layout.createSequentialGroup()
                .addContainerGap()
                .addComponent(jPanel2, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addContainerGap())
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addComponent(jPanel2, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addContainerGap())
        );

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void exitItemActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_exitItemActionPerformed

        System.exit(0);
    }//GEN-LAST:event_exitItemActionPerformed

    private void ChangePasswordItemActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_ChangePasswordItemActionPerformed

        ChangePassword_Dialog  CPD_changePassword = new ChangePassword_Dialog(this,loggedinUserName);
    }//GEN-LAST:event_ChangePasswordItemActionPerformed

    private void NewPatientMenuActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_NewPatientMenuActionPerformed
        NewPatient_Frame NewPatient_frame = new NewPatient_Frame();
        NewPatient_frame.setVisible(true);
    }//GEN-LAST:event_NewPatientMenuActionPerformed

    private void ViewPatientsMenuActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_ViewPatientsMenuActionPerformed
        View_All_Patients_Frame View_All_Patients_frame = new View_All_Patients_Frame();
        View_All_Patients_frame.setVisible(true);
    }//GEN-LAST:event_ViewPatientsMenuActionPerformed

    private void Main_ViewAllPatients_BtActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_Main_ViewAllPatients_BtActionPerformed
        View_All_Patients_Frame View_All_Patients_frame = new View_All_Patients_Frame();
        View_All_Patients_frame.setVisible(true);
    }//GEN-LAST:event_Main_ViewAllPatients_BtActionPerformed

    private void Main_NewPatient_btActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_Main_NewPatient_btActionPerformed
        NewPatient_Frame NewPatient_frame = new NewPatient_Frame();
        NewPatient_frame.setVisible(true);
    }//GEN-LAST:event_Main_NewPatient_btActionPerformed

    public static void main(String args[]) {
       
        java.awt.EventQueue.invokeLater(new Runnable() {
            @Override
            public void run() {
                new Diet_DesktopPane().setVisible(true);
            }
        });
    }
	
    private final Dimension screenSize;
    private final String loggedinUserName;
    
    
    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JMenuItem ChangePasswordItem;
    private javax.swing.JButton Main_NewPatient_bt;
    private javax.swing.JButton Main_ViewAllPatients_Bt;
    private javax.swing.JMenuItem NewPatientMenu;
    private javax.swing.JMenu PatientMenu;
    private javax.swing.JMenu UsersMenu;
    private javax.swing.JMenuItem ViewPatientsMenu;
    private javax.swing.JMenuItem exitItem;
    private javax.swing.JMenu exitMenu;
    private javax.swing.JPanel jPanel2;
    private javax.swing.JDesktopPane jdpDesktop;
    private javax.swing.JMenuBar menuBar;
    // End of variables declaration//GEN-END:variables
}
