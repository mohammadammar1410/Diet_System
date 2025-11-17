/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */

package Diet_System_Package;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.text.DecimalFormat;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.logging.Level;
import java.util.logging.Logger;
import javax.swing.ListSelectionModel;
import javax.swing.table.DefaultTableModel;
import javax.swing.table.JTableHeader;
/**
 *
 * @author Mos3b
 */
public class NewPatient_Frame extends javax.swing.JFrame {

    /**
     * Creates new form QEmpD_InternalFrame
     */
    public NewPatient_Frame(){
        initComponents();
        NP_decimalFormat = new DecimalFormat("#.##");
        
    }
    
    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        NP_ToolBar = new javax.swing.JToolBar();
        NP_newBt = new javax.swing.JButton();
        NP_saveBt = new javax.swing.JButton();
        NP_exitBt = new javax.swing.JButton();
        NP_DataPanel_1 = new javax.swing.JPanel();
        NP_Sex_Lbl = new javax.swing.JLabel();
        NP_age_Label = new javax.swing.JLabel();
        NP_age_Field = new javax.swing.JTextField();
        NP_PatientName_Label = new javax.swing.JLabel();
        NP_PatientName_Field = new javax.swing.JTextField();
        NP_year_Label = new javax.swing.JLabel();
        NP_PatientAddress_Label = new javax.swing.JLabel();
        NP_Address_Field = new javax.swing.JTextField();
        NP_mobile_Label = new javax.swing.JLabel();
        NP_mobile_Field = new javax.swing.JTextField();
        NP_diteType_Label = new javax.swing.JLabel();
        NP_diteType_Field = new javax.swing.JTextField();
        NP_Sex_Box = new javax.swing.JComboBox();
        NP_DataPanel_2 = new javax.swing.JPanel();
        NP_WaistCircumferenceCM_Lbl = new javax.swing.JLabel();
        NP_WaistCircumference_Label = new javax.swing.JLabel();
        NP_WaistCercunference_Field = new javax.swing.JTextField();
        NP_Wieght_Label = new javax.swing.JLabel();
        NP_Wieght_Field = new javax.swing.JTextField();
        NP_Height_Label = new javax.swing.JLabel();
        NP_Height_Field = new javax.swing.JTextField();
        NP_HipCircumference_Label = new javax.swing.JLabel();
        NP_HipCircumference_Field = new javax.swing.JTextField();
        NP_HipCircumferenceCM_Lbl = new javax.swing.JLabel();
        NP_WieghtCM_Lbl = new javax.swing.JLabel();
        NP_HeightCM_Lbl = new javax.swing.JLabel();
        NP_BreastCircumference_Label = new javax.swing.JLabel();
        NP_BreastCircumference_Field = new javax.swing.JTextField();
        NP_BreastCircumferenceCM_Lbl = new javax.swing.JLabel();
        NP_SkinFold_Label = new javax.swing.JLabel();
        NP_SkinFold_Field = new javax.swing.JTextField();
        NP_SkinFoldCM_Lbl = new javax.swing.JLabel();
        NP_BMI_Label = new javax.swing.JLabel();
        NP_BMI_Field = new javax.swing.JTextField();
        NP_BMI_LabelUnit = new javax.swing.JLabel();
        NP_BMI_Bt = new javax.swing.JButton();
        NP_WaistHipRatio_Label = new javax.swing.JLabel();
        NP_WaistHipRatio_Field = new javax.swing.JTextField();
        NP_WaistHipRatio_Bt = new javax.swing.JButton();
        NP_DataPanel_3 = new javax.swing.JPanel();
        NP_Medication_Label = new javax.swing.JLabel();
        NP_Chronic_Label = new javax.swing.JLabel();
        NP_Medication_add_Bt = new javax.swing.JButton();
        NP_MedicationTable_ScrollPane = new javax.swing.JScrollPane();
        NP_MedicationTable = new javax.swing.JTable();
        NP_Medication_delete_Bt = new javax.swing.JButton();
        NP_ChronicDesease_add_Bt = new javax.swing.JButton();
        NP_ChronicDesease_delete_Bt = new javax.swing.JButton();
        NP_ChronicDeseaseTable_ScrollPane = new javax.swing.JScrollPane();
        NP_ChronicDeseaseTable = new javax.swing.JTable();
        NP_DataPanel_4 = new javax.swing.JPanel();
        NP_comments_Label = new javax.swing.JLabel();
        NP_Comments_TextArea_ScrollPane = new javax.swing.JScrollPane();
        NP_Comments_TextArea = new javax.swing.JTextArea();

        setDefaultCloseOperation(javax.swing.WindowConstants.DISPOSE_ON_CLOSE);
        setTitle("Record New Patient");
        setBackground(new java.awt.Color(204, 255, 255));

        NP_ToolBar.setBorder(javax.swing.BorderFactory.createEtchedBorder());
        NP_ToolBar.setRollover(true);
        //Save_Opers_ToolBar.setComponentOrientation(ComponentOrientation.RIGHT_TO_LEFT);

        NP_newBt.setIcon(new javax.swing.ImageIcon(getClass().getResource("/Diet_System_Package/new.png"))); // NOI18N
        NP_newBt.setText("  New  ");
        NP_newBt.setToolTipText("New Patient Data");
        NP_newBt.setBorder(javax.swing.BorderFactory.createBevelBorder(javax.swing.border.BevelBorder.RAISED));
        NP_newBt.setFocusable(false);
        NP_newBt.setHorizontalTextPosition(javax.swing.SwingConstants.CENTER);
        NP_newBt.setMaximumSize(new java.awt.Dimension(80, 50));
        NP_newBt.setPreferredSize(new java.awt.Dimension(70, 50));
        NP_newBt.setVerticalTextPosition(javax.swing.SwingConstants.BOTTOM);
        NP_newBt.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                NP_newBtActionPerformed(evt);
            }
        });
        NP_ToolBar.add(NP_newBt);

        NP_saveBt.setIcon(new javax.swing.ImageIcon(getClass().getResource("/Diet_System_Package/save.png"))); // NOI18N
        NP_saveBt.setText("Save");
        NP_saveBt.setToolTipText("Save Patient Data");
        NP_saveBt.setBorder(javax.swing.BorderFactory.createBevelBorder(javax.swing.border.BevelBorder.RAISED));
        NP_saveBt.setFocusable(false);
        NP_saveBt.setHorizontalTextPosition(javax.swing.SwingConstants.CENTER);
        NP_saveBt.setMaximumSize(new java.awt.Dimension(80, 50));
        NP_saveBt.setPreferredSize(new java.awt.Dimension(70, 50));
        NP_saveBt.setVerticalTextPosition(javax.swing.SwingConstants.BOTTOM);
        NP_saveBt.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                NP_saveBtActionPerformed(evt);
            }
        });
        NP_ToolBar.add(NP_saveBt);

        NP_exitBt.setIcon(new javax.swing.ImageIcon(getClass().getResource("/Diet_System_Package/exit.png"))); // NOI18N
        NP_exitBt.setText("  Exit  ");
        NP_exitBt.setToolTipText("Exit");
        NP_exitBt.setBorder(javax.swing.BorderFactory.createBevelBorder(javax.swing.border.BevelBorder.RAISED));
        NP_exitBt.setFocusable(false);
        NP_exitBt.setHorizontalTextPosition(javax.swing.SwingConstants.CENTER);
        NP_exitBt.setMaximumSize(new java.awt.Dimension(80, 50));
        NP_exitBt.setPreferredSize(new java.awt.Dimension(70, 50));
        NP_exitBt.setVerticalTextPosition(javax.swing.SwingConstants.BOTTOM);
        NP_exitBt.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                NP_exitBtActionPerformed(evt);
            }
        });
        NP_ToolBar.add(NP_exitBt);

        NP_DataPanel_1.setBackground(new java.awt.Color(153, 0, 153));
        NP_DataPanel_1.setBorder(javax.swing.BorderFactory.createEtchedBorder());

        NP_Sex_Lbl.setFont(new java.awt.Font("SansSerif", 1, 18)); // NOI18N
        NP_Sex_Lbl.setForeground(new java.awt.Color(255, 255, 255));
        NP_Sex_Lbl.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        NP_Sex_Lbl.setText("Sex");

        NP_age_Label.setFont(new java.awt.Font("SansSerif", 1, 18)); // NOI18N
        NP_age_Label.setForeground(new java.awt.Color(255, 255, 255));
        NP_age_Label.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        NP_age_Label.setText("Age");

        NP_age_Field.setBackground(new java.awt.Color(204, 204, 204));
        NP_age_Field.setFont(new java.awt.Font("SansSerif", 1, 14)); // NOI18N
        NP_age_Field.setHorizontalAlignment(javax.swing.JTextField.CENTER);
        NP_age_Field.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyTyped(java.awt.event.KeyEvent evt) {
                NP_age_FieldKeyTyped(evt);
            }
        });

        NP_PatientName_Label.setFont(new java.awt.Font("SansSerif", 1, 18)); // NOI18N
        NP_PatientName_Label.setForeground(new java.awt.Color(255, 255, 255));
        NP_PatientName_Label.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        NP_PatientName_Label.setText("Patient Name");

        NP_PatientName_Field.setBackground(new java.awt.Color(204, 204, 204));
        NP_PatientName_Field.setFont(new java.awt.Font("SansSerif", 1, 14)); // NOI18N
        NP_PatientName_Field.setHorizontalAlignment(javax.swing.JTextField.CENTER);

        NP_year_Label.setFont(new java.awt.Font("SansSerif", 1, 18)); // NOI18N
        NP_year_Label.setForeground(new java.awt.Color(255, 255, 255));
        NP_year_Label.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        NP_year_Label.setText("Years");

        NP_PatientAddress_Label.setFont(new java.awt.Font("SansSerif", 1, 18)); // NOI18N
        NP_PatientAddress_Label.setForeground(new java.awt.Color(255, 255, 255));
        NP_PatientAddress_Label.setHorizontalAlignment(javax.swing.SwingConstants.RIGHT);
        NP_PatientAddress_Label.setText("Address");

        NP_Address_Field.setBackground(new java.awt.Color(204, 204, 204));
        NP_Address_Field.setFont(new java.awt.Font("SansSerif", 1, 14)); // NOI18N
        NP_Address_Field.setHorizontalAlignment(javax.swing.JTextField.CENTER);

        NP_mobile_Label.setFont(new java.awt.Font("SansSerif", 1, 18)); // NOI18N
        NP_mobile_Label.setForeground(new java.awt.Color(255, 255, 255));
        NP_mobile_Label.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        NP_mobile_Label.setText("Mobile");

        NP_mobile_Field.setBackground(new java.awt.Color(204, 204, 204));
        NP_mobile_Field.setFont(new java.awt.Font("SansSerif", 1, 14)); // NOI18N
        NP_mobile_Field.setHorizontalAlignment(javax.swing.JTextField.CENTER);

        NP_diteType_Label.setFont(new java.awt.Font("SansSerif", 1, 18)); // NOI18N
        NP_diteType_Label.setForeground(new java.awt.Color(255, 255, 255));
        NP_diteType_Label.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        NP_diteType_Label.setText("Diet Type");

        NP_diteType_Field.setBackground(new java.awt.Color(204, 204, 204));
        NP_diteType_Field.setFont(new java.awt.Font("SansSerif", 1, 14)); // NOI18N
        NP_diteType_Field.setHorizontalAlignment(javax.swing.JTextField.CENTER);
        NP_diteType_Field.setNextFocusableComponent(NP_Wieght_Field);

        NP_Sex_Box.setBackground(new java.awt.Color(204, 204, 204));
        NP_Sex_Box.setFont(new java.awt.Font("SansSerif", 1, 14)); // NOI18N
        NP_Sex_Box.setPreferredSize(new java.awt.Dimension(40, 40));
        NP_Sex_Box.setModel(new javax.swing.DefaultComboBoxModel(new String[]
            { " ","Female","Male" }));
    //Save_Opers_Type_Box.setComponentOrientation(ComponentOrientation.RIGHT_TO_LEFT);

    javax.swing.GroupLayout NP_DataPanel_1Layout = new javax.swing.GroupLayout(NP_DataPanel_1);
    NP_DataPanel_1.setLayout(NP_DataPanel_1Layout);
    NP_DataPanel_1Layout.setHorizontalGroup(
        NP_DataPanel_1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
        .addGroup(NP_DataPanel_1Layout.createSequentialGroup()
            .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
            .addGroup(NP_DataPanel_1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                .addGroup(NP_DataPanel_1Layout.createSequentialGroup()
                    .addComponent(NP_PatientName_Label)
                    .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                    .addComponent(NP_PatientName_Field, javax.swing.GroupLayout.PREFERRED_SIZE, 300, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, NP_DataPanel_1Layout.createSequentialGroup()
                    .addComponent(NP_PatientAddress_Label, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addGap(18, 18, 18)
                    .addComponent(NP_Address_Field, javax.swing.GroupLayout.PREFERRED_SIZE, 300, javax.swing.GroupLayout.PREFERRED_SIZE)))
            .addGap(61, 61, 61)
            .addGroup(NP_DataPanel_1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                .addComponent(NP_mobile_Label, javax.swing.GroupLayout.PREFERRED_SIZE, 79, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addComponent(NP_Sex_Lbl, javax.swing.GroupLayout.PREFERRED_SIZE, 79, javax.swing.GroupLayout.PREFERRED_SIZE))
            .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
            .addGroup(NP_DataPanel_1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING, false)
                .addGroup(NP_DataPanel_1Layout.createSequentialGroup()
                    .addComponent(NP_Sex_Box, javax.swing.GroupLayout.PREFERRED_SIZE, 130, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addComponent(NP_age_Label, javax.swing.GroupLayout.PREFERRED_SIZE, 45, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGroup(NP_DataPanel_1Layout.createSequentialGroup()
                    .addComponent(NP_mobile_Field, javax.swing.GroupLayout.PREFERRED_SIZE, 250, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addGap(65, 65, 65)
                    .addComponent(NP_diteType_Label)))
            .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
            .addGroup(NP_DataPanel_1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                .addGroup(NP_DataPanel_1Layout.createSequentialGroup()
                    .addComponent(NP_age_Field, javax.swing.GroupLayout.PREFERRED_SIZE, 88, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                    .addComponent(NP_year_Label))
                .addComponent(NP_diteType_Field, javax.swing.GroupLayout.PREFERRED_SIZE, 240, javax.swing.GroupLayout.PREFERRED_SIZE))
            .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
    );
    NP_DataPanel_1Layout.setVerticalGroup(
        NP_DataPanel_1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
        .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, NP_DataPanel_1Layout.createSequentialGroup()
            .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
            .addGroup(NP_DataPanel_1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                .addComponent(NP_PatientName_Field, javax.swing.GroupLayout.Alignment.TRAILING, javax.swing.GroupLayout.PREFERRED_SIZE, 30, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, NP_DataPanel_1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(NP_age_Field, javax.swing.GroupLayout.PREFERRED_SIZE, 30, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(NP_age_Label, javax.swing.GroupLayout.PREFERRED_SIZE, 35, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(NP_year_Label, javax.swing.GroupLayout.PREFERRED_SIZE, 35, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, NP_DataPanel_1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(NP_Sex_Lbl, javax.swing.GroupLayout.PREFERRED_SIZE, 36, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(NP_Sex_Box, javax.swing.GroupLayout.PREFERRED_SIZE, 30, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addComponent(NP_PatientName_Label, javax.swing.GroupLayout.PREFERRED_SIZE, 35, javax.swing.GroupLayout.PREFERRED_SIZE))
            .addGap(10, 10, 10)
            .addGroup(NP_DataPanel_1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                .addComponent(NP_Address_Field, javax.swing.GroupLayout.Alignment.TRAILING, javax.swing.GroupLayout.PREFERRED_SIZE, 30, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGroup(NP_DataPanel_1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(NP_PatientAddress_Label, javax.swing.GroupLayout.PREFERRED_SIZE, 35, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(NP_mobile_Label, javax.swing.GroupLayout.PREFERRED_SIZE, 35, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(NP_mobile_Field, javax.swing.GroupLayout.PREFERRED_SIZE, 30, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(NP_diteType_Label, javax.swing.GroupLayout.PREFERRED_SIZE, 35, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(NP_diteType_Field, javax.swing.GroupLayout.PREFERRED_SIZE, 30, javax.swing.GroupLayout.PREFERRED_SIZE)))
            .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
    );

    NP_DataPanel_2.setBackground(new java.awt.Color(0, 153, 153));
    NP_DataPanel_2.setBorder(javax.swing.BorderFactory.createEtchedBorder());

    NP_WaistCircumferenceCM_Lbl.setFont(new java.awt.Font("SansSerif", 1, 16)); // NOI18N
    NP_WaistCircumferenceCM_Lbl.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
    NP_WaistCircumferenceCM_Lbl.setText("Cm");

    NP_WaistCircumference_Label.setBackground(new java.awt.Color(255, 255, 255));
    NP_WaistCircumference_Label.setFont(new java.awt.Font("SansSerif", 1, 18)); // NOI18N
    NP_WaistCircumference_Label.setHorizontalAlignment(javax.swing.SwingConstants.RIGHT);
    NP_WaistCircumference_Label.setText("Waist Circumference");

    NP_WaistCercunference_Field.setFont(new java.awt.Font("SansSerif", 1, 14)); // NOI18N
    NP_WaistCercunference_Field.setHorizontalAlignment(javax.swing.JTextField.CENTER);
    NP_WaistCercunference_Field.setNextFocusableComponent(NP_HipCircumference_Field);
    NP_WaistCercunference_Field.addKeyListener(new java.awt.event.KeyAdapter() {
        public void keyTyped(java.awt.event.KeyEvent evt) {
            NP_WaistCercunference_FieldKeyTyped(evt);
        }
    });

    NP_Wieght_Label.setFont(new java.awt.Font("SansSerif", 1, 18)); // NOI18N
    NP_Wieght_Label.setHorizontalAlignment(javax.swing.SwingConstants.RIGHT);
    NP_Wieght_Label.setText("Wieght");

    NP_Wieght_Field.setFont(new java.awt.Font("SansSerif", 1, 14)); // NOI18N
    NP_Wieght_Field.setHorizontalAlignment(javax.swing.JTextField.CENTER);
    NP_Wieght_Field.setNextFocusableComponent(NP_Height_Field);
    NP_Wieght_Field.addKeyListener(new java.awt.event.KeyAdapter() {
        public void keyTyped(java.awt.event.KeyEvent evt) {
            NP_Wieght_FieldKeyTyped(evt);
        }
    });

    NP_Height_Label.setFont(new java.awt.Font("SansSerif", 1, 18)); // NOI18N
    NP_Height_Label.setHorizontalAlignment(javax.swing.SwingConstants.RIGHT);
    NP_Height_Label.setText("Height");

    NP_Height_Field.setFont(new java.awt.Font("SansSerif", 1, 14)); // NOI18N
    NP_Height_Field.setHorizontalAlignment(javax.swing.JTextField.CENTER);
    NP_Height_Field.setNextFocusableComponent(NP_WaistCercunference_Field);
    NP_Height_Field.addKeyListener(new java.awt.event.KeyAdapter() {
        public void keyTyped(java.awt.event.KeyEvent evt) {
            NP_Height_FieldKeyTyped(evt);
        }
    });

    NP_HipCircumference_Label.setFont(new java.awt.Font("SansSerif", 1, 18)); // NOI18N
    NP_HipCircumference_Label.setHorizontalAlignment(javax.swing.SwingConstants.RIGHT);
    NP_HipCircumference_Label.setText("Hip Circumference");

    NP_HipCircumference_Field.setFont(new java.awt.Font("SansSerif", 1, 14)); // NOI18N
    NP_HipCircumference_Field.setHorizontalAlignment(javax.swing.JTextField.CENTER);
    NP_HipCircumference_Field.setNextFocusableComponent(NP_BreastCircumference_Field);
    NP_HipCircumference_Field.addKeyListener(new java.awt.event.KeyAdapter() {
        public void keyTyped(java.awt.event.KeyEvent evt) {
            NP_HipCircumference_FieldKeyTyped(evt);
        }
    });

    NP_HipCircumferenceCM_Lbl.setFont(new java.awt.Font("SansSerif", 1, 16)); // NOI18N
    NP_HipCircumferenceCM_Lbl.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
    NP_HipCircumferenceCM_Lbl.setText("Cm");

    NP_WieghtCM_Lbl.setFont(new java.awt.Font("SansSerif", 1, 16)); // NOI18N
    NP_WieghtCM_Lbl.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
    NP_WieghtCM_Lbl.setText("Kg");

    NP_HeightCM_Lbl.setFont(new java.awt.Font("SansSerif", 1, 16)); // NOI18N
    NP_HeightCM_Lbl.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
    NP_HeightCM_Lbl.setText("Cm");

    NP_BreastCircumference_Label.setFont(new java.awt.Font("SansSerif", 1, 18)); // NOI18N
    NP_BreastCircumference_Label.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
    NP_BreastCircumference_Label.setText("Breast Circumference");

    NP_BreastCircumference_Field.setFont(new java.awt.Font("SansSerif", 1, 14)); // NOI18N
    NP_BreastCircumference_Field.setHorizontalAlignment(javax.swing.JTextField.CENTER);
    NP_BreastCircumference_Field.setNextFocusableComponent(NP_SkinFold_Field);
    NP_BreastCircumference_Field.addKeyListener(new java.awt.event.KeyAdapter() {
        public void keyTyped(java.awt.event.KeyEvent evt) {
            NP_BreastCircumference_FieldKeyTyped(evt);
        }
    });

    NP_BreastCircumferenceCM_Lbl.setFont(new java.awt.Font("SansSerif", 1, 16)); // NOI18N
    NP_BreastCircumferenceCM_Lbl.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
    NP_BreastCircumferenceCM_Lbl.setText("Cm");

    NP_SkinFold_Label.setFont(new java.awt.Font("SansSerif", 1, 18)); // NOI18N
    NP_SkinFold_Label.setHorizontalAlignment(javax.swing.SwingConstants.RIGHT);
    NP_SkinFold_Label.setText("Skin Fold");

    NP_SkinFold_Field.setFont(new java.awt.Font("SansSerif", 1, 14)); // NOI18N
    NP_SkinFold_Field.setHorizontalAlignment(javax.swing.JTextField.CENTER);
    NP_SkinFold_Field.addKeyListener(new java.awt.event.KeyAdapter() {
        public void keyTyped(java.awt.event.KeyEvent evt) {
            NP_SkinFold_FieldKeyTyped(evt);
        }
    });

    NP_SkinFoldCM_Lbl.setFont(new java.awt.Font("SansSerif", 1, 16)); // NOI18N
    NP_SkinFoldCM_Lbl.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
    NP_SkinFoldCM_Lbl.setText("Cm");

    NP_BMI_Label.setFont(new java.awt.Font("SansSerif", 1, 18)); // NOI18N
    NP_BMI_Label.setHorizontalAlignment(javax.swing.SwingConstants.RIGHT);
    NP_BMI_Label.setText("BMI");

    NP_BMI_Field.setEditable(false);
    NP_BMI_Field.setFont(new java.awt.Font("SansSerif", 1, 14)); // NOI18N
    NP_BMI_Field.setHorizontalAlignment(javax.swing.JTextField.CENTER);

    NP_BMI_LabelUnit.setFont(new java.awt.Font("SansSerif", 1, 16)); // NOI18N
    NP_BMI_LabelUnit.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
    NP_BMI_LabelUnit.setText("<html>Kg / m<sup>2</sup></html>");

    NP_BMI_Bt.setFont(new java.awt.Font("SansSerif", 1, 16)); // NOI18N
    NP_BMI_Bt.setText("Calculate");
    NP_BMI_Bt.addActionListener(new java.awt.event.ActionListener() {
        public void actionPerformed(java.awt.event.ActionEvent evt) {
            NP_BMI_BtActionPerformed(evt);
        }
    });

    NP_WaistHipRatio_Label.setFont(new java.awt.Font("SansSerif", 1, 18)); // NOI18N
    NP_WaistHipRatio_Label.setHorizontalAlignment(javax.swing.SwingConstants.RIGHT);
    NP_WaistHipRatio_Label.setText("Waist / Hip Ratio");

    NP_WaistHipRatio_Field.setEditable(false);
    NP_WaistHipRatio_Field.setFont(new java.awt.Font("SansSerif", 1, 14)); // NOI18N
    NP_WaistHipRatio_Field.setHorizontalAlignment(javax.swing.JTextField.CENTER);

    NP_WaistHipRatio_Bt.setFont(new java.awt.Font("SansSerif", 1, 16)); // NOI18N
    NP_WaistHipRatio_Bt.setText("Calculate");
    NP_WaistHipRatio_Bt.addActionListener(new java.awt.event.ActionListener() {
        public void actionPerformed(java.awt.event.ActionEvent evt) {
            NP_WaistHipRatio_BtActionPerformed(evt);
        }
    });

    javax.swing.GroupLayout NP_DataPanel_2Layout = new javax.swing.GroupLayout(NP_DataPanel_2);
    NP_DataPanel_2.setLayout(NP_DataPanel_2Layout);
    NP_DataPanel_2Layout.setHorizontalGroup(
        NP_DataPanel_2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
        .addGroup(NP_DataPanel_2Layout.createSequentialGroup()
            .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
            .addGroup(NP_DataPanel_2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                .addGroup(NP_DataPanel_2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                    .addGroup(NP_DataPanel_2Layout.createSequentialGroup()
                        .addComponent(NP_BMI_Bt)
                        .addGap(18, 18, 18)
                        .addComponent(NP_BMI_Label, javax.swing.GroupLayout.PREFERRED_SIZE, 46, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addComponent(NP_Height_Label, javax.swing.GroupLayout.Alignment.TRAILING, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
                .addComponent(NP_Wieght_Label, javax.swing.GroupLayout.PREFERRED_SIZE, 153, javax.swing.GroupLayout.PREFERRED_SIZE))
            .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
            .addGroup(NP_DataPanel_2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                .addComponent(NP_Wieght_Field, javax.swing.GroupLayout.PREFERRED_SIZE, 100, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addComponent(NP_BMI_Field, javax.swing.GroupLayout.PREFERRED_SIZE, 100, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addComponent(NP_Height_Field, javax.swing.GroupLayout.PREFERRED_SIZE, 100, javax.swing.GroupLayout.PREFERRED_SIZE))
            .addGap(30, 30, 30)
            .addGroup(NP_DataPanel_2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                .addComponent(NP_BMI_LabelUnit, javax.swing.GroupLayout.DEFAULT_SIZE, 75, Short.MAX_VALUE)
                .addComponent(NP_HeightCM_Lbl, javax.swing.GroupLayout.PREFERRED_SIZE, 47, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addComponent(NP_WieghtCM_Lbl, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
            .addGroup(NP_DataPanel_2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                .addGroup(NP_DataPanel_2Layout.createSequentialGroup()
                    .addGap(39, 39, 39)
                    .addComponent(NP_WaistHipRatio_Bt)
                    .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                    .addComponent(NP_WaistHipRatio_Label, javax.swing.GroupLayout.PREFERRED_SIZE, 154, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addGap(10, 10, 10))
                .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, NP_DataPanel_2Layout.createSequentialGroup()
                    .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                    .addGroup(NP_DataPanel_2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                        .addComponent(NP_WaistCircumference_Label, javax.swing.GroupLayout.Alignment.TRAILING)
                        .addComponent(NP_HipCircumference_Label, javax.swing.GroupLayout.Alignment.TRAILING, javax.swing.GroupLayout.PREFERRED_SIZE, 183, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)))
            .addGroup(NP_DataPanel_2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                .addComponent(NP_HipCircumference_Field, javax.swing.GroupLayout.DEFAULT_SIZE, 80, Short.MAX_VALUE)
                .addComponent(NP_WaistCercunference_Field)
                .addComponent(NP_WaistHipRatio_Field))
            .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
            .addGroup(NP_DataPanel_2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                .addComponent(NP_WaistCircumferenceCM_Lbl, javax.swing.GroupLayout.PREFERRED_SIZE, 47, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addComponent(NP_HipCircumferenceCM_Lbl, javax.swing.GroupLayout.PREFERRED_SIZE, 47, javax.swing.GroupLayout.PREFERRED_SIZE))
            .addGap(30, 30, 30)
            .addGroup(NP_DataPanel_2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                .addComponent(NP_BreastCircumference_Label, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addComponent(NP_SkinFold_Label, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
            .addGap(10, 10, 10)
            .addGroup(NP_DataPanel_2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                .addGroup(NP_DataPanel_2Layout.createSequentialGroup()
                    .addComponent(NP_SkinFold_Field, javax.swing.GroupLayout.PREFERRED_SIZE, 100, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addGap(18, 18, 18)
                    .addComponent(NP_SkinFoldCM_Lbl, javax.swing.GroupLayout.PREFERRED_SIZE, 47, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGroup(NP_DataPanel_2Layout.createSequentialGroup()
                    .addComponent(NP_BreastCircumference_Field, javax.swing.GroupLayout.PREFERRED_SIZE, 100, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                    .addComponent(NP_BreastCircumferenceCM_Lbl, javax.swing.GroupLayout.PREFERRED_SIZE, 50, javax.swing.GroupLayout.PREFERRED_SIZE)))
            .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
    );
    NP_DataPanel_2Layout.setVerticalGroup(
        NP_DataPanel_2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
        .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, NP_DataPanel_2Layout.createSequentialGroup()
            .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
            .addGroup(NP_DataPanel_2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                .addGroup(NP_DataPanel_2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(NP_WaistCircumference_Label, javax.swing.GroupLayout.PREFERRED_SIZE, 35, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(NP_WaistCercunference_Field, javax.swing.GroupLayout.PREFERRED_SIZE, 30, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(NP_WaistCircumferenceCM_Lbl, javax.swing.GroupLayout.PREFERRED_SIZE, 36, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(NP_BreastCircumference_Label, javax.swing.GroupLayout.PREFERRED_SIZE, 35, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(NP_BreastCircumference_Field, javax.swing.GroupLayout.PREFERRED_SIZE, 30, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(NP_BreastCircumferenceCM_Lbl, javax.swing.GroupLayout.PREFERRED_SIZE, 36, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(NP_WieghtCM_Lbl, javax.swing.GroupLayout.PREFERRED_SIZE, 36, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGroup(NP_DataPanel_2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(NP_Wieght_Field, javax.swing.GroupLayout.PREFERRED_SIZE, 30, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(NP_Wieght_Label, javax.swing.GroupLayout.PREFERRED_SIZE, 35, javax.swing.GroupLayout.PREFERRED_SIZE)))
            .addGap(10, 10, 10)
            .addGroup(NP_DataPanel_2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                .addComponent(NP_HipCircumference_Label, javax.swing.GroupLayout.PREFERRED_SIZE, 35, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addComponent(NP_HipCircumference_Field, javax.swing.GroupLayout.PREFERRED_SIZE, 30, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addComponent(NP_HipCircumferenceCM_Lbl, javax.swing.GroupLayout.PREFERRED_SIZE, 36, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addComponent(NP_SkinFold_Field, javax.swing.GroupLayout.PREFERRED_SIZE, 30, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addComponent(NP_SkinFoldCM_Lbl, javax.swing.GroupLayout.PREFERRED_SIZE, 36, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addComponent(NP_SkinFold_Label, javax.swing.GroupLayout.PREFERRED_SIZE, 35, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addComponent(NP_Height_Label, javax.swing.GroupLayout.PREFERRED_SIZE, 35, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addComponent(NP_Height_Field, javax.swing.GroupLayout.PREFERRED_SIZE, 30, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addComponent(NP_HeightCM_Lbl, javax.swing.GroupLayout.PREFERRED_SIZE, 36, javax.swing.GroupLayout.PREFERRED_SIZE))
            .addGap(10, 10, 10)
            .addGroup(NP_DataPanel_2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                .addComponent(NP_BMI_LabelUnit, javax.swing.GroupLayout.Alignment.TRAILING, javax.swing.GroupLayout.PREFERRED_SIZE, 35, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGroup(NP_DataPanel_2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(NP_BMI_Label, javax.swing.GroupLayout.PREFERRED_SIZE, 35, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(NP_BMI_Field, javax.swing.GroupLayout.PREFERRED_SIZE, 30, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(NP_BMI_Bt, javax.swing.GroupLayout.PREFERRED_SIZE, 30, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(NP_WaistHipRatio_Label, javax.swing.GroupLayout.PREFERRED_SIZE, 35, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(NP_WaistHipRatio_Field, javax.swing.GroupLayout.PREFERRED_SIZE, 30, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(NP_WaistHipRatio_Bt, javax.swing.GroupLayout.PREFERRED_SIZE, 30, javax.swing.GroupLayout.PREFERRED_SIZE)))
            .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
    );

    NP_DataPanel_3.setBackground(new java.awt.Color(153, 51, 255));
    NP_DataPanel_3.setBorder(javax.swing.BorderFactory.createEtchedBorder());

    NP_Medication_Label.setFont(new java.awt.Font("SansSerif", 1, 18)); // NOI18N
    NP_Medication_Label.setForeground(new java.awt.Color(255, 255, 255));
    NP_Medication_Label.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
    NP_Medication_Label.setText("Medication");

    NP_Chronic_Label.setFont(new java.awt.Font("SansSerif", 1, 18)); // NOI18N
    NP_Chronic_Label.setForeground(new java.awt.Color(255, 255, 255));
    NP_Chronic_Label.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
    NP_Chronic_Label.setText("Chronic Desease");

    NP_Medication_add_Bt.setFont(new java.awt.Font("SansSerif", 1, 16)); // NOI18N
    NP_Medication_add_Bt.setText("Add");
    NP_Medication_add_Bt.addActionListener(new java.awt.event.ActionListener() {
        public void actionPerformed(java.awt.event.ActionEvent evt) {
            NP_Medication_add_BtActionPerformed(evt);
        }
    });

    NP_MedicationTableModel = new javax.swing.table.DefaultTableModel(
        new Object [][]
        {},
        new String []
        {
            "Medication name"
        }

    )
    {public boolean isCellEditable(int row, int column){return true;}}
    ;
    NP_MedicationTable.setShowGrid(true);
    JTableHeader MedicationTable_header = NP_MedicationTable.getTableHeader();
    MedicationTable_header.setFont(new java.awt.Font("SansSerif", 1, 15));

    NP_MedicationTable.setFont(new java.awt.Font("SansSerif", 1, 15));
    NP_MedicationTable.setSelectionMode(0);
    NP_MedicationTable.setRowHeight(35);
    ListSelectionModel MedicationTable_cellSelectionModel = NP_MedicationTable.getSelectionModel();
    MedicationTable_cellSelectionModel.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);

    //QV_tableModel.setFont( "Serif", Font.BOLD, 15));
    NP_MedicationTable.setModel(NP_MedicationTableModel);
    NP_MedicationTable_ScrollPane.setViewportView(NP_MedicationTable);
    //MedicationTable.setAutoResizeMode(JTable.AUTO_RESIZE_OFF);

    NP_MedicationTable.setDefaultRenderer(Object.class, new WidthRenderer());
    //MedicationTable.setComponentOrientation(ComponentOrientation.RIGHT_TO_LEFT);

    NP_Medication_delete_Bt.setFont(new java.awt.Font("SansSerif", 1, 16)); // NOI18N
    NP_Medication_delete_Bt.setText("Delete");
    NP_Medication_delete_Bt.addActionListener(new java.awt.event.ActionListener() {
        public void actionPerformed(java.awt.event.ActionEvent evt) {
            NP_Medication_delete_BtActionPerformed(evt);
        }
    });

    NP_ChronicDesease_add_Bt.setFont(new java.awt.Font("SansSerif", 1, 16)); // NOI18N
    NP_ChronicDesease_add_Bt.setText("Add");
    NP_ChronicDesease_add_Bt.addActionListener(new java.awt.event.ActionListener() {
        public void actionPerformed(java.awt.event.ActionEvent evt) {
            NP_ChronicDesease_add_BtActionPerformed(evt);
        }
    });

    NP_ChronicDesease_delete_Bt.setFont(new java.awt.Font("SansSerif", 1, 16)); // NOI18N
    NP_ChronicDesease_delete_Bt.setText("Delete");
    NP_ChronicDesease_delete_Bt.addActionListener(new java.awt.event.ActionListener() {
        public void actionPerformed(java.awt.event.ActionEvent evt) {
            NP_ChronicDesease_delete_BtActionPerformed(evt);
        }
    });

    NP_ChronicDeseaseTableModel = new javax.swing.table.DefaultTableModel(
        new Object [][]
        {},
        new String []
        {
            "Chronic Desease name"
        }

    )
    {public boolean isCellEditable(int row, int column){return true;}}
    ;
    NP_ChronicDeseaseTable.setShowGrid(true);
    JTableHeader ChronicDeseaseTable_header = NP_ChronicDeseaseTable.getTableHeader();
    ChronicDeseaseTable_header.setFont(new java.awt.Font("SansSerif", 1, 15));

    NP_ChronicDeseaseTable.setFont(new java.awt.Font("SansSerif", 1, 15));
    NP_ChronicDeseaseTable.setSelectionMode(0);
    NP_ChronicDeseaseTable.setRowHeight(35);
    ListSelectionModel ChronicDeseaseTable_cellSelectionModel = NP_ChronicDeseaseTable.getSelectionModel();
    ChronicDeseaseTable_cellSelectionModel.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);

    //QV_tableModel.setFont( "Serif", Font.BOLD, 15));
    NP_ChronicDeseaseTable.setModel(NP_ChronicDeseaseTableModel);
    NP_ChronicDeseaseTable_ScrollPane.setViewportView(NP_ChronicDeseaseTable);
    //ChronicDeseaseTable.setAutoResizeMode(JTable.AUTO_RESIZE_OFF);

    NP_ChronicDeseaseTable.setDefaultRenderer(Object.class, new WidthRenderer());
    //MedicationTable.setComponentOrientation(ComponentOrientation.RIGHT_TO_LEFT);

    javax.swing.GroupLayout NP_DataPanel_3Layout = new javax.swing.GroupLayout(NP_DataPanel_3);
    NP_DataPanel_3.setLayout(NP_DataPanel_3Layout);
    NP_DataPanel_3Layout.setHorizontalGroup(
        NP_DataPanel_3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
        .addGroup(NP_DataPanel_3Layout.createSequentialGroup()
            .addGroup(NP_DataPanel_3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                .addGroup(NP_DataPanel_3Layout.createSequentialGroup()
                    .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addComponent(NP_Medication_Label)
                    .addGap(42, 42, 42)
                    .addComponent(NP_Medication_add_Bt, javax.swing.GroupLayout.PREFERRED_SIZE, 93, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addGap(66, 66, 66)
                    .addComponent(NP_Medication_delete_Bt, javax.swing.GroupLayout.PREFERRED_SIZE, 93, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addGap(185, 185, 185)
                    .addComponent(NP_Chronic_Label)
                    .addGap(39, 39, 39)
                    .addComponent(NP_ChronicDesease_add_Bt, javax.swing.GroupLayout.PREFERRED_SIZE, 93, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addGap(38, 38, 38)
                    .addComponent(NP_ChronicDesease_delete_Bt, javax.swing.GroupLayout.PREFERRED_SIZE, 93, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addGap(94, 94, 94))
                .addGroup(javax.swing.GroupLayout.Alignment.LEADING, NP_DataPanel_3Layout.createSequentialGroup()
                    .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addComponent(NP_MedicationTable_ScrollPane, javax.swing.GroupLayout.PREFERRED_SIZE, 500, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addGap(88, 88, 88)
                    .addComponent(NP_ChronicDeseaseTable_ScrollPane, javax.swing.GroupLayout.PREFERRED_SIZE, 500, javax.swing.GroupLayout.PREFERRED_SIZE)))
            .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
    );
    NP_DataPanel_3Layout.setVerticalGroup(
        NP_DataPanel_3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
        .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, NP_DataPanel_3Layout.createSequentialGroup()
            .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
            .addGroup(NP_DataPanel_3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                .addComponent(NP_Medication_add_Bt, javax.swing.GroupLayout.PREFERRED_SIZE, 36, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addComponent(NP_Medication_delete_Bt, javax.swing.GroupLayout.PREFERRED_SIZE, 35, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addComponent(NP_Medication_Label, javax.swing.GroupLayout.PREFERRED_SIZE, 35, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addComponent(NP_Chronic_Label, javax.swing.GroupLayout.PREFERRED_SIZE, 35, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addComponent(NP_ChronicDesease_add_Bt, javax.swing.GroupLayout.PREFERRED_SIZE, 36, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addComponent(NP_ChronicDesease_delete_Bt, javax.swing.GroupLayout.PREFERRED_SIZE, 35, javax.swing.GroupLayout.PREFERRED_SIZE))
            .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
            .addGroup(NP_DataPanel_3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                .addComponent(NP_ChronicDeseaseTable_ScrollPane, javax.swing.GroupLayout.DEFAULT_SIZE, 143, Short.MAX_VALUE)
                .addComponent(NP_MedicationTable_ScrollPane, javax.swing.GroupLayout.PREFERRED_SIZE, 0, Short.MAX_VALUE))
            .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
    );

    NP_DataPanel_4.setBackground(new java.awt.Color(255, 204, 204));
    NP_DataPanel_4.setBorder(javax.swing.BorderFactory.createEtchedBorder());

    NP_comments_Label.setFont(new java.awt.Font("SansSerif", 1, 22)); // NOI18N
    NP_comments_Label.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
    NP_comments_Label.setText("Other Comments");

    NP_Comments_TextArea.setColumns(20);
    NP_Comments_TextArea.setFont(new java.awt.Font("SansSerif", 1, 14)); // NOI18N
    NP_Comments_TextArea.setLineWrap(true);
    NP_Comments_TextArea.setRows(5);
    NP_Comments_TextArea_ScrollPane.setViewportView(NP_Comments_TextArea);
    //Save_Opers_Notes_TextArea.setComponentOrientation(ComponentOrientation.RIGHT_TO_LEFT);

    javax.swing.GroupLayout NP_DataPanel_4Layout = new javax.swing.GroupLayout(NP_DataPanel_4);
    NP_DataPanel_4.setLayout(NP_DataPanel_4Layout);
    NP_DataPanel_4Layout.setHorizontalGroup(
        NP_DataPanel_4Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
        .addGroup(NP_DataPanel_4Layout.createSequentialGroup()
            .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
            .addComponent(NP_comments_Label, javax.swing.GroupLayout.PREFERRED_SIZE, 223, javax.swing.GroupLayout.PREFERRED_SIZE)
            .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
            .addComponent(NP_Comments_TextArea_ScrollPane, javax.swing.GroupLayout.PREFERRED_SIZE, 992, javax.swing.GroupLayout.PREFERRED_SIZE)
            .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
    );
    NP_DataPanel_4Layout.setVerticalGroup(
        NP_DataPanel_4Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
        .addGroup(NP_DataPanel_4Layout.createSequentialGroup()
            .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
            .addComponent(NP_comments_Label)
            .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, NP_DataPanel_4Layout.createSequentialGroup()
            .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
            .addComponent(NP_Comments_TextArea_ScrollPane, javax.swing.GroupLayout.PREFERRED_SIZE, 62, javax.swing.GroupLayout.PREFERRED_SIZE)
            .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
    );

    javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
    getContentPane().setLayout(layout);
    layout.setHorizontalGroup(
        layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
        .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, layout.createSequentialGroup()
            .addContainerGap()
            .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                .addComponent(NP_DataPanel_4, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addComponent(NP_DataPanel_3, javax.swing.GroupLayout.Alignment.LEADING, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addComponent(NP_DataPanel_2, javax.swing.GroupLayout.Alignment.LEADING, javax.swing.GroupLayout.DEFAULT_SIZE, 0, Short.MAX_VALUE)
                .addComponent(NP_DataPanel_1, javax.swing.GroupLayout.Alignment.LEADING, javax.swing.GroupLayout.DEFAULT_SIZE, 0, Short.MAX_VALUE)
                .addComponent(NP_ToolBar, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
            .addContainerGap())
    );
    layout.setVerticalGroup(
        layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
        .addGroup(layout.createSequentialGroup()
            .addContainerGap()
            .addComponent(NP_ToolBar, javax.swing.GroupLayout.PREFERRED_SIZE, 63, javax.swing.GroupLayout.PREFERRED_SIZE)
            .addGap(10, 10, 10)
            .addComponent(NP_DataPanel_1, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
            .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
            .addComponent(NP_DataPanel_2, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
            .addGap(10, 10, 10)
            .addComponent(NP_DataPanel_3, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
            .addGap(18, 18, 18)
            .addComponent(NP_DataPanel_4, javax.swing.GroupLayout.DEFAULT_SIZE, 88, Short.MAX_VALUE)
            .addGap(10, 10, 10))
    );

    pack();
    }// </editor-fold>//GEN-END:initComponents
           
    private void NP_exitBtActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_NP_exitBtActionPerformed
        this.dispose();
    }//GEN-LAST:event_NP_exitBtActionPerformed

    private void NP_saveBtActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_NP_saveBtActionPerformed
        if((NP_PatientName_Field.getText().equals("")))
        {
            new Show_Message_Dialog(this ," Please enter Patient's Name at least ").setVisible(true);
        }
	else
        {
            NP_getEnteredData();
            try
            { 
                NP_save_Conn = new DietDB_Connection().getConnection();
                NP_save_Conn.setAutoCommit(false);
                String NP_save_Query = " select ID from Patients order by ID";
                NP_getLastP_ID_Stmt = NP_save_Conn.createStatement();
                NP_getPIDs_Rs = NP_getLastP_ID_Stmt.executeQuery(NP_save_Query);
                NP_last_Patient_ID = 0;
                
                while(NP_getPIDs_Rs.next())
                {
                    NP_last_Patient_ID = NP_getPIDs_Rs.getInt(1);
                }
                NP_new_Patient_ID = NP_last_Patient_ID + 1;
               
                NP_Patients_pstm = NP_save_Conn.prepareStatement("insert into Patients values(?,?,?,?,?,?,?)");
                
                NP_Patients_pstm.setInt(1,NP_new_Patient_ID);
                NP_Patients_pstm.setString(2,NP_PatentName);
                NP_Patients_pstm.setString(3,NP_Sex);
                NP_Patients_pstm.setInt(4,NP_Age);
                NP_Patients_pstm.setString(5,NP_Address);
                NP_Patients_pstm.setString(6,NP_mobil);
                NP_Patients_pstm.setString(7,NP_DietType); 
                
                NP_Patients_pstm.executeUpdate();
                NP_save_Conn.commit();
                
                
                NP_Visits_pstm = NP_save_Conn.prepareStatement("insert into Visits values(?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?)");
                
                int month = java.util.Calendar.getInstance().get(java.util.Calendar.MONTH)+1;
                int year = java.util.Calendar.getInstance().get(java.util.Calendar.YEAR);
                int day = java.util.Calendar.getInstance().get(java.util.Calendar.DAY_OF_MONTH);
                
                SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd");
                
                String visitDate = year+"-"+month+"-"+day;
                
                try 
                {
                    newVisit_Date = sdf.parse(visitDate);
                } 
                catch (ParseException ex) 
                {
                    Logger.getLogger(NewVisit_Frame.class.getName()).log(Level.SEVERE, null, ex);
                }
                    
                 
                NP_Visits_pstm.setInt(1,1);        
                NP_Visits_pstm.setInt(2,NP_new_Patient_ID);
                NP_Visits_pstm.setString(3,NP_PatentName);
                NP_Visits_pstm.setString(4,NP_Sex);
                NP_Visits_pstm.setInt(5,NP_Age);
                NP_Visits_pstm.setString(6,NP_Address);
                NP_Visits_pstm.setString(7,NP_mobil);
                NP_Visits_pstm.setString(8,NP_DietType);        
                NP_Visits_pstm.setFloat(9,NP_Wieght);
                NP_Visits_pstm.setFloat(10,NP_Height);
                NP_Visits_pstm.setDouble(11,NP_BMI);
                NP_Visits_pstm.setFloat(12,NP_WaistCercunference);
                NP_Visits_pstm.setFloat(13,NP_HipCircumference);
                NP_Visits_pstm.setFloat(14,NP_WaistHipRatio);
                NP_Visits_pstm.setFloat(15,NP_BreastCircumference);
                NP_Visits_pstm.setFloat(16,NP_SkinFold);
                NP_Visits_pstm.setObject(17,newVisit_Date);
                NP_Visits_pstm.setString(18,NP_Comments);
                
                NP_Visits_pstm.executeUpdate();
                NP_save_Conn.commit();
                
                
                for(int  i=0  ; i < NP_ChronicDeseaseTable.getRowCount();i++)
                {
                    if(!NP_ChronicDeseaseTable.getValueAt(i,0).toString().trim().equals(""))
                    {
                        NP_Chronic_pstm = NP_save_Conn.prepareStatement("insert into Patient_Chronic (PatientID,ChronicName) values(?,?)");
                        
                        NP_Chronic_pstm.setInt(1,NP_new_Patient_ID);
                        NP_Chronic_pstm.setString(2,NP_ChronicDeseaseTable.getValueAt(i,0).toString().trim());
                        
                        NP_Chronic_pstm.executeUpdate();
                    }
                }
                
                for(int  i=0  ; i < NP_MedicationTable.getRowCount();i++)
                    {
                        if(!NP_MedicationTable.getValueAt(i,0).toString().trim().equals(""))
                        {
                        NP_Medication_pstm = NP_save_Conn.prepareStatement("insert into Patient_Medication (PatientID,MedicationName,VisitID) "
                                + "values(?,?,?)");
                       
                        NP_Medication_pstm.setInt(1,NP_new_Patient_ID);
                        NP_Medication_pstm.setString(2,NP_MedicationTable.getValueAt(i,0).toString().trim());
                        NP_Medication_pstm.setInt(3,1);
                        NP_Medication_pstm.executeUpdate();   
                        }
                    }
                    
                
                NP_save_Conn.commit();
                new Show_Message_Dialog(this ,"New patient data has been saved").setVisible(true);
                
                ClearAllFields();           	
            }
					
            catch(SQLException | ClassNotFoundException sqe)
            {
                new SQL_ErrorMessag_Dialog(this ,"SQL Error : "+ sqe,"/Operations_Package/delete.png").setVisible(true);
            }
            finally
            {
                try
                {
                    if (NP_save_Conn != null) NP_save_Conn.close();
                    if (NP_getLastP_ID_Stmt != null) NP_getLastP_ID_Stmt.close();
                    if (NP_Patients_pstm != null) NP_Patients_pstm.close();
                    if (NP_Chronic_pstm != null) NP_Chronic_pstm.close();
                    if (NP_Medication_pstm != null) NP_Medication_pstm.close();
                    if (NP_getPIDs_Rs != null) NP_getPIDs_Rs.close();
                    if (NP_getLastP_ID_Stmt != null) NP_getLastP_ID_Stmt.close();
                }
                catch(SQLException se)
                {}
            }
        }
    }//GEN-LAST:event_NP_saveBtActionPerformed

    private void NP_Medication_add_BtActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_NP_Medication_add_BtActionPerformed
        String[]  newRow = new String[1] ;
        newRow[0] = "";
        NP_MedicationTableModel.addRow(newRow);
    }//GEN-LAST:event_NP_Medication_add_BtActionPerformed

    private void NP_Medication_delete_BtActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_NP_Medication_delete_BtActionPerformed
        if(!NP_MedicationTable.getSelectionModel().isSelectionEmpty())
        {
            NP_MedicationTableModel.removeRow(NP_MedicationTable.getSelectedRow());
        }
        else
        new Show_Message_Dialog(this ,"Please select the medication you need to delete").setVisible(true);
    }//GEN-LAST:event_NP_Medication_delete_BtActionPerformed

    private void NP_ChronicDesease_add_BtActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_NP_ChronicDesease_add_BtActionPerformed
        String[]  newRow = new String[1] ;
        newRow[0] = "";
        NP_ChronicDeseaseTableModel.addRow(newRow);
    }//GEN-LAST:event_NP_ChronicDesease_add_BtActionPerformed

    private void NP_ChronicDesease_delete_BtActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_NP_ChronicDesease_delete_BtActionPerformed
       
        if(!NP_ChronicDeseaseTable.getSelectionModel().isSelectionEmpty())
        {
            NP_ChronicDeseaseTableModel.removeRow(NP_ChronicDeseaseTable.getSelectedRow());
        }
        else
        new Show_Message_Dialog(this ,"Please select the chronic desease you need to delete").setVisible(true);
        
    }//GEN-LAST:event_NP_ChronicDesease_delete_BtActionPerformed

    private void NP_age_FieldKeyTyped(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_NP_age_FieldKeyTyped
        char ch = evt.getKeyChar();
        if(ch != '.')
        {
            if(ch < '0' || ch >'9' )
            evt.consume();
        }     
    }//GEN-LAST:event_NP_age_FieldKeyTyped

    private void NP_WaistCercunference_FieldKeyTyped(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_NP_WaistCercunference_FieldKeyTyped
        char ch = evt.getKeyChar();
        if(ch != '.')
        {
            if(ch < '0' || ch >'9' )
            evt.consume();
        }
    }//GEN-LAST:event_NP_WaistCercunference_FieldKeyTyped

    private void NP_BreastCircumference_FieldKeyTyped(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_NP_BreastCircumference_FieldKeyTyped
        char ch = evt.getKeyChar();
        if(ch != '.')
        {
            if(ch < '0' || ch >'9' )
            evt.consume();
        }
    }//GEN-LAST:event_NP_BreastCircumference_FieldKeyTyped

    private void NP_HipCircumference_FieldKeyTyped(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_NP_HipCircumference_FieldKeyTyped
        char ch = evt.getKeyChar();
        if(ch != '.')
        {
            if(ch < '0' || ch >'9' )
            evt.consume();
        }
    }//GEN-LAST:event_NP_HipCircumference_FieldKeyTyped

    private void NP_SkinFold_FieldKeyTyped(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_NP_SkinFold_FieldKeyTyped
        char ch = evt.getKeyChar();
        if(ch != '.')
        {
            if(ch < '0' || ch >'9' )
            evt.consume();
        }
    }//GEN-LAST:event_NP_SkinFold_FieldKeyTyped

    private void NP_Wieght_FieldKeyTyped(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_NP_Wieght_FieldKeyTyped
        char ch = evt.getKeyChar();
        if(ch != '.')
        {
            if(ch < '0' || ch >'9' )
            evt.consume();
        }
    }//GEN-LAST:event_NP_Wieght_FieldKeyTyped

    private void NP_Height_FieldKeyTyped(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_NP_Height_FieldKeyTyped
        char ch = evt.getKeyChar();
        if(ch != '.')
        {
            if(ch < '0' || ch >'9' )
            evt.consume();
        }
    }//GEN-LAST:event_NP_Height_FieldKeyTyped

    private void NP_BMI_BtActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_NP_BMI_BtActionPerformed
        if((NP_Height_Field.getText().equals("") || NP_Wieght_Field.getText().equals("") ))
        {
            new Show_Message_Dialog(this ," please inter the weight and height to calculate BMI ").setVisible(true);
        }
        else
        {
            double weight = Double.parseDouble(NP_Wieght_Field.getText());
            double height = Double.parseDouble(NP_Height_Field.getText())/100;
            double squarHeight = height*height;
            double bmi = weight / squarHeight;

            NP_BMI_Field.setText(String.format("%.2f", bmi));
        }
    }//GEN-LAST:event_NP_BMI_BtActionPerformed

    private void NP_WaistHipRatio_BtActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_NP_WaistHipRatio_BtActionPerformed
        if((NP_WaistCercunference_Field.getText().equals("") || NP_HipCircumference_Field.getText().equals("") ))
        {
            new Show_Message_Dialog(this ," please inter the Waist and hip circuferences to calculate their Ratio ").setVisible(true);
        }
        else
        {
            double waist = Double.parseDouble(NP_WaistCercunference_Field.getText());
            double hip = Double.parseDouble(NP_HipCircumference_Field.getText());
            double ratio = waist / hip;

            NP_WaistHipRatio_Field.setText(String.format("%.2f", ratio));
        }
    }//GEN-LAST:event_NP_WaistHipRatio_BtActionPerformed

    private void NP_newBtActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_NP_newBtActionPerformed
        ClearAllFields();

    }//GEN-LAST:event_NP_newBtActionPerformed
    
    private void NP_getEnteredData()
    {
        if(NP_PatientName_Field.getText().equals(""))
            NP_PatentName = "NA";
        else
            NP_PatentName = NP_PatientName_Field.getText();
        
        if(NP_Sex_Box.getSelectedIndex() ==0)
            NP_Sex = "NA";
        else
            NP_Sex = NP_Sex_Box.getSelectedItem().toString();
        
        if(NP_Address_Field.getText().equals(""))
            NP_Address = "NA";
        else
            NP_Address = NP_Address_Field.getText();
        
        if(NP_mobile_Field.getText().equals(""))
            NP_mobil = "NA";
        else
            NP_mobil = NP_mobile_Field.getText();
        
        if(NP_diteType_Field.getText().equals(""))
            NP_DietType = "NA";
        else
            NP_DietType = NP_diteType_Field.getText();
        
        if(NP_age_Field.getText().equals(""))
            NP_Age = 0;
        else
            NP_Age = Integer.parseInt(NP_age_Field.getText());
        
        if(NP_WaistCercunference_Field.getText().equals(""))
            NP_WaistCercunference = 0;
        else
        {
            NP_WaistCercunference = Float.parseFloat(NP_WaistCercunference_Field.getText());
            NP_WaistCercunference = Float.valueOf(NP_decimalFormat.format(NP_WaistCercunference));
        }
        
        if(NP_BreastCircumference_Field.getText().equals(""))
            NP_BreastCircumference = 0;
        else
        {
            NP_BreastCircumference = Float.parseFloat(NP_BreastCircumference_Field.getText());
            String NP_Breast = String.format("%.2f", NP_BreastCircumference);
            NP_BreastCircumference = Float.parseFloat(NP_Breast);
            
        }
        if(NP_HipCircumference_Field.getText().equals(""))
            NP_HipCircumference = 0;
        else
        {
            NP_HipCircumference = Float.parseFloat(NP_HipCircumference_Field.getText());
            String NP_Hip = String.format("%.2f", NP_HipCircumference);
            NP_HipCircumference = Float.parseFloat(NP_Hip);
        }
        
        if(NP_SkinFold_Field.getText().equals(""))
            NP_SkinFold = 0;
        
        else
        {
            NP_SkinFold = Float.parseFloat(NP_SkinFold_Field.getText());
            String NP_Fold = String.format("%.2f", NP_SkinFold);
            NP_SkinFold = Float.parseFloat(NP_Fold);
        }
        if(NP_Height_Field.getText().equals(""))
            NP_Height = 0;
        else
        {
            NP_Height = Float.parseFloat(NP_Height_Field.getText());
            String NP_Fold = String.format("%.2f", NP_Height);
            NP_Height = Float.parseFloat(NP_Fold);
        }
        
        if(NP_Wieght_Field.getText().equals(""))
            NP_Wieght = 0;
        else
        {
            NP_Wieght = Float.parseFloat(NP_Wieght_Field.getText());
            String NP_Fold = String.format("%.2f", NP_Wieght);
            NP_Wieght = Float.parseFloat(NP_Fold);
        }
        
        if(NP_BMI_Field.getText().equals(""))
            NP_BMI = 0;
        else
        {
            NP_BMI = Float.parseFloat(NP_BMI_Field.getText());
            String NP_Fold = String.format("%.2f", NP_BMI);
            NP_BMI = Float.parseFloat(NP_Fold);
        }
        if(NP_WaistHipRatio_Field.getText().equals(""))
            NP_WaistHipRatio = 0;
        else
        {
            NP_WaistHipRatio = Float.parseFloat(NP_WaistHipRatio_Field.getText());
            String NP_Fold = String.format("%.2f", NP_WaistHipRatio);
            NP_WaistHipRatio = Float.parseFloat(NP_Fold);
        }
        
        if(NP_Comments_TextArea.getText().equals(""))
            NP_Comments = " No Notes ";
        else 
            NP_Comments = NP_Comments_TextArea.getText();
        
    }
    private void ClearAllFields()
    {
        NP_PatientName_Field.setText("");
        NP_Address_Field.setText("");
        NP_mobile_Field.setText("");
        NP_age_Field.setText("");
        NP_diteType_Field.setText("");
        NP_Sex_Box.setSelectedIndex(0);
        
        NP_WaistCercunference_Field.setText("");
        NP_BreastCircumference_Field.setText("");
        NP_SkinFold_Field.setText("");
        NP_HipCircumference_Field.setText("");
        NP_Height_Field.setText("");
        NP_Wieght_Field.setText("");
        NP_BMI_Field.setText("");
        NP_WaistHipRatio_Field.setText("");
        
        NP_Comments_TextArea.setText("");
        
        if(NP_MedicationTable != null)
        {
           NP_MedicationTableModel.setRowCount(0);
        }
        
        if(NP_ChronicDeseaseTable != null)
        {
            NP_ChronicDeseaseTableModel.setRowCount(0);
        }  
    }
    private DefaultTableModel NP_ChronicDeseaseTableModel,NP_MedicationTableModel;
    private int NP_last_Patient_ID,NP_new_Patient_ID; 
    private Connection NP_save_Conn;             
    private PreparedStatement NP_Chronic_pstm,NP_Patients_pstm,NP_Medication_pstm,NP_Visits_pstm;
    private Statement NP_getLastP_ID_Stmt;
    private ResultSet NP_getPIDs_Rs;
    private Date newVisit_Date;
    private String NP_PatentName,NP_Sex,NP_mobil,NP_DietType,NP_Address,NP_Comments;
    private int NP_Age;
    private float NP_BMI,NP_WaistHipRatio,NP_WaistCercunference,NP_BreastCircumference,NP_SkinFold,NP_HipCircumference,NP_Height,NP_Wieght;
    private DecimalFormat NP_decimalFormat;
    
    
    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JTextField NP_Address_Field;
    private javax.swing.JButton NP_BMI_Bt;
    private javax.swing.JTextField NP_BMI_Field;
    private javax.swing.JLabel NP_BMI_Label;
    private javax.swing.JLabel NP_BMI_LabelUnit;
    private javax.swing.JLabel NP_BreastCircumferenceCM_Lbl;
    private javax.swing.JTextField NP_BreastCircumference_Field;
    private javax.swing.JLabel NP_BreastCircumference_Label;
    private javax.swing.JTable NP_ChronicDeseaseTable;
    private javax.swing.JScrollPane NP_ChronicDeseaseTable_ScrollPane;
    private javax.swing.JButton NP_ChronicDesease_add_Bt;
    private javax.swing.JButton NP_ChronicDesease_delete_Bt;
    private javax.swing.JLabel NP_Chronic_Label;
    private javax.swing.JTextArea NP_Comments_TextArea;
    private javax.swing.JScrollPane NP_Comments_TextArea_ScrollPane;
    private javax.swing.JPanel NP_DataPanel_1;
    private javax.swing.JPanel NP_DataPanel_2;
    private javax.swing.JPanel NP_DataPanel_3;
    private javax.swing.JPanel NP_DataPanel_4;
    private javax.swing.JLabel NP_HeightCM_Lbl;
    private javax.swing.JTextField NP_Height_Field;
    private javax.swing.JLabel NP_Height_Label;
    private javax.swing.JLabel NP_HipCircumferenceCM_Lbl;
    private javax.swing.JTextField NP_HipCircumference_Field;
    private javax.swing.JLabel NP_HipCircumference_Label;
    private javax.swing.JTable NP_MedicationTable;
    private javax.swing.JScrollPane NP_MedicationTable_ScrollPane;
    private javax.swing.JLabel NP_Medication_Label;
    private javax.swing.JButton NP_Medication_add_Bt;
    private javax.swing.JButton NP_Medication_delete_Bt;
    private javax.swing.JLabel NP_PatientAddress_Label;
    private javax.swing.JTextField NP_PatientName_Field;
    private javax.swing.JLabel NP_PatientName_Label;
    private javax.swing.JComboBox NP_Sex_Box;
    private javax.swing.JLabel NP_Sex_Lbl;
    private javax.swing.JLabel NP_SkinFoldCM_Lbl;
    private javax.swing.JTextField NP_SkinFold_Field;
    private javax.swing.JLabel NP_SkinFold_Label;
    private javax.swing.JToolBar NP_ToolBar;
    private javax.swing.JTextField NP_WaistCercunference_Field;
    private javax.swing.JLabel NP_WaistCircumferenceCM_Lbl;
    private javax.swing.JLabel NP_WaistCircumference_Label;
    private javax.swing.JButton NP_WaistHipRatio_Bt;
    private javax.swing.JTextField NP_WaistHipRatio_Field;
    private javax.swing.JLabel NP_WaistHipRatio_Label;
    private javax.swing.JLabel NP_WieghtCM_Lbl;
    private javax.swing.JTextField NP_Wieght_Field;
    private javax.swing.JLabel NP_Wieght_Label;
    private javax.swing.JTextField NP_age_Field;
    private javax.swing.JLabel NP_age_Label;
    private javax.swing.JLabel NP_comments_Label;
    private javax.swing.JTextField NP_diteType_Field;
    private javax.swing.JLabel NP_diteType_Label;
    private javax.swing.JButton NP_exitBt;
    private javax.swing.JTextField NP_mobile_Field;
    private javax.swing.JLabel NP_mobile_Label;
    private javax.swing.JButton NP_newBt;
    private javax.swing.JButton NP_saveBt;
    private javax.swing.JLabel NP_year_Label;
    // End of variables declaration//GEN-END:variables
}
