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
import java.util.ArrayList;
import java.util.Date;
import java.util.List;
import java.util.logging.Level;
import java.util.logging.Logger;
import javax.swing.ListSelectionModel;
import javax.swing.table.DefaultTableModel;
import javax.swing.table.JTableHeader;
/**
 *
 * @author Mos3b
 */
public class NewVisit_Frame extends javax.swing.JFrame {

    /**
     * Creates new form QEmpD_InternalFrame
     * @param patient_id
     */
    public NewVisit_Frame(int patient_id){
        initComponents();
        NV_Wieght_Field.requestFocus();
        NV_decimalFormat = new DecimalFormat("#.##");
        NV_Patient_ID = patient_id;
        NV_OldChronicDeseaseNames = new ArrayList<>();
        NV_NewChronicDeseaseNames = new ArrayList<>();
        try
            { 
                NV_VisitData_Conn = new DietDB_Connection().getConnection();
                String SO_save_Query = " select ID from Visits where PatientID = "+NV_Patient_ID+" order by ID";
                NV_getLastVisitNo_stmt = NV_VisitData_Conn.createStatement();
                NV_getLastVisitNo_Rs = NV_getLastVisitNo_stmt.executeQuery(SO_save_Query);
                NV_LastVisitNo = 0;
                
                while(NV_getLastVisitNo_Rs.next())
                {
                    NV_LastVisitNo = NV_getLastVisitNo_Rs.getInt(1);
                }
                NV_NewVisitNo = NV_LastVisitNo+1;
            }
        catch(SQLException | ClassNotFoundException sqe)
            {
                new SQL_ErrorMessag_Dialog(this ,"SQL Error : "+ sqe,"/Operations_Package/delete.png").setVisible(true);
            }
            finally
            {
                try
                {
                    if (NV_VisitData_Conn != null) NV_VisitData_Conn.close();
                    if (NV_getLastVisitNo_stmt != null) NV_getLastVisitNo_stmt.close();
                    if (NV_getLastVisitNo_Rs != null) NV_getLastVisitNo_Rs.close();
                    
                }
                catch(SQLException se)
                {}
            }
        
        get_Patient_Data(NV_Patient_ID,NV_LastVisitNo);
    }

    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        NV_ToolBar = new javax.swing.JToolBar();
        NV_saveBt = new javax.swing.JButton();
        NV_exitBt = new javax.swing.JButton();
        NV__DataPanel_1 = new javax.swing.JPanel();
        NV_Sex_Lbl = new javax.swing.JLabel();
        NV_Age_Label = new javax.swing.JLabel();
        NV_age_Field = new javax.swing.JTextField();
        NV_PatientName_Label = new javax.swing.JLabel();
        NV_PatientName_Field = new javax.swing.JTextField();
        NV_year_Label = new javax.swing.JLabel();
        NV_Address_Label = new javax.swing.JLabel();
        NV_Address_Field = new javax.swing.JTextField();
        NV_mobile_Label = new javax.swing.JLabel();
        NV_mobile_Field = new javax.swing.JTextField();
        NV_diteType_Label = new javax.swing.JLabel();
        NV_diteType_Field = new javax.swing.JTextField();
        NV_Sex_Box = new javax.swing.JComboBox();
        NV_DataPanel_2 = new javax.swing.JPanel();
        NV_WaistCircumferenceCM_Lbl = new javax.swing.JLabel();
        NV_WaistCircumference_Label = new javax.swing.JLabel();
        NV_WaistCercunference_Field = new javax.swing.JTextField();
        NV_Wieght_Label = new javax.swing.JLabel();
        NV_Wieght_Field = new javax.swing.JTextField();
        NV_Height_Label = new javax.swing.JLabel();
        NV_Height_Field = new javax.swing.JTextField();
        NV_HipCircumference_Label = new javax.swing.JLabel();
        NV_HipCircumference_Field = new javax.swing.JTextField();
        NV_HipCircumferenceCM_Lbl = new javax.swing.JLabel();
        NV_WieghtKg_Lbl = new javax.swing.JLabel();
        NV_HeightCM_Lbl = new javax.swing.JLabel();
        NV_BreastCircumference_Label = new javax.swing.JLabel();
        NV_BreastCircumference_Field = new javax.swing.JTextField();
        NV_BreastCircumferenceCM_Lbl = new javax.swing.JLabel();
        NV_SkinFold_Label = new javax.swing.JLabel();
        NV_SkinFold_Field = new javax.swing.JTextField();
        NV_SkinFoldCM_Lbl = new javax.swing.JLabel();
        NV_BMI_Label = new javax.swing.JLabel();
        NV_BMI_Field = new javax.swing.JTextField();
        NV_BMI_LabelUnit = new javax.swing.JLabel();
        NV_BMI_Bt = new javax.swing.JButton();
        NV_WaistHipRatio_Label = new javax.swing.JLabel();
        NV_WaistHipRatio_Field = new javax.swing.JTextField();
        NV_WaistHipRatio_Bt = new javax.swing.JButton();
        NV_DataPanel_3 = new javax.swing.JPanel();
        NV_Medication_Label = new javax.swing.JLabel();
        NV_ChronicDesease_Label = new javax.swing.JLabel();
        NV_Medication_add_Bt = new javax.swing.JButton();
        NV_MedicationTable_ScrollPane = new javax.swing.JScrollPane();
        NV_MedicationTable = new javax.swing.JTable();
        NV_Medication_delete_Bt = new javax.swing.JButton();
        NV_ChronicDesease_add_Bt = new javax.swing.JButton();
        NV_ChronicDesease_delete_Bt = new javax.swing.JButton();
        NV_ChronicDeseaseTable_ScrollPane = new javax.swing.JScrollPane();
        NV_ChronicDeseaseTable = new javax.swing.JTable();
        NV_DataPanel_4 = new javax.swing.JPanel();
        NV_Comments_Label = new javax.swing.JLabel();
        NV_Comments_TextArea_ScrollPane = new javax.swing.JScrollPane();
        NV_Comments_TextArea = new javax.swing.JTextArea();

        setDefaultCloseOperation(javax.swing.WindowConstants.DISPOSE_ON_CLOSE);
        setTitle("Record New Visit");
        setBackground(new java.awt.Color(204, 255, 255));

        NV_ToolBar.setBorder(javax.swing.BorderFactory.createEtchedBorder());
        NV_ToolBar.setRollover(true);
        //Save_Opers_ToolBar.setComponentOrientation(ComponentOrientation.RIGHT_TO_LEFT);

        NV_saveBt.setIcon(new javax.swing.ImageIcon(getClass().getResource("/Diet_System_Package/save.png"))); // NOI18N
        NV_saveBt.setText("Save");
        NV_saveBt.setToolTipText("Save Patient Data");
        NV_saveBt.setBorder(javax.swing.BorderFactory.createBevelBorder(javax.swing.border.BevelBorder.RAISED));
        NV_saveBt.setFocusable(false);
        NV_saveBt.setHorizontalTextPosition(javax.swing.SwingConstants.CENTER);
        NV_saveBt.setMaximumSize(new java.awt.Dimension(80, 50));
        NV_saveBt.setPreferredSize(new java.awt.Dimension(70, 50));
        NV_saveBt.setVerticalTextPosition(javax.swing.SwingConstants.BOTTOM);
        NV_saveBt.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                NV_saveBtActionPerformed(evt);
            }
        });
        NV_ToolBar.add(NV_saveBt);

        NV_exitBt.setIcon(new javax.swing.ImageIcon(getClass().getResource("/Diet_System_Package/exit.png"))); // NOI18N
        NV_exitBt.setText("  Exit  ");
        NV_exitBt.setToolTipText("Exit");
        NV_exitBt.setBorder(javax.swing.BorderFactory.createBevelBorder(javax.swing.border.BevelBorder.RAISED));
        NV_exitBt.setFocusable(false);
        NV_exitBt.setHorizontalTextPosition(javax.swing.SwingConstants.CENTER);
        NV_exitBt.setMaximumSize(new java.awt.Dimension(80, 50));
        NV_exitBt.setPreferredSize(new java.awt.Dimension(70, 50));
        NV_exitBt.setVerticalTextPosition(javax.swing.SwingConstants.BOTTOM);
        NV_exitBt.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                NV_exitBtActionPerformed(evt);
            }
        });
        NV_ToolBar.add(NV_exitBt);

        NV__DataPanel_1.setBackground(new java.awt.Color(153, 0, 153));
        NV__DataPanel_1.setBorder(javax.swing.BorderFactory.createEtchedBorder());

        NV_Sex_Lbl.setFont(new java.awt.Font("SansSerif", 1, 18)); // NOI18N
        NV_Sex_Lbl.setForeground(new java.awt.Color(255, 255, 255));
        NV_Sex_Lbl.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        NV_Sex_Lbl.setText("Sex");

        NV_Age_Label.setFont(new java.awt.Font("SansSerif", 1, 18)); // NOI18N
        NV_Age_Label.setForeground(new java.awt.Color(255, 255, 255));
        NV_Age_Label.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        NV_Age_Label.setText("Age");

        NV_age_Field.setBackground(new java.awt.Color(204, 204, 204));
        NV_age_Field.setFont(new java.awt.Font("SansSerif", 1, 14)); // NOI18N
        NV_age_Field.setHorizontalAlignment(javax.swing.JTextField.CENTER);
        NV_age_Field.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyTyped(java.awt.event.KeyEvent evt) {
                NV_age_FieldKeyTyped(evt);
            }
        });

        NV_PatientName_Label.setFont(new java.awt.Font("SansSerif", 1, 18)); // NOI18N
        NV_PatientName_Label.setForeground(new java.awt.Color(255, 255, 255));
        NV_PatientName_Label.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        NV_PatientName_Label.setText("Patient Name");

        NV_PatientName_Field.setEditable(false);
        NV_PatientName_Field.setBackground(new java.awt.Color(204, 204, 204));
        NV_PatientName_Field.setFont(new java.awt.Font("SansSerif", 1, 14)); // NOI18N
        NV_PatientName_Field.setHorizontalAlignment(javax.swing.JTextField.CENTER);

        NV_year_Label.setFont(new java.awt.Font("SansSerif", 1, 18)); // NOI18N
        NV_year_Label.setForeground(new java.awt.Color(255, 255, 255));
        NV_year_Label.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        NV_year_Label.setText("Years");

        NV_Address_Label.setFont(new java.awt.Font("SansSerif", 1, 18)); // NOI18N
        NV_Address_Label.setForeground(new java.awt.Color(255, 255, 255));
        NV_Address_Label.setHorizontalAlignment(javax.swing.SwingConstants.RIGHT);
        NV_Address_Label.setText("Address");

        NV_Address_Field.setBackground(new java.awt.Color(204, 204, 204));
        NV_Address_Field.setFont(new java.awt.Font("SansSerif", 1, 14)); // NOI18N
        NV_Address_Field.setHorizontalAlignment(javax.swing.JTextField.CENTER);

        NV_mobile_Label.setFont(new java.awt.Font("SansSerif", 1, 18)); // NOI18N
        NV_mobile_Label.setForeground(new java.awt.Color(255, 255, 255));
        NV_mobile_Label.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        NV_mobile_Label.setText("Mobile");

        NV_mobile_Field.setBackground(new java.awt.Color(204, 204, 204));
        NV_mobile_Field.setFont(new java.awt.Font("SansSerif", 1, 14)); // NOI18N
        NV_mobile_Field.setHorizontalAlignment(javax.swing.JTextField.CENTER);

        NV_diteType_Label.setFont(new java.awt.Font("SansSerif", 1, 18)); // NOI18N
        NV_diteType_Label.setForeground(new java.awt.Color(255, 255, 255));
        NV_diteType_Label.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        NV_diteType_Label.setText("Diet Type");

        NV_diteType_Field.setBackground(new java.awt.Color(204, 204, 204));
        NV_diteType_Field.setFont(new java.awt.Font("SansSerif", 1, 14)); // NOI18N
        NV_diteType_Field.setHorizontalAlignment(javax.swing.JTextField.CENTER);

        NV_Sex_Box.setBackground(new java.awt.Color(204, 204, 204));
        NV_Sex_Box.setFont(new java.awt.Font("SansSerif", 1, 14)); // NOI18N
        NV_Sex_Box.setPreferredSize(new java.awt.Dimension(40, 40));
        NV_Sex_Box.setModel(new javax.swing.DefaultComboBoxModel(new String[]
            { " ","Female","Male" }));
    //Save_Opers_Type_Box.setComponentOrientation(ComponentOrientation.RIGHT_TO_LEFT);

    javax.swing.GroupLayout NV__DataPanel_1Layout = new javax.swing.GroupLayout(NV__DataPanel_1);
    NV__DataPanel_1.setLayout(NV__DataPanel_1Layout);
    NV__DataPanel_1Layout.setHorizontalGroup(
        NV__DataPanel_1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
        .addGroup(NV__DataPanel_1Layout.createSequentialGroup()
            .addContainerGap(44, Short.MAX_VALUE)
            .addGroup(NV__DataPanel_1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                .addGroup(NV__DataPanel_1Layout.createSequentialGroup()
                    .addComponent(NV_Address_Label, javax.swing.GroupLayout.PREFERRED_SIZE, 114, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addGap(18, 18, 18)
                    .addComponent(NV_Address_Field, javax.swing.GroupLayout.PREFERRED_SIZE, 270, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGroup(NV__DataPanel_1Layout.createSequentialGroup()
                    .addComponent(NV_PatientName_Label)
                    .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                    .addComponent(NV_PatientName_Field)))
            .addGap(60, 60, 60)
            .addGroup(NV__DataPanel_1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                .addComponent(NV_Sex_Lbl, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addComponent(NV_mobile_Label, javax.swing.GroupLayout.DEFAULT_SIZE, 79, Short.MAX_VALUE))
            .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
            .addGroup(NV__DataPanel_1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                .addComponent(NV_Sex_Box, 0, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addComponent(NV_mobile_Field, javax.swing.GroupLayout.DEFAULT_SIZE, 225, Short.MAX_VALUE))
            .addGap(59, 59, 59)
            .addGroup(NV__DataPanel_1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                .addComponent(NV_diteType_Label, javax.swing.GroupLayout.Alignment.TRAILING)
                .addComponent(NV_Age_Label, javax.swing.GroupLayout.Alignment.TRAILING, javax.swing.GroupLayout.PREFERRED_SIZE, 84, javax.swing.GroupLayout.PREFERRED_SIZE))
            .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
            .addGroup(NV__DataPanel_1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                .addGroup(NV__DataPanel_1Layout.createSequentialGroup()
                    .addComponent(NV_age_Field, javax.swing.GroupLayout.PREFERRED_SIZE, 88, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                    .addComponent(NV_year_Label))
                .addComponent(NV_diteType_Field, javax.swing.GroupLayout.PREFERRED_SIZE, 215, javax.swing.GroupLayout.PREFERRED_SIZE))
            .addContainerGap(44, Short.MAX_VALUE))
    );
    NV__DataPanel_1Layout.setVerticalGroup(
        NV__DataPanel_1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
        .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, NV__DataPanel_1Layout.createSequentialGroup()
            .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
            .addGroup(NV__DataPanel_1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                .addComponent(NV_PatientName_Field, javax.swing.GroupLayout.Alignment.TRAILING, javax.swing.GroupLayout.PREFERRED_SIZE, 30, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, NV__DataPanel_1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(NV_age_Field, javax.swing.GroupLayout.PREFERRED_SIZE, 30, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(NV_Age_Label, javax.swing.GroupLayout.PREFERRED_SIZE, 35, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(NV_year_Label, javax.swing.GroupLayout.PREFERRED_SIZE, 35, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, NV__DataPanel_1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(NV_Sex_Lbl, javax.swing.GroupLayout.PREFERRED_SIZE, 36, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(NV_Sex_Box, javax.swing.GroupLayout.PREFERRED_SIZE, 30, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addComponent(NV_PatientName_Label, javax.swing.GroupLayout.PREFERRED_SIZE, 35, javax.swing.GroupLayout.PREFERRED_SIZE))
            .addGap(10, 10, 10)
            .addGroup(NV__DataPanel_1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                .addComponent(NV_Address_Label, javax.swing.GroupLayout.PREFERRED_SIZE, 35, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addComponent(NV_diteType_Label, javax.swing.GroupLayout.PREFERRED_SIZE, 35, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addComponent(NV_diteType_Field, javax.swing.GroupLayout.PREFERRED_SIZE, 30, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addComponent(NV_Address_Field, javax.swing.GroupLayout.PREFERRED_SIZE, 30, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addComponent(NV_mobile_Label, javax.swing.GroupLayout.PREFERRED_SIZE, 35, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addComponent(NV_mobile_Field, javax.swing.GroupLayout.PREFERRED_SIZE, 30, javax.swing.GroupLayout.PREFERRED_SIZE))
            .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
    );

    NV_DataPanel_2.setBackground(new java.awt.Color(0, 153, 153));
    NV_DataPanel_2.setBorder(javax.swing.BorderFactory.createEtchedBorder());

    NV_WaistCircumferenceCM_Lbl.setFont(new java.awt.Font("SansSerif", 1, 16)); // NOI18N
    NV_WaistCircumferenceCM_Lbl.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
    NV_WaistCircumferenceCM_Lbl.setText("Cm");

    NV_WaistCircumference_Label.setBackground(new java.awt.Color(255, 255, 255));
    NV_WaistCircumference_Label.setFont(new java.awt.Font("SansSerif", 1, 18)); // NOI18N
    NV_WaistCircumference_Label.setHorizontalAlignment(javax.swing.SwingConstants.RIGHT);
    NV_WaistCircumference_Label.setText("Waist Circumference");

    NV_WaistCercunference_Field.setFont(new java.awt.Font("SansSerif", 1, 14)); // NOI18N
    NV_WaistCercunference_Field.setHorizontalAlignment(javax.swing.JTextField.CENTER);
    NV_WaistCercunference_Field.setNextFocusableComponent(NV_HipCircumference_Field);
    NV_WaistCercunference_Field.addKeyListener(new java.awt.event.KeyAdapter() {
        public void keyTyped(java.awt.event.KeyEvent evt) {
            NV_WaistCercunference_FieldKeyTyped(evt);
        }
    });

    NV_Wieght_Label.setFont(new java.awt.Font("SansSerif", 1, 18)); // NOI18N
    NV_Wieght_Label.setHorizontalAlignment(javax.swing.SwingConstants.RIGHT);
    NV_Wieght_Label.setText("Wieght");

    NV_Wieght_Field.setFont(new java.awt.Font("SansSerif", 1, 14)); // NOI18N
    NV_Wieght_Field.setHorizontalAlignment(javax.swing.JTextField.CENTER);
    NV_Wieght_Field.setNextFocusableComponent(NV_Height_Field);
    NV_Wieght_Field.addKeyListener(new java.awt.event.KeyAdapter() {
        public void keyTyped(java.awt.event.KeyEvent evt) {
            NV_Wieght_FieldKeyTyped(evt);
        }
    });

    NV_Height_Label.setFont(new java.awt.Font("SansSerif", 1, 18)); // NOI18N
    NV_Height_Label.setHorizontalAlignment(javax.swing.SwingConstants.RIGHT);
    NV_Height_Label.setText("Height");

    NV_Height_Field.setFont(new java.awt.Font("SansSerif", 1, 14)); // NOI18N
    NV_Height_Field.setHorizontalAlignment(javax.swing.JTextField.CENTER);
    NV_Height_Field.setNextFocusableComponent(NV_WaistCercunference_Field);
    NV_Height_Field.addKeyListener(new java.awt.event.KeyAdapter() {
        public void keyTyped(java.awt.event.KeyEvent evt) {
            NV_Height_FieldKeyTyped(evt);
        }
    });

    NV_HipCircumference_Label.setFont(new java.awt.Font("SansSerif", 1, 18)); // NOI18N
    NV_HipCircumference_Label.setHorizontalAlignment(javax.swing.SwingConstants.RIGHT);
    NV_HipCircumference_Label.setText("Hip Circumference");

    NV_HipCircumference_Field.setFont(new java.awt.Font("SansSerif", 1, 14)); // NOI18N
    NV_HipCircumference_Field.setHorizontalAlignment(javax.swing.JTextField.CENTER);
    NV_HipCircumference_Field.setNextFocusableComponent(NV_BreastCircumference_Field);
    NV_HipCircumference_Field.addKeyListener(new java.awt.event.KeyAdapter() {
        public void keyTyped(java.awt.event.KeyEvent evt) {
            NV_HipCircumference_FieldKeyTyped(evt);
        }
    });

    NV_HipCircumferenceCM_Lbl.setFont(new java.awt.Font("SansSerif", 1, 16)); // NOI18N
    NV_HipCircumferenceCM_Lbl.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
    NV_HipCircumferenceCM_Lbl.setText("Cm");

    NV_WieghtKg_Lbl.setFont(new java.awt.Font("SansSerif", 1, 16)); // NOI18N
    NV_WieghtKg_Lbl.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
    NV_WieghtKg_Lbl.setText("Kg");

    NV_HeightCM_Lbl.setFont(new java.awt.Font("SansSerif", 1, 16)); // NOI18N
    NV_HeightCM_Lbl.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
    NV_HeightCM_Lbl.setText("Cm");

    NV_BreastCircumference_Label.setFont(new java.awt.Font("SansSerif", 1, 18)); // NOI18N
    NV_BreastCircumference_Label.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
    NV_BreastCircumference_Label.setText("Breast Circumference");

    NV_BreastCircumference_Field.setFont(new java.awt.Font("SansSerif", 1, 14)); // NOI18N
    NV_BreastCircumference_Field.setHorizontalAlignment(javax.swing.JTextField.CENTER);
    NV_BreastCircumference_Field.setNextFocusableComponent(NV_SkinFold_Field);
    NV_BreastCircumference_Field.addKeyListener(new java.awt.event.KeyAdapter() {
        public void keyTyped(java.awt.event.KeyEvent evt) {
            NV_BreastCircumference_FieldKeyTyped(evt);
        }
    });

    NV_BreastCircumferenceCM_Lbl.setFont(new java.awt.Font("SansSerif", 1, 16)); // NOI18N
    NV_BreastCircumferenceCM_Lbl.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
    NV_BreastCircumferenceCM_Lbl.setText("Cm");

    NV_SkinFold_Label.setFont(new java.awt.Font("SansSerif", 1, 18)); // NOI18N
    NV_SkinFold_Label.setHorizontalAlignment(javax.swing.SwingConstants.RIGHT);
    NV_SkinFold_Label.setText("Skin Fold");

    NV_SkinFold_Field.setFont(new java.awt.Font("SansSerif", 1, 14)); // NOI18N
    NV_SkinFold_Field.setHorizontalAlignment(javax.swing.JTextField.CENTER);
    NV_SkinFold_Field.addKeyListener(new java.awt.event.KeyAdapter() {
        public void keyTyped(java.awt.event.KeyEvent evt) {
            NV_SkinFold_FieldKeyTyped(evt);
        }
    });

    NV_SkinFoldCM_Lbl.setFont(new java.awt.Font("SansSerif", 1, 16)); // NOI18N
    NV_SkinFoldCM_Lbl.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
    NV_SkinFoldCM_Lbl.setText("Cm");

    NV_BMI_Label.setFont(new java.awt.Font("SansSerif", 1, 18)); // NOI18N
    NV_BMI_Label.setHorizontalAlignment(javax.swing.SwingConstants.RIGHT);
    NV_BMI_Label.setText("BMI");

    NV_BMI_Field.setEditable(false);
    NV_BMI_Field.setFont(new java.awt.Font("SansSerif", 1, 14)); // NOI18N
    NV_BMI_Field.setHorizontalAlignment(javax.swing.JTextField.CENTER);

    NV_BMI_LabelUnit.setFont(new java.awt.Font("SansSerif", 1, 16)); // NOI18N
    NV_BMI_LabelUnit.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
    NV_BMI_LabelUnit.setText("<html>Kg / m<sup>2</sup></html>");

    NV_BMI_Bt.setFont(new java.awt.Font("SansSerif", 1, 16)); // NOI18N
    NV_BMI_Bt.setText("Calculate");
    NV_BMI_Bt.addActionListener(new java.awt.event.ActionListener() {
        public void actionPerformed(java.awt.event.ActionEvent evt) {
            NV_BMI_BtActionPerformed(evt);
        }
    });

    NV_WaistHipRatio_Label.setFont(new java.awt.Font("SansSerif", 1, 18)); // NOI18N
    NV_WaistHipRatio_Label.setHorizontalAlignment(javax.swing.SwingConstants.RIGHT);
    NV_WaistHipRatio_Label.setText("Waist / Hip Ratio");

    NV_WaistHipRatio_Field.setEditable(false);
    NV_WaistHipRatio_Field.setFont(new java.awt.Font("SansSerif", 1, 14)); // NOI18N
    NV_WaistHipRatio_Field.setHorizontalAlignment(javax.swing.JTextField.CENTER);

    NV_WaistHipRatio_Bt.setFont(new java.awt.Font("SansSerif", 1, 16)); // NOI18N
    NV_WaistHipRatio_Bt.setText("Calculate");
    NV_WaistHipRatio_Bt.addActionListener(new java.awt.event.ActionListener() {
        public void actionPerformed(java.awt.event.ActionEvent evt) {
            NV_WaistHipRatio_BtActionPerformed(evt);
        }
    });

    javax.swing.GroupLayout NV_DataPanel_2Layout = new javax.swing.GroupLayout(NV_DataPanel_2);
    NV_DataPanel_2.setLayout(NV_DataPanel_2Layout);
    NV_DataPanel_2Layout.setHorizontalGroup(
        NV_DataPanel_2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
        .addGroup(NV_DataPanel_2Layout.createSequentialGroup()
            .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
            .addGroup(NV_DataPanel_2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                .addGroup(NV_DataPanel_2Layout.createSequentialGroup()
                    .addComponent(NV_BMI_Bt)
                    .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                    .addComponent(NV_BMI_Label, javax.swing.GroupLayout.PREFERRED_SIZE, 58, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addComponent(NV_Wieght_Label, javax.swing.GroupLayout.PREFERRED_SIZE, 167, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addComponent(NV_Height_Label, javax.swing.GroupLayout.PREFERRED_SIZE, 167, javax.swing.GroupLayout.PREFERRED_SIZE))
            .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
            .addGroup(NV_DataPanel_2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING, false)
                .addComponent(NV_Height_Field, javax.swing.GroupLayout.Alignment.LEADING, javax.swing.GroupLayout.DEFAULT_SIZE, 100, Short.MAX_VALUE)
                .addComponent(NV_Wieght_Field, javax.swing.GroupLayout.Alignment.LEADING)
                .addComponent(NV_BMI_Field))
            .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
            .addGroup(NV_DataPanel_2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                .addComponent(NV_HeightCM_Lbl, javax.swing.GroupLayout.PREFERRED_SIZE, 47, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addComponent(NV_WieghtKg_Lbl, javax.swing.GroupLayout.PREFERRED_SIZE, 47, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addComponent(NV_BMI_LabelUnit, javax.swing.GroupLayout.PREFERRED_SIZE, 75, javax.swing.GroupLayout.PREFERRED_SIZE))
            .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
            .addGroup(NV_DataPanel_2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                .addGroup(NV_DataPanel_2Layout.createSequentialGroup()
                    .addComponent(NV_WaistHipRatio_Bt)
                    .addGap(13, 13, 13)
                    .addComponent(NV_WaistHipRatio_Label, javax.swing.GroupLayout.PREFERRED_SIZE, 145, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                    .addComponent(NV_WaistHipRatio_Field, javax.swing.GroupLayout.PREFERRED_SIZE, 89, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGroup(NV_DataPanel_2Layout.createSequentialGroup()
                    .addComponent(NV_HipCircumference_Label, javax.swing.GroupLayout.PREFERRED_SIZE, 263, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                    .addComponent(NV_HipCircumference_Field, javax.swing.GroupLayout.PREFERRED_SIZE, 90, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGroup(NV_DataPanel_2Layout.createSequentialGroup()
                    .addComponent(NV_WaistCircumference_Label, javax.swing.GroupLayout.PREFERRED_SIZE, 263, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                    .addComponent(NV_WaistCercunference_Field, javax.swing.GroupLayout.PREFERRED_SIZE, 90, javax.swing.GroupLayout.PREFERRED_SIZE)))
            .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
            .addGroup(NV_DataPanel_2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                .addComponent(NV_WaistCircumferenceCM_Lbl, javax.swing.GroupLayout.PREFERRED_SIZE, 47, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addComponent(NV_HipCircumferenceCM_Lbl, javax.swing.GroupLayout.PREFERRED_SIZE, 47, javax.swing.GroupLayout.PREFERRED_SIZE))
            .addGap(20, 20, 20)
            .addGroup(NV_DataPanel_2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                .addComponent(NV_BreastCircumference_Label, javax.swing.GroupLayout.Alignment.TRAILING)
                .addComponent(NV_SkinFold_Label, javax.swing.GroupLayout.Alignment.TRAILING, javax.swing.GroupLayout.PREFERRED_SIZE, 192, javax.swing.GroupLayout.PREFERRED_SIZE))
            .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
            .addGroup(NV_DataPanel_2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                .addComponent(NV_SkinFold_Field, javax.swing.GroupLayout.DEFAULT_SIZE, 100, Short.MAX_VALUE)
                .addComponent(NV_BreastCircumference_Field))
            .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
            .addGroup(NV_DataPanel_2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                .addComponent(NV_BreastCircumferenceCM_Lbl, javax.swing.GroupLayout.PREFERRED_SIZE, 47, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addComponent(NV_SkinFoldCM_Lbl, javax.swing.GroupLayout.PREFERRED_SIZE, 47, javax.swing.GroupLayout.PREFERRED_SIZE))
            .addContainerGap(63, Short.MAX_VALUE))
    );
    NV_DataPanel_2Layout.setVerticalGroup(
        NV_DataPanel_2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
        .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, NV_DataPanel_2Layout.createSequentialGroup()
            .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
            .addGroup(NV_DataPanel_2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                .addComponent(NV_WaistCircumference_Label, javax.swing.GroupLayout.PREFERRED_SIZE, 35, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addComponent(NV_WaistCercunference_Field, javax.swing.GroupLayout.PREFERRED_SIZE, 30, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addComponent(NV_WaistCircumferenceCM_Lbl, javax.swing.GroupLayout.PREFERRED_SIZE, 36, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addComponent(NV_BreastCircumference_Label, javax.swing.GroupLayout.PREFERRED_SIZE, 35, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addComponent(NV_BreastCircumference_Field, javax.swing.GroupLayout.PREFERRED_SIZE, 30, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addComponent(NV_BreastCircumferenceCM_Lbl, javax.swing.GroupLayout.PREFERRED_SIZE, 36, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addComponent(NV_Wieght_Label, javax.swing.GroupLayout.PREFERRED_SIZE, 35, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addComponent(NV_WieghtKg_Lbl, javax.swing.GroupLayout.PREFERRED_SIZE, 36, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addComponent(NV_Wieght_Field, javax.swing.GroupLayout.PREFERRED_SIZE, 30, javax.swing.GroupLayout.PREFERRED_SIZE))
            .addGap(10, 10, 10)
            .addGroup(NV_DataPanel_2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                .addComponent(NV_HipCircumference_Label, javax.swing.GroupLayout.PREFERRED_SIZE, 35, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addComponent(NV_HipCircumference_Field, javax.swing.GroupLayout.PREFERRED_SIZE, 30, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addComponent(NV_HipCircumferenceCM_Lbl, javax.swing.GroupLayout.PREFERRED_SIZE, 36, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addComponent(NV_SkinFold_Field, javax.swing.GroupLayout.PREFERRED_SIZE, 30, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addComponent(NV_SkinFoldCM_Lbl, javax.swing.GroupLayout.PREFERRED_SIZE, 36, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addComponent(NV_SkinFold_Label, javax.swing.GroupLayout.PREFERRED_SIZE, 35, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addComponent(NV_Height_Label, javax.swing.GroupLayout.PREFERRED_SIZE, 35, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addComponent(NV_HeightCM_Lbl, javax.swing.GroupLayout.PREFERRED_SIZE, 36, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addComponent(NV_Height_Field, javax.swing.GroupLayout.PREFERRED_SIZE, 30, javax.swing.GroupLayout.PREFERRED_SIZE))
            .addGap(10, 10, 10)
            .addGroup(NV_DataPanel_2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                .addComponent(NV_BMI_Label, javax.swing.GroupLayout.PREFERRED_SIZE, 35, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addComponent(NV_BMI_Field, javax.swing.GroupLayout.PREFERRED_SIZE, 30, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addComponent(NV_BMI_Bt, javax.swing.GroupLayout.PREFERRED_SIZE, 30, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addComponent(NV_WaistHipRatio_Bt, javax.swing.GroupLayout.PREFERRED_SIZE, 30, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addComponent(NV_BMI_LabelUnit, javax.swing.GroupLayout.PREFERRED_SIZE, 35, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addComponent(NV_WaistHipRatio_Label, javax.swing.GroupLayout.PREFERRED_SIZE, 36, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addComponent(NV_WaistHipRatio_Field, javax.swing.GroupLayout.PREFERRED_SIZE, 30, javax.swing.GroupLayout.PREFERRED_SIZE))
            .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
    );

    NV_DataPanel_3.setBackground(new java.awt.Color(153, 51, 255));
    NV_DataPanel_3.setBorder(javax.swing.BorderFactory.createEtchedBorder());

    NV_Medication_Label.setFont(new java.awt.Font("SansSerif", 1, 18)); // NOI18N
    NV_Medication_Label.setForeground(new java.awt.Color(255, 255, 255));
    NV_Medication_Label.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
    NV_Medication_Label.setText("Medication");

    NV_ChronicDesease_Label.setFont(new java.awt.Font("SansSerif", 1, 18)); // NOI18N
    NV_ChronicDesease_Label.setForeground(new java.awt.Color(255, 255, 255));
    NV_ChronicDesease_Label.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
    NV_ChronicDesease_Label.setText("Chronic Desease");

    NV_Medication_add_Bt.setFont(new java.awt.Font("SansSerif", 1, 16)); // NOI18N
    NV_Medication_add_Bt.setText("Add");
    NV_Medication_add_Bt.addActionListener(new java.awt.event.ActionListener() {
        public void actionPerformed(java.awt.event.ActionEvent evt) {
            NV_Medication_add_BtActionPerformed(evt);
        }
    });

    NV_MedicationTableModel = new javax.swing.table.DefaultTableModel(
        new Object [][]
        {},
        new String []
        {
            "Medication name"
        }

    )
    {public boolean isCellEditable(int row, int column){return true;}}
    ;
    NV_MedicationTable.setShowGrid(true);
    JTableHeader MedicationTable_header = NV_MedicationTable.getTableHeader();
    MedicationTable_header.setFont(new java.awt.Font("SansSerif", 1, 15));

    NV_MedicationTable.setFont(new java.awt.Font("SansSerif", 1, 15));
    NV_MedicationTable.setSelectionMode(0);
    NV_MedicationTable.setRowHeight(35);
    ListSelectionModel MedicationTable_cellSelectionModel = NV_MedicationTable.getSelectionModel();
    MedicationTable_cellSelectionModel.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);

    //QV_tableModel.setFont( "Serif", Font.BOLD, 15));
    NV_MedicationTable.setModel(NV_MedicationTableModel);
    NV_MedicationTable_ScrollPane.setViewportView(NV_MedicationTable);
    //MedicationTable.setAutoResizeMode(JTable.AUTO_RESIZE_OFF);

    NV_MedicationTable.setDefaultRenderer(Object.class, new WidthRenderer());
    //MedicationTable.setComponentOrientation(ComponentOrientation.RIGHT_TO_LEFT);

    NV_Medication_delete_Bt.setFont(new java.awt.Font("SansSerif", 1, 16)); // NOI18N
    NV_Medication_delete_Bt.setText("Delete");
    NV_Medication_delete_Bt.addActionListener(new java.awt.event.ActionListener() {
        public void actionPerformed(java.awt.event.ActionEvent evt) {
            NV_Medication_delete_BtActionPerformed(evt);
        }
    });

    NV_ChronicDesease_add_Bt.setFont(new java.awt.Font("SansSerif", 1, 16)); // NOI18N
    NV_ChronicDesease_add_Bt.setText("Add");
    NV_ChronicDesease_add_Bt.addActionListener(new java.awt.event.ActionListener() {
        public void actionPerformed(java.awt.event.ActionEvent evt) {
            NV_ChronicDesease_add_BtActionPerformed(evt);
        }
    });

    NV_ChronicDesease_delete_Bt.setFont(new java.awt.Font("SansSerif", 1, 16)); // NOI18N
    NV_ChronicDesease_delete_Bt.setText("Delete");
    NV_ChronicDesease_delete_Bt.addActionListener(new java.awt.event.ActionListener() {
        public void actionPerformed(java.awt.event.ActionEvent evt) {
            NV_ChronicDesease_delete_BtActionPerformed(evt);
        }
    });

    NV_ChronicDeseaseTableModel = new javax.swing.table.DefaultTableModel(
        new Object [][]
        {},
        new String []
        {
            "Chronic Desease name"
        }

    )
    {public boolean isCellEditable(int row, int column){return true;}}
    ;
    NV_ChronicDeseaseTable.setShowGrid(true);
    JTableHeader ChronicDeseaseTable_header = NV_ChronicDeseaseTable.getTableHeader();
    ChronicDeseaseTable_header.setFont(new java.awt.Font("SansSerif", 1, 15));

    NV_ChronicDeseaseTable.setFont(new java.awt.Font("SansSerif", 1, 15));
    NV_ChronicDeseaseTable.setSelectionMode(0);
    NV_ChronicDeseaseTable.setRowHeight(35);
    ListSelectionModel ChronicDeseaseTable_cellSelectionModel = NV_ChronicDeseaseTable.getSelectionModel();
    ChronicDeseaseTable_cellSelectionModel.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);

    //QV_tableModel.setFont( "Serif", Font.BOLD, 15));
    NV_ChronicDeseaseTable.setModel(NV_ChronicDeseaseTableModel);
    NV_ChronicDeseaseTable_ScrollPane.setViewportView(NV_ChronicDeseaseTable);
    //ChronicDeseaseTable.setAutoResizeMode(JTable.AUTO_RESIZE_OFF);

    NV_ChronicDeseaseTable.setDefaultRenderer(Object.class, new WidthRenderer());
    //MedicationTable.setComponentOrientation(ComponentOrientation.RIGHT_TO_LEFT);

    javax.swing.GroupLayout NV_DataPanel_3Layout = new javax.swing.GroupLayout(NV_DataPanel_3);
    NV_DataPanel_3.setLayout(NV_DataPanel_3Layout);
    NV_DataPanel_3Layout.setHorizontalGroup(
        NV_DataPanel_3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
        .addGroup(NV_DataPanel_3Layout.createSequentialGroup()
            .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
            .addGroup(NV_DataPanel_3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, NV_DataPanel_3Layout.createSequentialGroup()
                    .addComponent(NV_MedicationTable_ScrollPane, javax.swing.GroupLayout.PREFERRED_SIZE, 475, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addGap(123, 123, 123))
                .addGroup(NV_DataPanel_3Layout.createSequentialGroup()
                    .addComponent(NV_Medication_Label)
                    .addGap(40, 40, 40)
                    .addComponent(NV_Medication_add_Bt, javax.swing.GroupLayout.PREFERRED_SIZE, 93, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addGap(50, 50, 50)
                    .addComponent(NV_Medication_delete_Bt, javax.swing.GroupLayout.PREFERRED_SIZE, 93, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addGap(198, 198, 198)))
            .addGroup(NV_DataPanel_3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                .addGroup(NV_DataPanel_3Layout.createSequentialGroup()
                    .addComponent(NV_ChronicDesease_Label)
                    .addGap(39, 39, 39)
                    .addComponent(NV_ChronicDesease_add_Bt, javax.swing.GroupLayout.PREFERRED_SIZE, 93, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addGap(42, 42, 42)
                    .addComponent(NV_ChronicDesease_delete_Bt, javax.swing.GroupLayout.PREFERRED_SIZE, 93, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addComponent(NV_ChronicDeseaseTable_ScrollPane, javax.swing.GroupLayout.PREFERRED_SIZE, 475, javax.swing.GroupLayout.PREFERRED_SIZE))
            .addContainerGap(135, Short.MAX_VALUE))
    );
    NV_DataPanel_3Layout.setVerticalGroup(
        NV_DataPanel_3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
        .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, NV_DataPanel_3Layout.createSequentialGroup()
            .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
            .addGroup(NV_DataPanel_3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                .addComponent(NV_Medication_add_Bt, javax.swing.GroupLayout.PREFERRED_SIZE, 36, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addComponent(NV_Medication_delete_Bt, javax.swing.GroupLayout.PREFERRED_SIZE, 35, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addComponent(NV_Medication_Label, javax.swing.GroupLayout.PREFERRED_SIZE, 35, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addComponent(NV_ChronicDesease_Label, javax.swing.GroupLayout.PREFERRED_SIZE, 35, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addComponent(NV_ChronicDesease_add_Bt, javax.swing.GroupLayout.PREFERRED_SIZE, 36, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addComponent(NV_ChronicDesease_delete_Bt, javax.swing.GroupLayout.PREFERRED_SIZE, 35, javax.swing.GroupLayout.PREFERRED_SIZE))
            .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
            .addGroup(NV_DataPanel_3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                .addComponent(NV_ChronicDeseaseTable_ScrollPane, javax.swing.GroupLayout.DEFAULT_SIZE, 161, Short.MAX_VALUE)
                .addComponent(NV_MedicationTable_ScrollPane, javax.swing.GroupLayout.PREFERRED_SIZE, 0, Short.MAX_VALUE))
            .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
    );

    NV_DataPanel_4.setBackground(new java.awt.Color(255, 204, 204));
    NV_DataPanel_4.setBorder(javax.swing.BorderFactory.createEtchedBorder());

    NV_Comments_Label.setFont(new java.awt.Font("SansSerif", 1, 22)); // NOI18N
    NV_Comments_Label.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
    NV_Comments_Label.setText("Other Comments");

    NV_Comments_TextArea.setColumns(20);
    NV_Comments_TextArea.setFont(new java.awt.Font("SansSerif", 1, 14)); // NOI18N
    NV_Comments_TextArea.setLineWrap(true);
    NV_Comments_TextArea.setRows(5);
    NV_Comments_TextArea_ScrollPane.setViewportView(NV_Comments_TextArea);
    //Save_Opers_Notes_TextArea.setComponentOrientation(ComponentOrientation.RIGHT_TO_LEFT);

    javax.swing.GroupLayout NV_DataPanel_4Layout = new javax.swing.GroupLayout(NV_DataPanel_4);
    NV_DataPanel_4.setLayout(NV_DataPanel_4Layout);
    NV_DataPanel_4Layout.setHorizontalGroup(
        NV_DataPanel_4Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
        .addGroup(NV_DataPanel_4Layout.createSequentialGroup()
            .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
            .addComponent(NV_Comments_Label, javax.swing.GroupLayout.PREFERRED_SIZE, 223, javax.swing.GroupLayout.PREFERRED_SIZE)
            .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
            .addComponent(NV_Comments_TextArea_ScrollPane, javax.swing.GroupLayout.PREFERRED_SIZE, 899, javax.swing.GroupLayout.PREFERRED_SIZE)
            .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
    );
    NV_DataPanel_4Layout.setVerticalGroup(
        NV_DataPanel_4Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
        .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, NV_DataPanel_4Layout.createSequentialGroup()
            .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
            .addComponent(NV_Comments_TextArea_ScrollPane, javax.swing.GroupLayout.PREFERRED_SIZE, 80, javax.swing.GroupLayout.PREFERRED_SIZE)
            .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        .addGroup(NV_DataPanel_4Layout.createSequentialGroup()
            .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
            .addComponent(NV_Comments_Label)
            .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
    );

    javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
    getContentPane().setLayout(layout);
    layout.setHorizontalGroup(
        layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
        .addGroup(layout.createSequentialGroup()
            .addContainerGap()
            .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                .addComponent(NV_DataPanel_2, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addComponent(NV__DataPanel_1, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addComponent(NV_ToolBar, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addComponent(NV_DataPanel_3, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addComponent(NV_DataPanel_4, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
            .addContainerGap())
    );
    layout.setVerticalGroup(
        layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
        .addGroup(layout.createSequentialGroup()
            .addContainerGap()
            .addComponent(NV_ToolBar, javax.swing.GroupLayout.PREFERRED_SIZE, 63, javax.swing.GroupLayout.PREFERRED_SIZE)
            .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
            .addComponent(NV__DataPanel_1, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
            .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
            .addComponent(NV_DataPanel_2, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
            .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
            .addComponent(NV_DataPanel_3, javax.swing.GroupLayout.DEFAULT_SIZE, 234, Short.MAX_VALUE)
            .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
            .addComponent(NV_DataPanel_4, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
            .addContainerGap())
    );

    pack();
    }// </editor-fold>//GEN-END:initComponents
           
    private void NV_exitBtActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_NV_exitBtActionPerformed
        this.dispose();
    }//GEN-LAST:event_NV_exitBtActionPerformed

    private void NV_saveBtActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_NV_saveBtActionPerformed
        
        if((NV_PatientName_Field.getText().equals("")))
        {
            new Show_Message_Dialog(this ,"  ").setVisible(true);
        }
	else
        {
            NV_getEnteredData();
            if(NV_ChronicDeseaseTableModel.getRowCount()>0)
            {
                for(int  i=0; i < NV_ChronicDeseaseTable.getRowCount();i++)
                {
                    if(!NV_ChronicDeseaseTable.getValueAt(i,0).toString().equals(""))
                    {
                        NV_NewChronicDeseaseNames.add(NV_ChronicDeseaseTable.getValueAt(i,0).toString());
                    }
                }
            }
            
            try
            { 
                NV_VisitData_Conn = new DietDB_Connection().getConnection();
                
                NV_NewVisitNo = NV_LastVisitNo + 1;
               
                NV_SaveVisit_pstmt = NV_VisitData_Conn.prepareStatement("insert into Visits values(?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?)");
                
                int month = java.util.Calendar.getInstance().get(java.util.Calendar.MONTH)+1;
                int year = java.util.Calendar.getInstance().get(java.util.Calendar.YEAR);
                int day = java.util.Calendar.getInstance().get(java.util.Calendar.DAY_OF_MONTH);
                
                SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd");
                
                String visitDate = year+"-"+month+"-"+day;
                
                try 
                {
                    NV_newVisit_Date = sdf.parse(visitDate);
                } 
                catch (ParseException ex) 
                {
                    Logger.getLogger(NewVisit_Frame.class.getName()).log(Level.SEVERE, null, ex);
                }
                
                
                NV_SaveVisit_pstmt.setInt(1,NV_NewVisitNo);       
                NV_SaveVisit_pstmt.setInt(2,NV_Patient_ID);
                NV_SaveVisit_pstmt.setString(3,NV_PatentName);
                NV_SaveVisit_pstmt.setString(4,NV_Sex);
                NV_SaveVisit_pstmt.setInt(5,NV_Age);
                NV_SaveVisit_pstmt.setString(6,NV_Address);
                NV_SaveVisit_pstmt.setString(7,NV_mobil);
                NV_SaveVisit_pstmt.setString(8,NV_DietType);        
                NV_SaveVisit_pstmt.setFloat(9,NV_Wieght);
                NV_SaveVisit_pstmt.setFloat(10,NV_Height);
                NV_SaveVisit_pstmt.setFloat(11,NV_BMI);
                NV_SaveVisit_pstmt.setFloat(12,NV_WaistCercunference);
                NV_SaveVisit_pstmt.setFloat(13,NV_HipCircumference);
                NV_SaveVisit_pstmt.setFloat(14,NV_WaistHipRatio);
                NV_SaveVisit_pstmt.setFloat(15,NV_BreastCircumference);
                NV_SaveVisit_pstmt.setFloat(16,NV_SkinFold);
                NV_SaveVisit_pstmt.setObject(17,NV_newVisit_Date);
                NV_SaveVisit_pstmt.setString(18,NV_Comments);
                
                NV_SaveVisit_pstmt.executeUpdate();
                
                NV_NewChronicDeseaseNames.removeAll(NV_OldChronicDeseaseNames); 
                
                if(NV_NewChronicDeseaseNames.size()>0)
                {
                    for(String ChronicName : NV_NewChronicDeseaseNames)
                    {
                        NV_SaveVisit_pstm_Chronic = NV_VisitData_Conn.prepareStatement("insert into Patient_Chronic (PatientID,ChronicName) values(?,?)");
                                    
                        NV_SaveVisit_pstm_Chronic.setInt(1,NV_Patient_ID);
                        NV_SaveVisit_pstm_Chronic.setString(2,ChronicName);
                                    
                        NV_SaveVisit_pstm_Chronic.executeUpdate();
                        
                    }
                }       
                
                for(int  i=0  ; i < NV_MedicationTableModel.getRowCount();i++)
                {
                    if(!NV_MedicationTable.getValueAt(i,0).toString().equals(""))
                    {
                        NV_SaveVisit_pstm_Medication = NV_VisitData_Conn.prepareStatement("insert into Patient_Medication (PatientID,MedicationName,VisitID) "
                            + "values(?,?,?)");
                            
                        NV_SaveVisit_pstm_Medication.setInt(1,NV_Patient_ID);
                        NV_SaveVisit_pstm_Medication.setString(2,NV_MedicationTable.getValueAt(i,0).toString().trim());
                        NV_SaveVisit_pstm_Medication.setInt(3,NV_NewVisitNo);
                           
                        NV_SaveVisit_pstm_Medication.executeUpdate(); 
                    }
                }
                
                NV_VisitData_Conn.commit();
                new Show_Message_Dialog(this ,"The new visit has been saved").setVisible(true);
                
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
                    if (NV_VisitData_Conn != null) NV_VisitData_Conn.close();
                    if (NV_SaveVisit_pstmt != null) NV_SaveVisit_pstmt.close();
                    if (NV_SaveVisit_pstm_Medication != null) NV_SaveVisit_pstm_Medication.close();
                    if (NV_SaveVisit_pstm_Chronic != null) NV_SaveVisit_pstm_Chronic.close();
                }
                catch(SQLException se)
                {}
            }
        }
    }//GEN-LAST:event_NV_saveBtActionPerformed

    private void NV_Medication_add_BtActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_NV_Medication_add_BtActionPerformed
        String[]  newRow = new String[1] ;
        newRow[0] = "";
        NV_MedicationTableModel.addRow(newRow);
    }//GEN-LAST:event_NV_Medication_add_BtActionPerformed

    private void NV_Medication_delete_BtActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_NV_Medication_delete_BtActionPerformed
        if(!NV_MedicationTable.getSelectionModel().isSelectionEmpty())
        {
            NV_MedicationTableModel.removeRow(NV_MedicationTable.getSelectedRow());
        }
        else
        new Show_Message_Dialog(this ,"Please select the medication you need to delete").setVisible(true);
    }//GEN-LAST:event_NV_Medication_delete_BtActionPerformed

    private void NV_ChronicDesease_add_BtActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_NV_ChronicDesease_add_BtActionPerformed
        String[]  newRow = new String[1] ;
        newRow[0] = "";
        NV_ChronicDeseaseTableModel.addRow(newRow);
    }//GEN-LAST:event_NV_ChronicDesease_add_BtActionPerformed

    private void NV_ChronicDesease_delete_BtActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_NV_ChronicDesease_delete_BtActionPerformed
        if(!NV_ChronicDeseaseTable.getSelectionModel().isSelectionEmpty())
        {
           try
            {
                if(new Show_Confirm_Dialog (this,"Do you Really want to delete this Chronic Desease ","/Operations_Package/delete.png").getConfirmation())
                {
                    String DeletedDesease = NV_ChronicDeseaseTable.getValueAt( NV_ChronicDeseaseTable.getSelectedRow(),0).toString().trim();
                    NV_ChronicDesease_deleteConn = new DietDB_Connection().getConnection();
                    
                    String sql1 = "DELETE FROM Patient_Chronic WHERE PatientID = "+NV_Patient_ID +" and ChronicName = '"+DeletedDesease+"'";
                    NV_ChronicDesease_delete_stmt = NV_ChronicDesease_deleteConn.createStatement();
                    int delete1 = NV_ChronicDesease_delete_stmt.executeUpdate(sql1);
                    NV_ChronicDesease_deleteConn.commit();
                    if(delete1 == 1 )
                    {
                        new Show_Message_Dialog(this ," Chronic Desease has beeen deleted ").setVisible(true);
                        
                    }
                }
            }
            catch(SQLException | ClassNotFoundException sqe)
            {
                new SQL_ErrorMessag_Dialog(this ,"SQL Error : "+ sqe,"/Vacations_Package/delete.png").setVisible(true);
               
            }
            finally
            {
                try
                {
                    if (NV_ChronicDesease_deleteConn != null) NV_ChronicDesease_deleteConn.close();
                    if (NV_ChronicDesease_delete_stmt != null) NV_ChronicDesease_delete_stmt.close();
                }
                catch(SQLException se)
                {}
            }
            
            NV_ChronicDeseaseTableModel.removeRow(NV_ChronicDeseaseTable.getSelectedRow());
            
        }
        else
        new Show_Message_Dialog(this ,"Please select the chronic desease you need to delete").setVisible(true);
        
    }//GEN-LAST:event_NV_ChronicDesease_delete_BtActionPerformed

    private void NV_age_FieldKeyTyped(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_NV_age_FieldKeyTyped
        char ch = evt.getKeyChar();
        if(ch != '.')
        {
            if(ch < '0' || ch >'9' )
            evt.consume();
        }          
    }//GEN-LAST:event_NV_age_FieldKeyTyped

    private void NV_WaistCercunference_FieldKeyTyped(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_NV_WaistCercunference_FieldKeyTyped
        char ch = evt.getKeyChar();
        if(ch != '.')
        {
            if(ch < '0' || ch >'9' )
            evt.consume();
        }    
    }//GEN-LAST:event_NV_WaistCercunference_FieldKeyTyped

    private void NV_BreastCircumference_FieldKeyTyped(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_NV_BreastCircumference_FieldKeyTyped
        char ch = evt.getKeyChar();
        if(ch != '.')
        {
            if(ch < '0' || ch >'9' )
            evt.consume();
        }    
    }//GEN-LAST:event_NV_BreastCircumference_FieldKeyTyped

    private void NV_HipCircumference_FieldKeyTyped(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_NV_HipCircumference_FieldKeyTyped
        char ch = evt.getKeyChar();
        if(ch != '.')
        {
            if(ch < '0' || ch >'9' )
            evt.consume();
        }    
    }//GEN-LAST:event_NV_HipCircumference_FieldKeyTyped

    private void NV_SkinFold_FieldKeyTyped(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_NV_SkinFold_FieldKeyTyped
        char ch = evt.getKeyChar();
        if(ch != '.')
        {
            if(ch < '0' || ch >'9' )
            evt.consume();
        }    
    }//GEN-LAST:event_NV_SkinFold_FieldKeyTyped

    private void NV_Wieght_FieldKeyTyped(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_NV_Wieght_FieldKeyTyped
        char ch = evt.getKeyChar();
        if(ch != '.')
        {
            if(ch < '0' || ch >'9' )
            evt.consume();
        }    
    }//GEN-LAST:event_NV_Wieght_FieldKeyTyped

    private void NV_Height_FieldKeyTyped(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_NV_Height_FieldKeyTyped
        char ch = evt.getKeyChar();
        if(ch != '.')
        {
            if(ch < '0' || ch >'9' )
            evt.consume();
        }    
    }//GEN-LAST:event_NV_Height_FieldKeyTyped

    private void NV_BMI_BtActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_NV_BMI_BtActionPerformed
        if((NV_Height_Field.getText().equals("") || NV_Wieght_Field.getText().equals("") ))
        {
            new Show_Message_Dialog(this ," please inter the weight and height to calculate BMI ").setVisible(true);
        }
        else
        {
            double weight = Double.parseDouble(NV_Wieght_Field.getText());
            double height = Double.parseDouble(NV_Height_Field.getText())/100;
            
            double squarHeight = height*height;
            
            double bmi = weight / squarHeight;
            NV_BMI_Field.setText(String.format("%.2f", bmi));
        }
    }//GEN-LAST:event_NV_BMI_BtActionPerformed

    private void NV_WaistHipRatio_BtActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_NV_WaistHipRatio_BtActionPerformed
        if((NV_WaistCercunference_Field.getText().equals("") || NV_HipCircumference_Field.getText().equals("") ))
        {
            new Show_Message_Dialog(this ," please inter the Waist and hip circuferences to calculate their Ratio ").setVisible(true);
        }
        else
        {
            double waist = Double.parseDouble(NV_WaistCercunference_Field.getText());
            double hip = Double.parseDouble(NV_HipCircumference_Field.getText());
            double ratio = waist / hip;

            NV_WaistHipRatio_Field.setText(String.format("%.2f", ratio));
        }
    }//GEN-LAST:event_NV_WaistHipRatio_BtActionPerformed
    
    
     private void get_Patient_Data(int patient_id, int last_visit_no)
    {
        int FirstPatient_ID = patient_id;
        int LastVisitNo = last_visit_no;
        String queryOneTypeRS ;
        try
        {
                NV_getPatientData_Conn = new DietDB_Connection().getConnection();
                
                queryOneTypeRS 	= "SELECT PatientName,Sex,Age,Address,Mobile,DiteType from Visits where ID = ? and PatientID = ?";
		
		NV_getPatientData_Pstmt = NV_getPatientData_Conn.prepareStatement(queryOneTypeRS,ResultSet.TYPE_SCROLL_INSENSITIVE, ResultSet.CONCUR_READ_ONLY);
		
                NV_getPatientData_Pstmt.setInt(1,LastVisitNo);
		NV_getPatientData_Pstmt.setInt(2,FirstPatient_ID);
					
		NV_getPatientData_Rs = NV_getPatientData_Pstmt.executeQuery();
                
		while(NV_getPatientData_Rs.next())
		{
                    String NV_PName = NV_getPatientData_Rs.getString(1);
                if(NV_PName.equals("NA"))
                    NV_PName = "";
                NV_PatientName_Field.setText(NV_PName);
                
                String NV_PSex = NV_getPatientData_Rs.getString(2);
                if(NV_PSex.equals("NA"))
                    NV_Sex_Box.setSelectedIndex(0);
                else
                    NV_Sex_Box.setSelectedItem(NV_PSex);
                
                int NV_PAge = NV_getPatientData_Rs.getInt(3);
                if(NV_PAge == 0)
                    NV_age_Field.setText("");
                else 
                    NV_age_Field.setText(NV_PAge+"");
                
                String NV_PAddress = NV_getPatientData_Rs.getString(4);
                if(NV_PAddress.equals("NA"))
                    NV_PAddress = "";
                NV_Address_Field.setText(NV_PAddress);
                
                String NV_PMobile = NV_getPatientData_Rs.getString(5);
                if(NV_PMobile.equals("NA"))
                    NV_PMobile = "";
                NV_mobile_Field.setText(NV_PMobile);
                
                String NV_PDiet = NV_getPatientData_Rs.getString(6);
                if(NV_PDiet.equals("NA"))
                    NV_PDiet = "";
                NV_diteType_Field.setText(NV_PDiet);
                
                }
                
                queryOneTypeRS 	= "SELECT MedicationName from Patient_Medication where PatientID = ? and VisitID = ?";
		
		NV_getPatientData_Pstmt_Medication = NV_getPatientData_Conn.prepareStatement(queryOneTypeRS,ResultSet.TYPE_SCROLL_INSENSITIVE, ResultSet.CONCUR_READ_ONLY);
		
                NV_getPatientData_Pstmt_Medication.setInt(1,FirstPatient_ID);
                NV_getPatientData_Pstmt_Medication.setInt(2,LastVisitNo);
					
		NV_getPatientData_Rs_Medication = NV_getPatientData_Pstmt_Medication.executeQuery();
                NV_LastMedicationCount = 0;
                NV_MedicationTableModel.setRowCount(0);
                String [] Medications = new String[1];
		while(NV_getPatientData_Rs_Medication.next())
		{
                    Medications[0] = NV_getPatientData_Rs_Medication.getString(1);
                    NV_MedicationTableModel.addRow(Medications);
                    NV_LastMedicationCount = NV_LastMedicationCount+1;
		}
                String queryOneTypeRS_3 = ("select ChronicName from Patient_Chronic where PatientID = ?");
            
                NV_getPatientData_Pstmt_Chronic = NV_getPatientData_Conn.prepareStatement(queryOneTypeRS_3,ResultSet.TYPE_SCROLL_INSENSITIVE, ResultSet.CONCUR_READ_ONLY);
                                
                NV_getPatientData_Pstmt_Chronic.setInt(1,FirstPatient_ID);
                                
                NV_getPatientData_Rs_Chronic = NV_getPatientData_Pstmt_Chronic.executeQuery();
            
            
                NV_ChronicDeseaseTableModel.setRowCount(0);
                String [] chronicName = new String[1];
                while(NV_getPatientData_Rs_Chronic.next())
                {
                
                    chronicName[0] = NV_getPatientData_Rs_Chronic.getString(1);
                    NV_ChronicDeseaseTableModel.addRow(chronicName);
                    NV_OldChronicDeseaseNames.add(chronicName[0]);
                }
                
            }
            catch(SQLException e)
            {
		System.out.println("Error "+e);
            }
            catch(ClassNotFoundException cnf)
            {
		System.out.println("Class not found error"+cnf);
            }
            finally
            {
		try
		{
                    if (NV_getPatientData_Conn != null) NV_getPatientData_Conn.close();
                    if (NV_getPatientData_Rs != null) NV_getPatientData_Rs.close();
                    if (NV_getPatientData_Pstmt != null) NV_getPatientData_Pstmt.close(); 
                    if (NV_getPatientData_Pstmt_Chronic != null) NV_getPatientData_Pstmt_Chronic.close();
                    if (NV_getPatientData_Rs_Chronic != null) NV_getPatientData_Rs_Chronic.close();
                    if (NV_getPatientData_Pstmt_Medication != null) NV_getPatientData_Pstmt_Medication.close(); 
                    if (NV_getPatientData_Rs_Medication != null) NV_getPatientData_Rs_Medication.close();
                }
		catch(SQLException se)
		{}
            }
    }
    
    private void NV_getEnteredData()
    {
        if(NV_PatientName_Field.getText().equals(""))
            NV_PatentName = "NA";
        else
            NV_PatentName = NV_PatientName_Field.getText();
        
        if(NV_Sex_Box.getSelectedIndex() == 0)
            NV_Sex = "NA";
        else
            NV_Sex = NV_Sex_Box.getSelectedItem().toString();
        
        if(NV_Address_Field.getText().equals(""))
            NV_Address = "NA";
        else
            NV_Address = NV_Address_Field.getText();
        
        if(NV_mobile_Field.getText().equals(""))
            NV_mobil = "NA";
        else
            NV_mobil = NV_mobile_Field.getText();
        
        if(NV_diteType_Field.getText().equals(""))
            NV_DietType = "NA";
        else
            NV_DietType = NV_diteType_Field.getText();
        
        if(NV_age_Field.getText().equals(""))
            NV_Age = 0;
        else
            NV_Age = Integer.parseInt(NV_age_Field.getText());
        
        if(NV_WaistCercunference_Field.getText().equals(""))
            NV_WaistCercunference = 0;
        else
        {
            NV_WaistCercunference = Float.parseFloat(NV_WaistCercunference_Field.getText());
            NV_WaistCercunference = Float.valueOf(NV_decimalFormat.format(NV_WaistCercunference));
        }
        
        if(NV_BreastCircumference_Field.getText().equals(""))
            NV_BreastCircumference = 0;
        else
        {
            NV_BreastCircumference = Float.parseFloat(NV_BreastCircumference_Field.getText());
            String NV_Breast = String.format("%.2f", NV_BreastCircumference);
            NV_BreastCircumference = Float.parseFloat(NV_Breast);
            
        }
        if(NV_HipCircumference_Field.getText().equals(""))
            NV_HipCircumference = 0;
        else
        {
            NV_HipCircumference = Float.parseFloat(NV_HipCircumference_Field.getText());
            String NV_Hip = String.format("%.2f", NV_HipCircumference);
            NV_HipCircumference = Float.parseFloat(NV_Hip);
        }
        
        if(NV_SkinFold_Field.getText().equals(""))
            NV_SkinFold = 0;
        
        else
        {
            NV_SkinFold = Float.parseFloat(NV_SkinFold_Field.getText());
            String NV_Fold = String.format("%.2f", NV_SkinFold);
            NV_SkinFold = Float.parseFloat(NV_Fold);
        }
        if(NV_Height_Field.getText().equals(""))
            NV_Height = 0;
        else
        {
            NV_Height = Float.parseFloat(NV_Height_Field.getText());
            String NV_Fold = String.format("%.2f", NV_Height);
            NV_Height = Float.parseFloat(NV_Fold);
        }
        
        if(NV_Wieght_Field.getText().equals(""))
            NV_Wieght = 0;
        else
        {
            NV_Wieght = Float.parseFloat(NV_Wieght_Field.getText());
            String NV_Fold = String.format("%.2f", NV_Wieght);
            NV_Wieght = Float.parseFloat(NV_Fold);
        }
        
        if(NV_BMI_Field.getText().equals(""))
            NV_BMI = 0;
        else
        {
            NV_BMI = Float.parseFloat(NV_BMI_Field.getText());
            String NV_Fold = String.format("%.2f", NV_BMI);
            NV_BMI = Float.parseFloat(NV_Fold);
        }
        if(NV_WaistHipRatio_Field.getText().equals(""))
            NV_WaistHipRatio = 0;
        else
        {
            NV_WaistHipRatio = Float.parseFloat(NV_WaistHipRatio_Field.getText());
            String NV_Fold = String.format("%.2f", NV_WaistHipRatio);
            NV_WaistHipRatio = Float.parseFloat(NV_Fold);
        }
        
        if(NV_Comments_TextArea.getText().equals(""))
            NV_Comments = " No Notes ";
        else 
            NV_Comments = NV_Comments_TextArea.getText();
        
    } 
     
    private void ClearAllFields()
    {
        NV_PatientName_Field.setText("");
        NV_Address_Field.setText("");
        NV_mobile_Field.setText("");
        NV_age_Field.setText("");
        NV_diteType_Field.setText("");
        NV_Sex_Box.setSelectedIndex(0);
        
        NV_WaistCercunference_Field.setText("");
        NV_BreastCircumference_Field.setText("");
        NV_SkinFold_Field.setText("");
        NV_HipCircumference_Field.setText("");
        NV_Height_Field.setText("");
        NV_Wieght_Field.setText("");
        
        NV_Comments_TextArea.setText("");
        
        if(NV_MedicationTable != null)
        {
           NV_MedicationTableModel.setRowCount(0);
        }
        
        if(NV_ChronicDeseaseTable != null)
        {
            NV_ChronicDeseaseTableModel.setRowCount(0);
        }  
    }
    private DefaultTableModel NV_ChronicDeseaseTableModel,NV_MedicationTableModel;
    private int NV_LastMedicationCount,NV_Patient_ID,NV_LastVisitNo,NV_NewVisitNo; 
    private Connection NV_VisitData_Conn,NV_ChronicDesease_deleteConn,NV_getPatientData_Conn;             
    private PreparedStatement NV_SaveVisit_pstm_Medication,NV_SaveVisit_pstmt,NV_SaveVisit_pstm_Chronic,NV_getPatientData_Pstmt,
            NV_getPatientData_Pstmt_Chronic,NV_getPatientData_Pstmt_Medication;
    private Statement NV_getLastVisitNo_stmt,NV_ChronicDesease_delete_stmt;
    
    private Date NV_newVisit_Date;
    
    private ResultSet NV_getLastVisitNo_Rs,NV_getPatientData_Rs,NV_getPatientData_Rs_Chronic,NV_getPatientData_Rs_Medication ;
    private List<String> NV_OldChronicDeseaseNames,NV_NewChronicDeseaseNames;
    
    private String NV_PatentName,NV_Sex,NV_mobil,NV_DietType,NV_Address,NV_Comments;
    private int NV_Age;
    private float NV_BMI,NV_WaistHipRatio,NV_WaistCercunference,NV_BreastCircumference,NV_SkinFold,NV_HipCircumference,NV_Height,NV_Wieght ;
    private DecimalFormat NV_decimalFormat;
    
    
    
    
    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JTextField NV_Address_Field;
    private javax.swing.JLabel NV_Address_Label;
    private javax.swing.JLabel NV_Age_Label;
    private javax.swing.JButton NV_BMI_Bt;
    private javax.swing.JTextField NV_BMI_Field;
    private javax.swing.JLabel NV_BMI_Label;
    private javax.swing.JLabel NV_BMI_LabelUnit;
    private javax.swing.JLabel NV_BreastCircumferenceCM_Lbl;
    private javax.swing.JTextField NV_BreastCircumference_Field;
    private javax.swing.JLabel NV_BreastCircumference_Label;
    private javax.swing.JTable NV_ChronicDeseaseTable;
    private javax.swing.JScrollPane NV_ChronicDeseaseTable_ScrollPane;
    private javax.swing.JLabel NV_ChronicDesease_Label;
    private javax.swing.JButton NV_ChronicDesease_add_Bt;
    private javax.swing.JButton NV_ChronicDesease_delete_Bt;
    private javax.swing.JLabel NV_Comments_Label;
    private javax.swing.JTextArea NV_Comments_TextArea;
    private javax.swing.JScrollPane NV_Comments_TextArea_ScrollPane;
    private javax.swing.JPanel NV_DataPanel_2;
    private javax.swing.JPanel NV_DataPanel_3;
    private javax.swing.JPanel NV_DataPanel_4;
    private javax.swing.JLabel NV_HeightCM_Lbl;
    private javax.swing.JTextField NV_Height_Field;
    private javax.swing.JLabel NV_Height_Label;
    private javax.swing.JLabel NV_HipCircumferenceCM_Lbl;
    private javax.swing.JTextField NV_HipCircumference_Field;
    private javax.swing.JLabel NV_HipCircumference_Label;
    private javax.swing.JTable NV_MedicationTable;
    private javax.swing.JScrollPane NV_MedicationTable_ScrollPane;
    private javax.swing.JLabel NV_Medication_Label;
    private javax.swing.JButton NV_Medication_add_Bt;
    private javax.swing.JButton NV_Medication_delete_Bt;
    private javax.swing.JTextField NV_PatientName_Field;
    private javax.swing.JLabel NV_PatientName_Label;
    private javax.swing.JComboBox NV_Sex_Box;
    private javax.swing.JLabel NV_Sex_Lbl;
    private javax.swing.JLabel NV_SkinFoldCM_Lbl;
    private javax.swing.JTextField NV_SkinFold_Field;
    private javax.swing.JLabel NV_SkinFold_Label;
    private javax.swing.JToolBar NV_ToolBar;
    private javax.swing.JTextField NV_WaistCercunference_Field;
    private javax.swing.JLabel NV_WaistCircumferenceCM_Lbl;
    private javax.swing.JLabel NV_WaistCircumference_Label;
    private javax.swing.JButton NV_WaistHipRatio_Bt;
    private javax.swing.JTextField NV_WaistHipRatio_Field;
    private javax.swing.JLabel NV_WaistHipRatio_Label;
    private javax.swing.JLabel NV_WieghtKg_Lbl;
    private javax.swing.JTextField NV_Wieght_Field;
    private javax.swing.JLabel NV_Wieght_Label;
    private javax.swing.JPanel NV__DataPanel_1;
    private javax.swing.JTextField NV_age_Field;
    private javax.swing.JTextField NV_diteType_Field;
    private javax.swing.JLabel NV_diteType_Label;
    private javax.swing.JButton NV_exitBt;
    private javax.swing.JTextField NV_mobile_Field;
    private javax.swing.JLabel NV_mobile_Label;
    private javax.swing.JButton NV_saveBt;
    private javax.swing.JLabel NV_year_Label;
    // End of variables declaration//GEN-END:variables
}
