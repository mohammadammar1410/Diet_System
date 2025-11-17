

package Diet_System_Package;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.text.DecimalFormat;
import javax.swing.ListSelectionModel;
import javax.swing.table.DefaultTableModel;
import javax.swing.table.JTableHeader;

public class EditVisit_Frame extends javax.swing.JFrame {

    /**
     * Creates new form QEmpD_InternalFrame
     * @param patient_id
     * @param visit_id
     */
    public EditVisit_Frame(int patient_id,int visit_id){
        initComponents();
        EV_decimalFormat = new DecimalFormat("#.##");
        EV_Patient_ID = patient_id;
        Visit_ID = visit_id;
        
        EV_get_Visit_Data(EV_Patient_ID,Visit_ID);
        
    }

    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        EV_ToolBar = new javax.swing.JToolBar();
        EV_saveBt = new javax.swing.JButton();
        EV_exitBt = new javax.swing.JButton();
        EV_PatientDataPanel = new javax.swing.JPanel();
        EV_Sex_Lbl = new javax.swing.JLabel();
        EV_Age_Label = new javax.swing.JLabel();
        EV_age_Field = new javax.swing.JTextField();
        EV_PatientName_Label = new javax.swing.JLabel();
        EV_PatientName_Field = new javax.swing.JTextField();
        EV_year_Label = new javax.swing.JLabel();
        EV_Address_Label = new javax.swing.JLabel();
        EV_Address_Field = new javax.swing.JTextField();
        EV_mobile_Label = new javax.swing.JLabel();
        EV_mobile_Field = new javax.swing.JTextField();
        EV_diteType_Label = new javax.swing.JLabel();
        EV_diteType_Field = new javax.swing.JTextField();
        EV_Sex_Box = new javax.swing.JComboBox();
        EV_VisitDataPanel = new javax.swing.JPanel();
        EV_WaistCircumferenceCM_Lbl = new javax.swing.JLabel();
        EV_WaistCircumference_Label = new javax.swing.JLabel();
        EV_WaistCercunference_Field = new javax.swing.JTextField();
        EV_Wieght_Label = new javax.swing.JLabel();
        EV_Wieght_Field = new javax.swing.JTextField();
        EV_Height_Label = new javax.swing.JLabel();
        EV_Height_Field = new javax.swing.JTextField();
        EV_HipCircumference_Label = new javax.swing.JLabel();
        EV_HipCircumference_Field = new javax.swing.JTextField();
        EV_HipCircumferenceCM_Lbl = new javax.swing.JLabel();
        EV_WieghtKg_Lbl = new javax.swing.JLabel();
        EV_HeightCM_Lbl = new javax.swing.JLabel();
        EV_BreastCircumference_Label = new javax.swing.JLabel();
        EV_BreastCircumference_Field = new javax.swing.JTextField();
        EV_BreastCircumferenceCM_Lbl = new javax.swing.JLabel();
        EV_SkinFold_Label = new javax.swing.JLabel();
        EV_SkinFold_Field = new javax.swing.JTextField();
        EV_SkinFoldCM_Lbl = new javax.swing.JLabel();
        EV_BMI_Label = new javax.swing.JLabel();
        EV_BMI_Field = new javax.swing.JTextField();
        EV_BMI_LabelUnit = new javax.swing.JLabel();
        EV_BMI_Bt = new javax.swing.JButton();
        EV_WaistHipRatio_Label = new javax.swing.JLabel();
        EV_WaistHipRatio_Field = new javax.swing.JTextField();
        EV_WaistHipRatio_Bt = new javax.swing.JButton();
        EV_MedicationDataPanel = new javax.swing.JPanel();
        EV_Medication_Label = new javax.swing.JLabel();
        EV_ChronicDesease_Label = new javax.swing.JLabel();
        EV_Medication_add_Bt = new javax.swing.JButton();
        EV_MedicationTable_ScrollPane = new javax.swing.JScrollPane();
        EV_MedicationTable = new javax.swing.JTable();
        EV_Medication_delete_Bt = new javax.swing.JButton();
        EV_ChronicDesease_add_Bt = new javax.swing.JButton();
        EV_ChronicDesease_delete_Bt = new javax.swing.JButton();
        EV_ChronicDeseaseTable_ScrollPane = new javax.swing.JScrollPane();
        EV_ChronicDeseaseTable = new javax.swing.JTable();
        Save_Opers_DataPanel3 = new javax.swing.JPanel();
        EV_Comments_Label = new javax.swing.JLabel();
        EV_Comments_TextArea_ScrollPane = new javax.swing.JScrollPane();
        EV_Comments_TextArea = new javax.swing.JTextArea();

        setDefaultCloseOperation(javax.swing.WindowConstants.DISPOSE_ON_CLOSE);
        setTitle("Edit Visit");
        setBackground(new java.awt.Color(204, 255, 255));

        EV_ToolBar.setBorder(javax.swing.BorderFactory.createEtchedBorder());
        EV_ToolBar.setRollover(true);
        //Save_Opers_ToolBar.setComponentOrientation(ComponentOrientation.RIGHT_TO_LEFT);

        EV_saveBt.setIcon(new javax.swing.ImageIcon(getClass().getResource("/Diet_System_Package/save.png"))); // NOI18N
        EV_saveBt.setText("Save");
        EV_saveBt.setToolTipText("Save Patient Data");
        EV_saveBt.setBorder(javax.swing.BorderFactory.createBevelBorder(javax.swing.border.BevelBorder.RAISED));
        EV_saveBt.setFocusable(false);
        EV_saveBt.setHorizontalTextPosition(javax.swing.SwingConstants.CENTER);
        EV_saveBt.setMaximumSize(new java.awt.Dimension(80, 50));
        EV_saveBt.setPreferredSize(new java.awt.Dimension(70, 50));
        EV_saveBt.setVerticalTextPosition(javax.swing.SwingConstants.BOTTOM);
        EV_saveBt.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                EV_saveBtActionPerformed(evt);
            }
        });
        EV_ToolBar.add(EV_saveBt);

        EV_exitBt.setIcon(new javax.swing.ImageIcon(getClass().getResource("/Diet_System_Package/exit.png"))); // NOI18N
        EV_exitBt.setText("  Exit  ");
        EV_exitBt.setToolTipText("Exit");
        EV_exitBt.setBorder(javax.swing.BorderFactory.createBevelBorder(javax.swing.border.BevelBorder.RAISED));
        EV_exitBt.setFocusable(false);
        EV_exitBt.setHorizontalTextPosition(javax.swing.SwingConstants.CENTER);
        EV_exitBt.setMaximumSize(new java.awt.Dimension(80, 50));
        EV_exitBt.setPreferredSize(new java.awt.Dimension(70, 50));
        EV_exitBt.setVerticalTextPosition(javax.swing.SwingConstants.BOTTOM);
        EV_exitBt.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                EV_exitBtActionPerformed(evt);
            }
        });
        EV_ToolBar.add(EV_exitBt);

        EV_PatientDataPanel.setBackground(new java.awt.Color(153, 0, 153));
        EV_PatientDataPanel.setBorder(javax.swing.BorderFactory.createEtchedBorder());

        EV_Sex_Lbl.setFont(new java.awt.Font("SansSerif", 1, 18)); // NOI18N
        EV_Sex_Lbl.setForeground(new java.awt.Color(255, 255, 255));
        EV_Sex_Lbl.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        EV_Sex_Lbl.setText("Sex");

        EV_Age_Label.setFont(new java.awt.Font("SansSerif", 1, 18)); // NOI18N
        EV_Age_Label.setForeground(new java.awt.Color(255, 255, 255));
        EV_Age_Label.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        EV_Age_Label.setText("Age");

        EV_age_Field.setBackground(new java.awt.Color(204, 204, 204));
        EV_age_Field.setFont(new java.awt.Font("SansSerif", 1, 14)); // NOI18N
        EV_age_Field.setHorizontalAlignment(javax.swing.JTextField.CENTER);
        EV_age_Field.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyTyped(java.awt.event.KeyEvent evt) {
                EV_age_FieldKeyTyped(evt);
            }
        });

        EV_PatientName_Label.setFont(new java.awt.Font("SansSerif", 1, 18)); // NOI18N
        EV_PatientName_Label.setForeground(new java.awt.Color(255, 255, 255));
        EV_PatientName_Label.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        EV_PatientName_Label.setText("Patient Name");

        EV_PatientName_Field.setEditable(false);
        EV_PatientName_Field.setBackground(new java.awt.Color(204, 204, 204));
        EV_PatientName_Field.setFont(new java.awt.Font("SansSerif", 1, 14)); // NOI18N
        EV_PatientName_Field.setHorizontalAlignment(javax.swing.JTextField.CENTER);

        EV_year_Label.setFont(new java.awt.Font("SansSerif", 1, 18)); // NOI18N
        EV_year_Label.setForeground(new java.awt.Color(255, 255, 255));
        EV_year_Label.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        EV_year_Label.setText("Years");

        EV_Address_Label.setFont(new java.awt.Font("SansSerif", 1, 18)); // NOI18N
        EV_Address_Label.setForeground(new java.awt.Color(255, 255, 255));
        EV_Address_Label.setHorizontalAlignment(javax.swing.SwingConstants.RIGHT);
        EV_Address_Label.setText("Address");

        EV_Address_Field.setBackground(new java.awt.Color(204, 204, 204));
        EV_Address_Field.setFont(new java.awt.Font("SansSerif", 1, 14)); // NOI18N
        EV_Address_Field.setHorizontalAlignment(javax.swing.JTextField.CENTER);

        EV_mobile_Label.setFont(new java.awt.Font("SansSerif", 1, 18)); // NOI18N
        EV_mobile_Label.setForeground(new java.awt.Color(255, 255, 255));
        EV_mobile_Label.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        EV_mobile_Label.setText("Mobile");

        EV_mobile_Field.setBackground(new java.awt.Color(204, 204, 204));
        EV_mobile_Field.setFont(new java.awt.Font("SansSerif", 1, 14)); // NOI18N
        EV_mobile_Field.setHorizontalAlignment(javax.swing.JTextField.CENTER);

        EV_diteType_Label.setFont(new java.awt.Font("SansSerif", 1, 18)); // NOI18N
        EV_diteType_Label.setForeground(new java.awt.Color(255, 255, 255));
        EV_diteType_Label.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        EV_diteType_Label.setText("Diet Type");

        EV_diteType_Field.setBackground(new java.awt.Color(204, 204, 204));
        EV_diteType_Field.setFont(new java.awt.Font("SansSerif", 1, 14)); // NOI18N
        EV_diteType_Field.setHorizontalAlignment(javax.swing.JTextField.CENTER);

        EV_Sex_Box.setBackground(new java.awt.Color(204, 204, 204));
        EV_Sex_Box.setFont(new java.awt.Font("SansSerif", 1, 14)); // NOI18N
        EV_Sex_Box.setPreferredSize(new java.awt.Dimension(40, 40));
        EV_Sex_Box.setModel(new javax.swing.DefaultComboBoxModel(new String[]
            { " ","Female","Male" }));
    //Save_Opers_Type_Box.setComponentOrientation(ComponentOrientation.RIGHT_TO_LEFT);

    javax.swing.GroupLayout EV_PatientDataPanelLayout = new javax.swing.GroupLayout(EV_PatientDataPanel);
    EV_PatientDataPanel.setLayout(EV_PatientDataPanelLayout);
    EV_PatientDataPanelLayout.setHorizontalGroup(
        EV_PatientDataPanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
        .addGroup(EV_PatientDataPanelLayout.createSequentialGroup()
            .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
            .addGroup(EV_PatientDataPanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, EV_PatientDataPanelLayout.createSequentialGroup()
                    .addComponent(EV_Address_Label, javax.swing.GroupLayout.PREFERRED_SIZE, 114, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addGap(18, 18, 18)
                    .addComponent(EV_Address_Field))
                .addGroup(EV_PatientDataPanelLayout.createSequentialGroup()
                    .addComponent(EV_PatientName_Label)
                    .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                    .addComponent(EV_PatientName_Field, javax.swing.GroupLayout.PREFERRED_SIZE, 300, javax.swing.GroupLayout.PREFERRED_SIZE)))
            .addGap(83, 83, 83)
            .addGroup(EV_PatientDataPanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                .addGroup(EV_PatientDataPanelLayout.createSequentialGroup()
                    .addComponent(EV_Sex_Lbl, javax.swing.GroupLayout.PREFERRED_SIZE, 79, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                    .addComponent(EV_Sex_Box, javax.swing.GroupLayout.PREFERRED_SIZE, 132, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addComponent(EV_Age_Label, javax.swing.GroupLayout.PREFERRED_SIZE, 45, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGroup(EV_PatientDataPanelLayout.createSequentialGroup()
                    .addComponent(EV_mobile_Label, javax.swing.GroupLayout.PREFERRED_SIZE, 79, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                    .addComponent(EV_mobile_Field, javax.swing.GroupLayout.PREFERRED_SIZE, 250, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addGap(84, 84, 84)
                    .addComponent(EV_diteType_Label)))
            .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
            .addGroup(EV_PatientDataPanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                .addGroup(EV_PatientDataPanelLayout.createSequentialGroup()
                    .addComponent(EV_age_Field, javax.swing.GroupLayout.PREFERRED_SIZE, 88, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                    .addComponent(EV_year_Label))
                .addComponent(EV_diteType_Field, javax.swing.GroupLayout.PREFERRED_SIZE, 250, javax.swing.GroupLayout.PREFERRED_SIZE))
            .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
    );
    EV_PatientDataPanelLayout.setVerticalGroup(
        EV_PatientDataPanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
        .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, EV_PatientDataPanelLayout.createSequentialGroup()
            .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
            .addGroup(EV_PatientDataPanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                .addComponent(EV_PatientName_Field, javax.swing.GroupLayout.Alignment.TRAILING, javax.swing.GroupLayout.PREFERRED_SIZE, 30, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, EV_PatientDataPanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(EV_age_Field, javax.swing.GroupLayout.PREFERRED_SIZE, 30, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(EV_Age_Label, javax.swing.GroupLayout.PREFERRED_SIZE, 35, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(EV_year_Label, javax.swing.GroupLayout.PREFERRED_SIZE, 35, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(EV_Sex_Box, javax.swing.GroupLayout.PREFERRED_SIZE, 30, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addComponent(EV_Sex_Lbl, javax.swing.GroupLayout.Alignment.TRAILING, javax.swing.GroupLayout.PREFERRED_SIZE, 36, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addComponent(EV_PatientName_Label, javax.swing.GroupLayout.PREFERRED_SIZE, 35, javax.swing.GroupLayout.PREFERRED_SIZE))
            .addGap(10, 10, 10)
            .addGroup(EV_PatientDataPanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                .addComponent(EV_Address_Field, javax.swing.GroupLayout.Alignment.TRAILING, javax.swing.GroupLayout.PREFERRED_SIZE, 30, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGroup(EV_PatientDataPanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(EV_Address_Label, javax.swing.GroupLayout.PREFERRED_SIZE, 35, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(EV_mobile_Label, javax.swing.GroupLayout.PREFERRED_SIZE, 35, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(EV_mobile_Field, javax.swing.GroupLayout.PREFERRED_SIZE, 30, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(EV_diteType_Label, javax.swing.GroupLayout.PREFERRED_SIZE, 35, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(EV_diteType_Field, javax.swing.GroupLayout.PREFERRED_SIZE, 30, javax.swing.GroupLayout.PREFERRED_SIZE)))
            .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
    );

    EV_VisitDataPanel.setBackground(new java.awt.Color(0, 153, 153));
    EV_VisitDataPanel.setBorder(javax.swing.BorderFactory.createEtchedBorder());

    EV_WaistCircumferenceCM_Lbl.setFont(new java.awt.Font("SansSerif", 1, 16)); // NOI18N
    EV_WaistCircumferenceCM_Lbl.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
    EV_WaistCircumferenceCM_Lbl.setText("Cm");

    EV_WaistCircumference_Label.setBackground(new java.awt.Color(255, 255, 255));
    EV_WaistCircumference_Label.setFont(new java.awt.Font("SansSerif", 1, 18)); // NOI18N
    EV_WaistCircumference_Label.setHorizontalAlignment(javax.swing.SwingConstants.RIGHT);
    EV_WaistCircumference_Label.setText("Waist Circumference");

    EV_WaistCercunference_Field.setFont(new java.awt.Font("SansSerif", 1, 14)); // NOI18N
    EV_WaistCercunference_Field.setHorizontalAlignment(javax.swing.JTextField.CENTER);
    EV_WaistCercunference_Field.addKeyListener(new java.awt.event.KeyAdapter() {
        public void keyTyped(java.awt.event.KeyEvent evt) {
            EV_WaistCercunference_FieldKeyTyped(evt);
        }
    });

    EV_Wieght_Label.setFont(new java.awt.Font("SansSerif", 1, 18)); // NOI18N
    EV_Wieght_Label.setHorizontalAlignment(javax.swing.SwingConstants.RIGHT);
    EV_Wieght_Label.setText("Wieght");

    EV_Wieght_Field.setFont(new java.awt.Font("SansSerif", 1, 14)); // NOI18N
    EV_Wieght_Field.setHorizontalAlignment(javax.swing.JTextField.CENTER);
    EV_Wieght_Field.addKeyListener(new java.awt.event.KeyAdapter() {
        public void keyTyped(java.awt.event.KeyEvent evt) {
            EV_Wieght_FieldKeyTyped(evt);
        }
    });

    EV_Height_Label.setFont(new java.awt.Font("SansSerif", 1, 18)); // NOI18N
    EV_Height_Label.setHorizontalAlignment(javax.swing.SwingConstants.RIGHT);
    EV_Height_Label.setText("Height");

    EV_Height_Field.setFont(new java.awt.Font("SansSerif", 1, 14)); // NOI18N
    EV_Height_Field.setHorizontalAlignment(javax.swing.JTextField.CENTER);
    EV_Height_Field.addKeyListener(new java.awt.event.KeyAdapter() {
        public void keyTyped(java.awt.event.KeyEvent evt) {
            EV_Height_FieldKeyTyped(evt);
        }
    });

    EV_HipCircumference_Label.setFont(new java.awt.Font("SansSerif", 1, 18)); // NOI18N
    EV_HipCircumference_Label.setHorizontalAlignment(javax.swing.SwingConstants.RIGHT);
    EV_HipCircumference_Label.setText("Hip Circumference");

    EV_HipCircumference_Field.setFont(new java.awt.Font("SansSerif", 1, 14)); // NOI18N
    EV_HipCircumference_Field.setHorizontalAlignment(javax.swing.JTextField.CENTER);
    EV_HipCircumference_Field.addKeyListener(new java.awt.event.KeyAdapter() {
        public void keyTyped(java.awt.event.KeyEvent evt) {
            EV_HipCircumference_FieldKeyTyped(evt);
        }
    });

    EV_HipCircumferenceCM_Lbl.setFont(new java.awt.Font("SansSerif", 1, 16)); // NOI18N
    EV_HipCircumferenceCM_Lbl.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
    EV_HipCircumferenceCM_Lbl.setText("Cm");

    EV_WieghtKg_Lbl.setFont(new java.awt.Font("SansSerif", 1, 16)); // NOI18N
    EV_WieghtKg_Lbl.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
    EV_WieghtKg_Lbl.setText("Kg");

    EV_HeightCM_Lbl.setFont(new java.awt.Font("SansSerif", 1, 16)); // NOI18N
    EV_HeightCM_Lbl.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
    EV_HeightCM_Lbl.setText("Cm");

    EV_BreastCircumference_Label.setFont(new java.awt.Font("SansSerif", 1, 18)); // NOI18N
    EV_BreastCircumference_Label.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
    EV_BreastCircumference_Label.setText("Breast Circumference");

    EV_BreastCircumference_Field.setFont(new java.awt.Font("SansSerif", 1, 14)); // NOI18N
    EV_BreastCircumference_Field.setHorizontalAlignment(javax.swing.JTextField.CENTER);
    EV_BreastCircumference_Field.addKeyListener(new java.awt.event.KeyAdapter() {
        public void keyTyped(java.awt.event.KeyEvent evt) {
            EV_BreastCircumference_FieldKeyTyped(evt);
        }
    });

    EV_BreastCircumferenceCM_Lbl.setFont(new java.awt.Font("SansSerif", 1, 16)); // NOI18N
    EV_BreastCircumferenceCM_Lbl.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
    EV_BreastCircumferenceCM_Lbl.setText("Cm");

    EV_SkinFold_Label.setFont(new java.awt.Font("SansSerif", 1, 18)); // NOI18N
    EV_SkinFold_Label.setHorizontalAlignment(javax.swing.SwingConstants.RIGHT);
    EV_SkinFold_Label.setText("Skin Fold");

    EV_SkinFold_Field.setFont(new java.awt.Font("SansSerif", 1, 14)); // NOI18N
    EV_SkinFold_Field.setHorizontalAlignment(javax.swing.JTextField.CENTER);
    EV_SkinFold_Field.addKeyListener(new java.awt.event.KeyAdapter() {
        public void keyTyped(java.awt.event.KeyEvent evt) {
            EV_SkinFold_FieldKeyTyped(evt);
        }
    });

    EV_SkinFoldCM_Lbl.setFont(new java.awt.Font("SansSerif", 1, 16)); // NOI18N
    EV_SkinFoldCM_Lbl.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
    EV_SkinFoldCM_Lbl.setText("Cm");

    EV_BMI_Label.setFont(new java.awt.Font("SansSerif", 1, 18)); // NOI18N
    EV_BMI_Label.setHorizontalAlignment(javax.swing.SwingConstants.RIGHT);
    EV_BMI_Label.setText("BMI");

    EV_BMI_Field.setEditable(false);
    EV_BMI_Field.setFont(new java.awt.Font("SansSerif", 1, 14)); // NOI18N
    EV_BMI_Field.setHorizontalAlignment(javax.swing.JTextField.CENTER);

    EV_BMI_LabelUnit.setFont(new java.awt.Font("SansSerif", 1, 16)); // NOI18N
    EV_BMI_LabelUnit.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
    EV_BMI_LabelUnit.setText("<html>Kg / m<sup>2</sup></html>");

    EV_BMI_Bt.setFont(new java.awt.Font("SansSerif", 1, 16)); // NOI18N
    EV_BMI_Bt.setText("Calculate");
    EV_BMI_Bt.addActionListener(new java.awt.event.ActionListener() {
        public void actionPerformed(java.awt.event.ActionEvent evt) {
            EV_BMI_BtActionPerformed(evt);
        }
    });

    EV_WaistHipRatio_Label.setFont(new java.awt.Font("SansSerif", 1, 18)); // NOI18N
    EV_WaistHipRatio_Label.setHorizontalAlignment(javax.swing.SwingConstants.RIGHT);
    EV_WaistHipRatio_Label.setText("Waist / Hip Ratio");

    EV_WaistHipRatio_Field.setEditable(false);
    EV_WaistHipRatio_Field.setFont(new java.awt.Font("SansSerif", 1, 14)); // NOI18N
    EV_WaistHipRatio_Field.setHorizontalAlignment(javax.swing.JTextField.CENTER);

    EV_WaistHipRatio_Bt.setFont(new java.awt.Font("SansSerif", 1, 16)); // NOI18N
    EV_WaistHipRatio_Bt.setText("Calculate");
    EV_WaistHipRatio_Bt.addActionListener(new java.awt.event.ActionListener() {
        public void actionPerformed(java.awt.event.ActionEvent evt) {
            EV_WaistHipRatio_BtActionPerformed(evt);
        }
    });

    javax.swing.GroupLayout EV_VisitDataPanelLayout = new javax.swing.GroupLayout(EV_VisitDataPanel);
    EV_VisitDataPanel.setLayout(EV_VisitDataPanelLayout);
    EV_VisitDataPanelLayout.setHorizontalGroup(
        EV_VisitDataPanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
        .addGroup(EV_VisitDataPanelLayout.createSequentialGroup()
            .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
            .addGroup(EV_VisitDataPanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING, false)
                .addGroup(EV_VisitDataPanelLayout.createSequentialGroup()
                    .addComponent(EV_BMI_Bt)
                    .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                    .addComponent(EV_BMI_Label, javax.swing.GroupLayout.PREFERRED_SIZE, 58, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addComponent(EV_Wieght_Label, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addComponent(EV_Height_Label, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
            .addGap(15, 15, 15)
            .addGroup(EV_VisitDataPanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                .addGroup(EV_VisitDataPanelLayout.createSequentialGroup()
                    .addComponent(EV_Wieght_Field, javax.swing.GroupLayout.PREFERRED_SIZE, 119, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                    .addComponent(EV_WieghtKg_Lbl, javax.swing.GroupLayout.PREFERRED_SIZE, 47, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGroup(EV_VisitDataPanelLayout.createSequentialGroup()
                    .addComponent(EV_Height_Field, javax.swing.GroupLayout.PREFERRED_SIZE, 119, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                    .addComponent(EV_HeightCM_Lbl, javax.swing.GroupLayout.PREFERRED_SIZE, 47, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGroup(EV_VisitDataPanelLayout.createSequentialGroup()
                    .addComponent(EV_BMI_Field, javax.swing.GroupLayout.PREFERRED_SIZE, 119, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                    .addComponent(EV_BMI_LabelUnit, javax.swing.GroupLayout.PREFERRED_SIZE, 75, javax.swing.GroupLayout.PREFERRED_SIZE)))
            .addGap(30, 30, 30)
            .addGroup(EV_VisitDataPanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                .addGroup(EV_VisitDataPanelLayout.createSequentialGroup()
                    .addComponent(EV_WaistHipRatio_Bt)
                    .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                    .addComponent(EV_WaistHipRatio_Label, javax.swing.GroupLayout.PREFERRED_SIZE, 154, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addComponent(EV_HipCircumference_Label, javax.swing.GroupLayout.Alignment.TRAILING, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addComponent(EV_WaistCircumference_Label, javax.swing.GroupLayout.Alignment.TRAILING, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
            .addGap(15, 15, 15)
            .addGroup(EV_VisitDataPanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                .addComponent(EV_WaistCercunference_Field)
                .addComponent(EV_HipCircumference_Field)
                .addComponent(EV_WaistHipRatio_Field))
            .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
            .addGroup(EV_VisitDataPanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                .addComponent(EV_WaistCircumferenceCM_Lbl, javax.swing.GroupLayout.PREFERRED_SIZE, 47, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addComponent(EV_HipCircumferenceCM_Lbl, javax.swing.GroupLayout.PREFERRED_SIZE, 47, javax.swing.GroupLayout.PREFERRED_SIZE))
            .addGap(30, 30, 30)
            .addGroup(EV_VisitDataPanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                .addComponent(EV_BreastCircumference_Label, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addComponent(EV_SkinFold_Label, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
            .addGap(15, 15, 15)
            .addGroup(EV_VisitDataPanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                .addComponent(EV_SkinFold_Field, javax.swing.GroupLayout.PREFERRED_SIZE, 105, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addComponent(EV_BreastCircumference_Field))
            .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
            .addGroup(EV_VisitDataPanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                .addComponent(EV_BreastCircumferenceCM_Lbl, javax.swing.GroupLayout.DEFAULT_SIZE, 38, Short.MAX_VALUE)
                .addComponent(EV_SkinFoldCM_Lbl, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
            .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
    );
    EV_VisitDataPanelLayout.setVerticalGroup(
        EV_VisitDataPanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
        .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, EV_VisitDataPanelLayout.createSequentialGroup()
            .addContainerGap(19, Short.MAX_VALUE)
            .addGroup(EV_VisitDataPanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                .addComponent(EV_WaistCircumference_Label, javax.swing.GroupLayout.PREFERRED_SIZE, 35, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addComponent(EV_WaistCercunference_Field, javax.swing.GroupLayout.PREFERRED_SIZE, 30, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addComponent(EV_WaistCircumferenceCM_Lbl, javax.swing.GroupLayout.PREFERRED_SIZE, 36, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addComponent(EV_BreastCircumference_Label, javax.swing.GroupLayout.PREFERRED_SIZE, 35, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addComponent(EV_BreastCircumference_Field, javax.swing.GroupLayout.PREFERRED_SIZE, 30, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addComponent(EV_BreastCircumferenceCM_Lbl, javax.swing.GroupLayout.PREFERRED_SIZE, 36, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addComponent(EV_WieghtKg_Lbl, javax.swing.GroupLayout.PREFERRED_SIZE, 36, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addComponent(EV_Wieght_Field, javax.swing.GroupLayout.PREFERRED_SIZE, 30, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addComponent(EV_Wieght_Label, javax.swing.GroupLayout.PREFERRED_SIZE, 35, javax.swing.GroupLayout.PREFERRED_SIZE))
            .addGap(15, 15, 15)
            .addGroup(EV_VisitDataPanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                .addComponent(EV_HipCircumference_Label, javax.swing.GroupLayout.PREFERRED_SIZE, 35, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addComponent(EV_HipCircumference_Field, javax.swing.GroupLayout.PREFERRED_SIZE, 30, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addComponent(EV_HipCircumferenceCM_Lbl, javax.swing.GroupLayout.PREFERRED_SIZE, 36, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addComponent(EV_SkinFold_Field, javax.swing.GroupLayout.PREFERRED_SIZE, 30, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addComponent(EV_SkinFoldCM_Lbl, javax.swing.GroupLayout.PREFERRED_SIZE, 36, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addComponent(EV_SkinFold_Label, javax.swing.GroupLayout.PREFERRED_SIZE, 35, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addComponent(EV_HeightCM_Lbl, javax.swing.GroupLayout.PREFERRED_SIZE, 36, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addComponent(EV_Height_Field, javax.swing.GroupLayout.PREFERRED_SIZE, 30, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addComponent(EV_Height_Label, javax.swing.GroupLayout.PREFERRED_SIZE, 35, javax.swing.GroupLayout.PREFERRED_SIZE))
            .addGap(15, 15, 15)
            .addGroup(EV_VisitDataPanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                .addComponent(EV_WaistHipRatio_Field, javax.swing.GroupLayout.Alignment.TRAILING, javax.swing.GroupLayout.PREFERRED_SIZE, 30, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addComponent(EV_WaistHipRatio_Label, javax.swing.GroupLayout.Alignment.TRAILING, javax.swing.GroupLayout.PREFERRED_SIZE, 36, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGroup(EV_VisitDataPanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(EV_BMI_Label, javax.swing.GroupLayout.PREFERRED_SIZE, 35, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(EV_BMI_Field, javax.swing.GroupLayout.PREFERRED_SIZE, 30, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(EV_BMI_Bt, javax.swing.GroupLayout.PREFERRED_SIZE, 30, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(EV_WaistHipRatio_Bt, javax.swing.GroupLayout.PREFERRED_SIZE, 30, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(EV_BMI_LabelUnit, javax.swing.GroupLayout.PREFERRED_SIZE, 35, javax.swing.GroupLayout.PREFERRED_SIZE)))
            .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
    );

    EV_MedicationDataPanel.setBackground(new java.awt.Color(153, 51, 255));
    EV_MedicationDataPanel.setBorder(javax.swing.BorderFactory.createEtchedBorder());

    EV_Medication_Label.setFont(new java.awt.Font("SansSerif", 1, 18)); // NOI18N
    EV_Medication_Label.setForeground(new java.awt.Color(255, 255, 255));
    EV_Medication_Label.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
    EV_Medication_Label.setText("Medication");

    EV_ChronicDesease_Label.setFont(new java.awt.Font("SansSerif", 1, 18)); // NOI18N
    EV_ChronicDesease_Label.setForeground(new java.awt.Color(255, 255, 255));
    EV_ChronicDesease_Label.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
    EV_ChronicDesease_Label.setText("Chronic Desease");

    EV_Medication_add_Bt.setFont(new java.awt.Font("SansSerif", 1, 16)); // NOI18N
    EV_Medication_add_Bt.setText("Add");
    EV_Medication_add_Bt.addActionListener(new java.awt.event.ActionListener() {
        public void actionPerformed(java.awt.event.ActionEvent evt) {
            EV_Medication_add_BtActionPerformed(evt);
        }
    });

    MedicationTableModel = new javax.swing.table.DefaultTableModel(
        new Object [][]
        {},
        new String []
        {
            "Medication name"
        }

    )
    {public boolean isCellEditable(int row, int column){return true;}}
    ;
    EV_MedicationTable.setShowGrid(true);
    JTableHeader MedicationTable_header = EV_MedicationTable.getTableHeader();
    MedicationTable_header.setFont(new java.awt.Font("SansSerif", 1, 15));

    EV_MedicationTable.setFont(new java.awt.Font("SansSerif", 1, 15));
    EV_MedicationTable.setSelectionMode(0);
    EV_MedicationTable.setRowHeight(35);
    ListSelectionModel MedicationTable_cellSelectionModel = EV_MedicationTable.getSelectionModel();
    MedicationTable_cellSelectionModel.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);

    //QV_tableModel.setFont( "Serif", Font.BOLD, 15));
    EV_MedicationTable.setModel(MedicationTableModel);
    EV_MedicationTable_ScrollPane.setViewportView(EV_MedicationTable);
    //MedicationTable.setAutoResizeMode(JTable.AUTO_RESIZE_OFF);

    EV_MedicationTable.setDefaultRenderer(Object.class, new WidthRenderer());
    //MedicationTable.setComponentOrientation(ComponentOrientation.RIGHT_TO_LEFT);

    EV_Medication_delete_Bt.setFont(new java.awt.Font("SansSerif", 1, 16)); // NOI18N
    EV_Medication_delete_Bt.setText("Delete");
    EV_Medication_delete_Bt.addActionListener(new java.awt.event.ActionListener() {
        public void actionPerformed(java.awt.event.ActionEvent evt) {
            EV_Medication_delete_BtActionPerformed(evt);
        }
    });

    EV_ChronicDesease_add_Bt.setFont(new java.awt.Font("SansSerif", 1, 16)); // NOI18N
    EV_ChronicDesease_add_Bt.setText("Add");
    EV_ChronicDesease_add_Bt.addActionListener(new java.awt.event.ActionListener() {
        public void actionPerformed(java.awt.event.ActionEvent evt) {
            EV_ChronicDesease_add_BtActionPerformed(evt);
        }
    });

    EV_ChronicDesease_delete_Bt.setFont(new java.awt.Font("SansSerif", 1, 16)); // NOI18N
    EV_ChronicDesease_delete_Bt.setText("Delete");
    EV_ChronicDesease_delete_Bt.addActionListener(new java.awt.event.ActionListener() {
        public void actionPerformed(java.awt.event.ActionEvent evt) {
            EV_ChronicDesease_delete_BtActionPerformed(evt);
        }
    });

    ChronicDeseaseTableModel = new javax.swing.table.DefaultTableModel(
        new Object [][]
        {},
        new String []
        {
            "Chronic Desease name"
        }

    )
    {public boolean isCellEditable(int row, int column){return true;}}
    ;
    EV_ChronicDeseaseTable.setShowGrid(true);
    JTableHeader ChronicDeseaseTable_header = EV_ChronicDeseaseTable.getTableHeader();
    ChronicDeseaseTable_header.setFont(new java.awt.Font("SansSerif", 1, 15));

    EV_ChronicDeseaseTable.setFont(new java.awt.Font("SansSerif", 1, 15));
    EV_ChronicDeseaseTable.setSelectionMode(0);
    EV_ChronicDeseaseTable.setRowHeight(35);
    ListSelectionModel ChronicDeseaseTable_cellSelectionModel = EV_ChronicDeseaseTable.getSelectionModel();
    ChronicDeseaseTable_cellSelectionModel.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);

    //QV_tableModel.setFont( "Serif", Font.BOLD, 15));
    EV_ChronicDeseaseTable.setModel(ChronicDeseaseTableModel);
    EV_ChronicDeseaseTable_ScrollPane.setViewportView(EV_ChronicDeseaseTable);
    //ChronicDeseaseTable.setAutoResizeMode(JTable.AUTO_RESIZE_OFF);

    EV_ChronicDeseaseTable.setDefaultRenderer(Object.class, new WidthRenderer());
    //MedicationTable.setComponentOrientation(ComponentOrientation.RIGHT_TO_LEFT);

    javax.swing.GroupLayout EV_MedicationDataPanelLayout = new javax.swing.GroupLayout(EV_MedicationDataPanel);
    EV_MedicationDataPanel.setLayout(EV_MedicationDataPanelLayout);
    EV_MedicationDataPanelLayout.setHorizontalGroup(
        EV_MedicationDataPanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
        .addGroup(EV_MedicationDataPanelLayout.createSequentialGroup()
            .addGroup(EV_MedicationDataPanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                .addGroup(EV_MedicationDataPanelLayout.createSequentialGroup()
                    .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addComponent(EV_Medication_Label)
                    .addGap(42, 42, 42)
                    .addComponent(EV_Medication_add_Bt, javax.swing.GroupLayout.PREFERRED_SIZE, 93, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addGap(66, 66, 66)
                    .addComponent(EV_Medication_delete_Bt, javax.swing.GroupLayout.PREFERRED_SIZE, 93, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addGap(264, 264, 264)
                    .addComponent(EV_ChronicDesease_Label)
                    .addGap(49, 49, 49)
                    .addComponent(EV_ChronicDesease_add_Bt, javax.swing.GroupLayout.PREFERRED_SIZE, 93, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addGap(43, 43, 43)
                    .addComponent(EV_ChronicDesease_delete_Bt, javax.swing.GroupLayout.PREFERRED_SIZE, 93, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGroup(EV_MedicationDataPanelLayout.createSequentialGroup()
                    .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addComponent(EV_MedicationTable_ScrollPane, javax.swing.GroupLayout.PREFERRED_SIZE, 528, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addGap(134, 134, 134)
                    .addComponent(EV_ChronicDeseaseTable_ScrollPane, javax.swing.GroupLayout.PREFERRED_SIZE, 528, javax.swing.GroupLayout.PREFERRED_SIZE)))
            .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
    );
    EV_MedicationDataPanelLayout.setVerticalGroup(
        EV_MedicationDataPanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
        .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, EV_MedicationDataPanelLayout.createSequentialGroup()
            .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
            .addGroup(EV_MedicationDataPanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                .addComponent(EV_Medication_add_Bt, javax.swing.GroupLayout.PREFERRED_SIZE, 36, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addComponent(EV_Medication_delete_Bt, javax.swing.GroupLayout.PREFERRED_SIZE, 35, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addComponent(EV_Medication_Label, javax.swing.GroupLayout.PREFERRED_SIZE, 35, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addComponent(EV_ChronicDesease_Label, javax.swing.GroupLayout.PREFERRED_SIZE, 35, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addComponent(EV_ChronicDesease_add_Bt, javax.swing.GroupLayout.PREFERRED_SIZE, 36, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addComponent(EV_ChronicDesease_delete_Bt, javax.swing.GroupLayout.PREFERRED_SIZE, 35, javax.swing.GroupLayout.PREFERRED_SIZE))
            .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
            .addGroup(EV_MedicationDataPanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                .addComponent(EV_ChronicDeseaseTable_ScrollPane, javax.swing.GroupLayout.DEFAULT_SIZE, 161, Short.MAX_VALUE)
                .addComponent(EV_MedicationTable_ScrollPane, javax.swing.GroupLayout.PREFERRED_SIZE, 0, Short.MAX_VALUE))
            .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
    );

    Save_Opers_DataPanel3.setBackground(new java.awt.Color(255, 204, 204));
    Save_Opers_DataPanel3.setBorder(javax.swing.BorderFactory.createEtchedBorder());

    EV_Comments_Label.setFont(new java.awt.Font("SansSerif", 1, 22)); // NOI18N
    EV_Comments_Label.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
    EV_Comments_Label.setText("Other Comments");

    EV_Comments_TextArea.setColumns(20);
    EV_Comments_TextArea.setFont(new java.awt.Font("SansSerif", 1, 14)); // NOI18N
    EV_Comments_TextArea.setLineWrap(true);
    EV_Comments_TextArea.setRows(5);
    EV_Comments_TextArea_ScrollPane.setViewportView(EV_Comments_TextArea);
    //Save_Opers_Notes_TextArea.setComponentOrientation(ComponentOrientation.RIGHT_TO_LEFT);

    javax.swing.GroupLayout Save_Opers_DataPanel3Layout = new javax.swing.GroupLayout(Save_Opers_DataPanel3);
    Save_Opers_DataPanel3.setLayout(Save_Opers_DataPanel3Layout);
    Save_Opers_DataPanel3Layout.setHorizontalGroup(
        Save_Opers_DataPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
        .addGroup(Save_Opers_DataPanel3Layout.createSequentialGroup()
            .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
            .addComponent(EV_Comments_Label, javax.swing.GroupLayout.PREFERRED_SIZE, 223, javax.swing.GroupLayout.PREFERRED_SIZE)
            .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
            .addComponent(EV_Comments_TextArea_ScrollPane, javax.swing.GroupLayout.PREFERRED_SIZE, 1007, javax.swing.GroupLayout.PREFERRED_SIZE)
            .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
    );
    Save_Opers_DataPanel3Layout.setVerticalGroup(
        Save_Opers_DataPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
        .addGroup(Save_Opers_DataPanel3Layout.createSequentialGroup()
            .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
            .addGroup(Save_Opers_DataPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                .addComponent(EV_Comments_TextArea_ScrollPane, javax.swing.GroupLayout.DEFAULT_SIZE, 64, Short.MAX_VALUE)
                .addGroup(Save_Opers_DataPanel3Layout.createSequentialGroup()
                    .addGap(0, 0, Short.MAX_VALUE)
                    .addComponent(EV_Comments_Label)
                    .addGap(0, 0, Short.MAX_VALUE)))
            .addContainerGap())
    );

    javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
    getContentPane().setLayout(layout);
    layout.setHorizontalGroup(
        layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
        .addGroup(layout.createSequentialGroup()
            .addContainerGap()
            .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                .addComponent(EV_MedicationDataPanel, javax.swing.GroupLayout.Alignment.LEADING, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addComponent(Save_Opers_DataPanel3, javax.swing.GroupLayout.Alignment.LEADING, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addComponent(EV_ToolBar, javax.swing.GroupLayout.Alignment.LEADING, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addComponent(EV_VisitDataPanel, javax.swing.GroupLayout.Alignment.LEADING, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addComponent(EV_PatientDataPanel, javax.swing.GroupLayout.Alignment.LEADING, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
            .addContainerGap())
    );
    layout.setVerticalGroup(
        layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
        .addGroup(layout.createSequentialGroup()
            .addContainerGap()
            .addComponent(EV_ToolBar, javax.swing.GroupLayout.PREFERRED_SIZE, 63, javax.swing.GroupLayout.PREFERRED_SIZE)
            .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
            .addComponent(EV_PatientDataPanel, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
            .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
            .addComponent(EV_VisitDataPanel, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
            .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
            .addComponent(EV_MedicationDataPanel, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
            .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
            .addComponent(Save_Opers_DataPanel3, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
            .addContainerGap())
    );

    pack();
    }// </editor-fold>//GEN-END:initComponents
           
    private void EV_exitBtActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_EV_exitBtActionPerformed
        this.dispose();
    }//GEN-LAST:event_EV_exitBtActionPerformed

    private void EV_saveBtActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_EV_saveBtActionPerformed
        /*if((EV_PatientName_Field.getText().equals("")||  EV_Sex_Box.getSelectedItem().equals("") ||
                EV_age_Field.getText().equals("") || EV_Address_Field.getText().equals("") ||
                EV_mobile_Field.getText().equals("") || EV_diteType_Field.getText().equals("") ||
                EV_WaistCercunference_Field.getText().equals("") || EV_BreastCircumference_Field.getText().equals("") ||
                EV_SkinFold_Field.getText().equals("") || EV_HipCircumference_Field.getText().equals("") ||
                EV_Height_Field.getText().equals("") || EV_Wieght_Field.getText().equals("") ||
                EV_WaistHipRatio_Field.getText().equals("") || EV_BMI_Field.getText().equals("")))
        {
            new Show_Message_Dialog(this ," Please complete the data ").setVisible(true);
        }
	else
        {
            String Other_Notes;
            if(EV_Comments_TextArea.getText().equals(""))
                Other_Notes = " No Notes ";
            else Other_Notes = EV_Comments_TextArea.getText();*/
        EV_getEnteredData();
        System.out.println ("EV_WaistHipRatio = "+EV_WaistHipRatio);
        try
            { 
                EV_save_Conn = new DietDB_Connection().getConnection();
                
                EV_save_Opstm1 = EV_save_Conn.prepareStatement("update Visits set PatientName=?,Sex =?,Age=?,Address=?,"+
                        "Mobile=?,DiteType=?,Wieght=?,Height=?,BMI=?,WaistCircumference=?,HipCircumference=?,WaistHipRatio=?,"+
                        "BreastCircumference=?,SkinFold=?,OtherComments=? where ID = ? and PatientID = ?");
            
            
                EV_save_Opstm1.setString(1,EV_PatentName);
                EV_save_Opstm1.setString(2,EV_Sex);
                EV_save_Opstm1.setInt(3,EV_Age);
                EV_save_Opstm1.setString(4,EV_Address);
                EV_save_Opstm1.setString(5,EV_mobil);
                EV_save_Opstm1.setString(6,EV_DietType);        
                EV_save_Opstm1.setFloat(7,EV_Wieght);
                EV_save_Opstm1.setFloat(8,EV_Height);
                EV_save_Opstm1.setFloat(9,EV_BMI);
                EV_save_Opstm1.setFloat(10,EV_WaistCercunference);
                EV_save_Opstm1.setFloat(11,EV_HipCircumference);
                EV_save_Opstm1.setFloat(12,EV_WaistHipRatio);
                EV_save_Opstm1.setFloat(13,EV_BreastCircumference);
                EV_save_Opstm1.setFloat(14,EV_SkinFold);
                EV_save_Opstm1.setString(15,EV_Comments);  
                EV_save_Opstm1.setInt(16,Visit_ID);       
                EV_save_Opstm1.setInt(17,EV_Patient_ID);
            /*
                EV_save_Opstm1.setString(1,EV_PatientName_Field.getText());
                EV_save_Opstm1.setString(2,EV_Sex_Box.getSelectedItem().toString());
                EV_save_Opstm1.setInt(3,Integer.parseInt(EV_age_Field.getText()));
                EV_save_Opstm1.setString(4,EV_Address_Field.getText());
                EV_save_Opstm1.setString(5,EV_mobile_Field.getText());
                EV_save_Opstm1.setString(6,EV_diteType_Field.getText());
                EV_save_Opstm1.setInt(7,Integer.parseInt(EV_Wieght_Field.getText()));
                EV_save_Opstm1.setInt(8,Integer.parseInt(EV_Height_Field.getText()));
                EV_save_Opstm1.setDouble(9,Double.parseDouble(EV_BMI_Field.getText()));
                EV_save_Opstm1.setInt(10,Integer.parseInt(EV_WaistCercunference_Field.getText()));
                EV_save_Opstm1.setInt(11,Integer.parseInt(EV_HipCircumference_Field.getText()));
                EV_save_Opstm1.setDouble(12,Double.parseDouble(EV_WaistHipRatio_Field.getText()));
                EV_save_Opstm1.setInt(13,Integer.parseInt(EV_BreastCircumference_Field.getText()));
                EV_save_Opstm1.setInt(14,Integer.parseInt(EV_SkinFold_Field.getText()));
                EV_save_Opstm1.setString(15,Other_Notes);
                EV_save_Opstm1.setInt(16,Visit_ID);
                EV_save_Opstm1.setInt(17,EV_Patient_ID);
                */
                EV_save_Opstm1.executeUpdate();
                
                
                String sql1 = "DELETE FROM Patient_Medication WHERE PatientID = "+EV_Patient_ID +" and VisitID = "+Visit_ID;
                EV_Medication_stmt1 = EV_save_Conn.createStatement();
                int delete1 = EV_Medication_stmt1.executeUpdate(sql1);
                EV_save_Conn.commit();
                
                if(delete1 >0)
                {
                    for(int  i=0  ; i < MedicationTableModel.getRowCount();i++)
                    {
                        if(EV_MedicationTable.getValueAt(i,0).toString() != null)
                        {
                            EV_Medication_stmt2 = EV_save_Conn.prepareStatement("insert into Patient_Medication (PatientID,MedicationName,VisitID) "
                                    + "values(?,?,?)");
                                
                            EV_Medication_stmt2.setInt(1,EV_Patient_ID);
                            EV_Medication_stmt2.setString(2,EV_MedicationTable.getValueAt(i,0).toString().trim());
                            EV_Medication_stmt2.setInt(3,Visit_ID);
                                
                            EV_Medication_stmt2.executeUpdate(); 
                        }
                    }
                    
                    
                    
                }
                EV_save_Conn.commit();
                new Show_Message_Dialog(this ,"Changes have been Saved").setVisible(true);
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
                    if (EV_save_Conn != null) EV_save_Conn.close();
                    if (EV_Medication_stmt1 != null) EV_Medication_stmt1.close();
                    if (EV_Medication_stmt2 != null) EV_Medication_stmt2.close();
                }
                catch(SQLException se)
                {}
            //}
        }
    }//GEN-LAST:event_EV_saveBtActionPerformed

    private void EV_Medication_add_BtActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_EV_Medication_add_BtActionPerformed
        String[]  newRow = new String[1] ;
        newRow[0] = "";
        MedicationTableModel.addRow(newRow);
    }//GEN-LAST:event_EV_Medication_add_BtActionPerformed

    private void EV_Medication_delete_BtActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_EV_Medication_delete_BtActionPerformed
        if(!EV_MedicationTable.getSelectionModel().isSelectionEmpty())
        {
            MedicationTableModel.removeRow(EV_MedicationTable.getSelectedRow());
        }
        else
        new Show_Message_Dialog(this ,"Please select the medication you need to delete").setVisible(true);
    }//GEN-LAST:event_EV_Medication_delete_BtActionPerformed

    private void EV_ChronicDesease_add_BtActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_EV_ChronicDesease_add_BtActionPerformed
        String[]  newRow = new String[1] ;
        newRow[0] = "";
        ChronicDeseaseTableModel.addRow(newRow);
    }//GEN-LAST:event_EV_ChronicDesease_add_BtActionPerformed

    private void EV_ChronicDesease_delete_BtActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_EV_ChronicDesease_delete_BtActionPerformed
        
        if(!EV_ChronicDeseaseTable.getSelectionModel().isSelectionEmpty())
        {
            try
            {
                if(new Show_Confirm_Dialog (this,"Do you Really want to delete this Chronic Desease ","/Operations_Package/delete.png").getConfirmation())
                {
                    String DeletedDesease = EV_ChronicDeseaseTable.getValueAt( EV_ChronicDeseaseTable.getSelectedRow(),0).toString().trim();
                    ChronicDesease_deleteConn = new DietDB_Connection().getConnection();
                    
                    String sql1 = "DELETE FROM Patient_Chronic WHERE PatientID = "+EV_Patient_ID +" and ChronicName = '"+DeletedDesease+"'";
                    ChronicDesease_delete_stmt1 = ChronicDesease_deleteConn.createStatement();
                    int delete1 = ChronicDesease_delete_stmt1.executeUpdate(sql1);
                    ChronicDesease_deleteConn.commit();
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
                    if (ChronicDesease_deleteConn != null) ChronicDesease_deleteConn.close();
                    if (ChronicDesease_delete_stmt1 != null) ChronicDesease_delete_stmt1.close();
                }
                catch(SQLException se)
                {}
            }
            ChronicDeseaseTableModel.removeRow(EV_ChronicDeseaseTable.getSelectedRow());
         }
        else
        new Show_Message_Dialog(this ,"Please select the chronic desease you need to delete").setVisible(true);
        
    }//GEN-LAST:event_EV_ChronicDesease_delete_BtActionPerformed

    private void EV_age_FieldKeyTyped(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_EV_age_FieldKeyTyped
        char ch = evt.getKeyChar();
        if(ch != '.')
        {
            if(ch < '0' || ch >'9' )
            evt.consume();
        }     
    }//GEN-LAST:event_EV_age_FieldKeyTyped

    private void EV_WaistCercunference_FieldKeyTyped(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_EV_WaistCercunference_FieldKeyTyped
        char ch = evt.getKeyChar();
        if(ch != '.')
        {
            if(ch < '0' || ch >'9' )
            evt.consume();
        }
    }//GEN-LAST:event_EV_WaistCercunference_FieldKeyTyped

    private void EV_BreastCircumference_FieldKeyTyped(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_EV_BreastCircumference_FieldKeyTyped
        char ch = evt.getKeyChar();
        if(ch != '.')
        {
            if(ch < '0' || ch >'9' )
            evt.consume();
        }
    }//GEN-LAST:event_EV_BreastCircumference_FieldKeyTyped

    private void EV_HipCircumference_FieldKeyTyped(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_EV_HipCircumference_FieldKeyTyped
        char ch = evt.getKeyChar();
        if(ch != '.')
        {
            if(ch < '0' || ch >'9' )
            evt.consume();
        }
    }//GEN-LAST:event_EV_HipCircumference_FieldKeyTyped

    private void EV_SkinFold_FieldKeyTyped(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_EV_SkinFold_FieldKeyTyped
        char ch = evt.getKeyChar();
        if(ch != '.')
        {
            if(ch < '0' || ch >'9' )
            evt.consume();
        }
    }//GEN-LAST:event_EV_SkinFold_FieldKeyTyped

    private void EV_Wieght_FieldKeyTyped(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_EV_Wieght_FieldKeyTyped
        char ch = evt.getKeyChar();
        if(ch != '.')
        {
            if(ch < '0' || ch >'9' )
            evt.consume();
        }
    }//GEN-LAST:event_EV_Wieght_FieldKeyTyped

    private void EV_Height_FieldKeyTyped(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_EV_Height_FieldKeyTyped
        char ch = evt.getKeyChar();
        if(ch != '.')
        {
            if(ch < '0' || ch >'9' )
            evt.consume();
        }
    }//GEN-LAST:event_EV_Height_FieldKeyTyped

    private void EV_BMI_BtActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_EV_BMI_BtActionPerformed
        if((EV_Height_Field.getText().equals("") || EV_Wieght_Field.getText().equals("") ))
        {
            new Show_Message_Dialog(this ," please inter the weight and height to calculate BMI ").setVisible(true);
        }
        else
        {
            double weight = Double.parseDouble(EV_Wieght_Field.getText());
            double height = Double.parseDouble(EV_Height_Field.getText())/100;
            double squarHeight = height*height;
            double bmi = weight / squarHeight;

            EV_BMI_Field.setText(String.format("%.2f", bmi));
        }
    }//GEN-LAST:event_EV_BMI_BtActionPerformed

    private void EV_WaistHipRatio_BtActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_EV_WaistHipRatio_BtActionPerformed
        if((EV_WaistCercunference_Field.getText().equals("") || EV_HipCircumference_Field.getText().equals("") ))
        {
            new Show_Message_Dialog(this ," please inter the Waist and hip circuferences to calculate their Ratio ").setVisible(true);
        }
        else
        {
            double waist = Double.parseDouble(EV_WaistCercunference_Field.getText());
            double hip = Double.parseDouble(EV_HipCircumference_Field.getText());
            double ratio = waist / hip;

            EV_WaistHipRatio_Field.setText(String.format("%.2f", ratio));
        }
    }//GEN-LAST:event_EV_WaistHipRatio_BtActionPerformed
    
    private void EV_get_Visit_Data(int patient_id, int last_visit_no)
    {
        int FirstPatient_ID = patient_id;
        int selectedVisitNo = last_visit_no;
        String queryOneTypeRS ;
        try
        {
            EV_getVData_Conn = new DietDB_Connection().getConnection();
                
            queryOneTypeRS = "SELECT * from Visits where ID = ? and PatientID = ?";
		
            EV_getVData_Pstmt = EV_getVData_Conn.prepareStatement(queryOneTypeRS,ResultSet.TYPE_SCROLL_INSENSITIVE, ResultSet.CONCUR_READ_ONLY);
            
            EV_getVData_Pstmt.setInt(1,selectedVisitNo);
            EV_getVData_Pstmt.setInt(2,FirstPatient_ID);
            
            EV_getVData_Rs = EV_getVData_Pstmt.executeQuery();
                
            while(EV_getVData_Rs.next())
            {
                int ee1 = EV_getVData_Rs.getInt(1);
                int ee2 = EV_getVData_Rs.getInt(2);
                ///&&&&&&&&&&&&&&&&&&&&&&&&&&&&&&&&&&&&&&&&&&&&&&&&&&&&&&&&&&&&&&&&&&&&&&&&&&&&&&&&&&&&&&&&&&&&&&&&&&&&&&
                String VP_PName = EV_getVData_Rs.getString(3);
                if(VP_PName.equals("NA"))
                    VP_PName = "";
                EV_PatientName_Field.setText(VP_PName);
                
                String VP_PSex = EV_getVData_Rs.getString(4);
                if(VP_PSex.equals("NA"))
                    EV_Sex_Box.setSelectedIndex(0);
                else
                    EV_Sex_Box.setSelectedItem(VP_PSex);
                
                int VP_PAge = EV_getVData_Rs.getInt(5);
                if(VP_PAge == 0)
                    EV_age_Field.setText("");
                else 
                    EV_age_Field.setText(VP_PAge+"");
                
                String VP_PAddress = EV_getVData_Rs.getString(6);
                if(VP_PAddress.equals("NA"))
                    VP_PAddress = "";
                EV_Address_Field.setText(VP_PAddress);
                
                String VP_PMobile = EV_getVData_Rs.getString(7);
                if(VP_PMobile.equals("NA"))
                    VP_PMobile = "";
                EV_mobile_Field.setText(VP_PMobile);
                
                String VP_PDiet = EV_getVData_Rs.getString(8);
                if(VP_PDiet.equals("NA"))
                    VP_PDiet = "";
                EV_diteType_Field.setText(VP_PDiet);
                
                float VP_PWieght = EV_getVData_Rs.getFloat(9);
                if(VP_PWieght == 0)
                    EV_Wieght_Field.setText("");
                else 
                    EV_Wieght_Field.setText(VP_PWieght+"");
                
                float VP_PHeight = EV_getVData_Rs.getFloat(10);
                if(VP_PHeight == 0)
                    EV_Height_Field.setText("");
                else 
                    EV_Height_Field.setText(VP_PHeight+"");
                
                float VP_PBMI = EV_getVData_Rs.getFloat(11);
                if(VP_PBMI == 0)
                    EV_BMI_Field.setText("");
                else 
                    EV_BMI_Field.setText(String.format("%.2f", VP_PBMI));
                    
                
                float VP_PWaistCercunference = EV_getVData_Rs.getFloat(12);
                if(VP_PWaistCercunference == 0)
                    EV_WaistCercunference_Field.setText("");
                else 
                    EV_WaistCercunference_Field.setText(VP_PWaistCercunference+"");
                
                float VP_PHipCircumference = EV_getVData_Rs.getFloat(13);
                if(VP_PHipCircumference == 0)
                    EV_HipCircumference_Field.setText("");
                else 
                    EV_HipCircumference_Field.setText(VP_PHipCircumference+"");
                
                float VP_PWaistHipRatio = EV_getVData_Rs.getFloat(14);
                if(VP_PWaistHipRatio == 0.00)
                    EV_WaistHipRatio_Field.setText("");
                else 
                    EV_WaistHipRatio_Field.setText(String.format("%.2f", VP_PWaistHipRatio));
                
                float VP_PBreastCircumference = EV_getVData_Rs.getFloat(15);
                if(VP_PBreastCircumference == 0)
                    EV_BreastCircumference_Field.setText("");
                else 
                    EV_BreastCircumference_Field.setText(VP_PBreastCircumference+"");
                
                float VP_PSkinFold = EV_getVData_Rs.getFloat(16);
                if(VP_PSkinFold == 0)
                    EV_SkinFold_Field.setText("");
                else 
                    EV_SkinFold_Field.setText(VP_PSkinFold+"");
                
                String date = EV_getVData_Rs.getString(17);
                
                String VP_Comments = EV_getVData_Rs.getString(18);
                if(VP_Comments.equals("NA"))
                    VP_Comments = "";
                EV_Comments_TextArea.setText(VP_Comments);
                    
            }
                
            queryOneTypeRS = "SELECT MedicationName from Patient_Medication where PatientID = ? and VisitID = ?";
		
            EV_getVData_Pstmt_Medication = EV_getVData_Conn.prepareStatement(queryOneTypeRS,ResultSet.TYPE_SCROLL_INSENSITIVE, ResultSet.CONCUR_READ_ONLY);
		
            EV_getVData_Pstmt_Medication.setInt(1,FirstPatient_ID);
            EV_getVData_Pstmt_Medication.setInt(2,selectedVisitNo);
            
            EV_getVData_Rs_Medication = EV_getVData_Pstmt_Medication.executeQuery();
            
            MedicationTableModel.setRowCount(0);
            String [] Medications = new String[1];
            while(EV_getVData_Rs_Medication.next())
            {
                    
                Medications[0] = EV_getVData_Rs_Medication.getString(1);
                MedicationTableModel.addRow(Medications);
            }
            
            String queryOneTypeRS_3 = ("select ChronicName from Patient_Chronic where PatientID = ?");
            
            EV_getVData_Pstmt_Chronic = EV_getVData_Conn.prepareStatement(queryOneTypeRS_3,ResultSet.TYPE_SCROLL_INSENSITIVE, ResultSet.CONCUR_READ_ONLY);
                                
            EV_getVData_Pstmt_Chronic.setInt(1,FirstPatient_ID);
                                
            EV_getVData_Rs_Chronic = EV_getVData_Pstmt_Chronic.executeQuery();
            
            
            ChronicDeseaseTableModel.setRowCount(0);
            String [] bb = new String[1];
            while(EV_getVData_Rs_Chronic.next())
            {
                
                bb[0] = EV_getVData_Rs_Chronic.getString(1);
                ChronicDeseaseTableModel.addRow(bb);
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
                if (EV_getVData_Conn != null) EV_getVData_Conn.close();
                if (EV_getVData_Rs != null) EV_getVData_Rs.close();
                if (EV_getVData_Pstmt != null) EV_getVData_Pstmt.close();
                if (EV_getVData_Pstmt_Medication != null) EV_getVData_Pstmt_Medication.close();
                if (EV_getVData_Rs_Medication != null) EV_getVData_Rs_Medication.close();
                if (EV_getVData_Pstmt_Chronic != null) EV_getVData_Pstmt_Chronic.close();
                if (EV_getVData_Rs_Chronic != null) EV_getVData_Rs_Chronic.close();
                
            }
            catch(SQLException se)
            {}
        }
    }
    
    private void EV_getEnteredData()
    {
        if(EV_PatientName_Field.getText().equals(""))
            EV_PatentName = "NA";
        else
            EV_PatentName = EV_PatientName_Field.getText();
        
        if(EV_Sex_Box.getSelectedIndex() ==0)
            EV_Sex = "NA";
        else
            EV_Sex = EV_Sex_Box.getSelectedItem().toString();
        
        if(EV_Address_Field.getText().equals(""))
            EV_Address = "NA";
        else
            EV_Address = EV_Address_Field.getText();
        
        if(EV_mobile_Field.getText().equals(""))
            EV_mobil = "NA";
        else
            EV_mobil = EV_mobile_Field.getText();
        
        if(EV_diteType_Field.getText().equals(""))
            EV_DietType = "NA";
        else
            EV_DietType = EV_diteType_Field.getText();
        
        if(EV_age_Field.getText().equals(""))
            EV_Age = 0;
        else
            EV_Age = Integer.parseInt(EV_age_Field.getText());
        
        if(EV_WaistCercunference_Field.getText().equals(""))
            EV_WaistCercunference = 0;
        else
        {
            EV_WaistCercunference = Float.parseFloat(EV_WaistCercunference_Field.getText());
            EV_WaistCercunference = Float.valueOf(EV_decimalFormat.format(EV_WaistCercunference));
        }
        
        if(EV_BreastCircumference_Field.getText().equals(""))
            EV_BreastCircumference = 0;
        else
        {
            EV_BreastCircumference = Float.parseFloat(EV_BreastCircumference_Field.getText());
            EV_BreastCircumference = Float.valueOf(EV_decimalFormat.format(EV_BreastCircumference));
        }
             
        
        if(EV_HipCircumference_Field.getText().equals(""))
            EV_HipCircumference = 0;
        else
        {
            EV_HipCircumference = Float.parseFloat(EV_HipCircumference_Field.getText());
            EV_HipCircumference = Float.valueOf(EV_decimalFormat.format(EV_HipCircumference));
        }
         
        if(EV_SkinFold_Field.getText().equals(""))
            EV_SkinFold = 0;
        else
        {
            EV_SkinFold = Float.parseFloat(EV_SkinFold_Field.getText());
            EV_SkinFold = Float.valueOf(EV_decimalFormat.format(EV_SkinFold));
        }    
        
        if(EV_Height_Field.getText().equals(""))
            EV_Height = 0;
        else
        {
            EV_Height = Float.parseFloat(EV_Height_Field.getText());
            EV_Height = Float.valueOf(EV_decimalFormat.format(EV_Height));
        } 
        
        if(EV_Wieght_Field.getText().equals(""))
            EV_Wieght = 0;
        else
        {
            EV_Wieght = Float.parseFloat(EV_Wieght_Field.getText());
            EV_Wieght = Float.valueOf(EV_decimalFormat.format(EV_Wieght));
        } 
           
        if(EV_BMI_Field.getText().equals(""))
            EV_BMI = 0;
        else
        {
            EV_BMI = Float.parseFloat(EV_BMI_Field.getText());
            EV_BMI = Float.valueOf(EV_decimalFormat.format(EV_BMI));
        } 
        
        if(EV_WaistHipRatio_Field.getText().equals(""))
            EV_WaistHipRatio = 0;
        else
        {
            EV_WaistHipRatio = Float.parseFloat(EV_WaistHipRatio_Field.getText());
            EV_WaistHipRatio = Float.valueOf(EV_decimalFormat.format(EV_WaistHipRatio));
        } 
        
        if(EV_Comments_TextArea.getText().equals(""))
            EV_Comments = " No Notes ";
        else 
            EV_Comments = EV_Comments_TextArea.getText();
        
    }
    private void ClearAllFields()
    {
        EV_PatientName_Field.setText("");
        EV_Address_Field.setText("");
        EV_mobile_Field.setText("");
        EV_age_Field.setText("");
        EV_diteType_Field.setText("");
        EV_Sex_Box.setSelectedIndex(0);
        
        EV_WaistCercunference_Field.setText("");
        EV_BreastCircumference_Field.setText("");
        EV_SkinFold_Field.setText("");
        EV_HipCircumference_Field.setText("");
        EV_Height_Field.setText("");
        EV_Wieght_Field.setText("");
        EV_WaistHipRatio_Field.setText("");
        EV_BMI_Field.setText("");
        
        EV_Comments_TextArea.setText("");
        
        if(EV_MedicationTable != null)
        {
           MedicationTableModel.setRowCount(0);
        }
        
        if(EV_ChronicDeseaseTable != null)
        {
            ChronicDeseaseTableModel.setRowCount(0);
        }  
    }
    private DefaultTableModel ChronicDeseaseTableModel,MedicationTableModel;
    private final int EV_Patient_ID,Visit_ID; 
    private Connection EV_save_Conn,ChronicDesease_deleteConn,EV_getVData_Conn;             
    private PreparedStatement EV_save_Opstm1,EV_Medication_stmt2,EV_getVData_Pstmt,EV_getVData_Pstmt_Medication,EV_getVData_Pstmt_Chronic;
    private Statement ChronicDesease_delete_stmt1,EV_Medication_stmt1;
    
    private ResultSet EV_getVData_Rs,EV_getVData_Rs_Medication,EV_getVData_Rs_Chronic ;
    
    private String EV_PatentName,EV_Sex,EV_mobil,EV_DietType,EV_Address,EV_Comments;
    private int EV_Age;
    private float EV_BMI,EV_WaistHipRatio,EV_WaistCercunference,EV_BreastCircumference,EV_SkinFold,EV_HipCircumference,EV_Height,EV_Wieght;
    private DecimalFormat EV_decimalFormat;
    
    
    
    
    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JTextField EV_Address_Field;
    private javax.swing.JLabel EV_Address_Label;
    private javax.swing.JLabel EV_Age_Label;
    private javax.swing.JButton EV_BMI_Bt;
    private javax.swing.JTextField EV_BMI_Field;
    private javax.swing.JLabel EV_BMI_Label;
    private javax.swing.JLabel EV_BMI_LabelUnit;
    private javax.swing.JLabel EV_BreastCircumferenceCM_Lbl;
    private javax.swing.JTextField EV_BreastCircumference_Field;
    private javax.swing.JLabel EV_BreastCircumference_Label;
    private javax.swing.JTable EV_ChronicDeseaseTable;
    private javax.swing.JScrollPane EV_ChronicDeseaseTable_ScrollPane;
    private javax.swing.JLabel EV_ChronicDesease_Label;
    private javax.swing.JButton EV_ChronicDesease_add_Bt;
    private javax.swing.JButton EV_ChronicDesease_delete_Bt;
    private javax.swing.JLabel EV_Comments_Label;
    private javax.swing.JTextArea EV_Comments_TextArea;
    private javax.swing.JScrollPane EV_Comments_TextArea_ScrollPane;
    private javax.swing.JLabel EV_HeightCM_Lbl;
    private javax.swing.JTextField EV_Height_Field;
    private javax.swing.JLabel EV_Height_Label;
    private javax.swing.JLabel EV_HipCircumferenceCM_Lbl;
    private javax.swing.JTextField EV_HipCircumference_Field;
    private javax.swing.JLabel EV_HipCircumference_Label;
    private javax.swing.JPanel EV_MedicationDataPanel;
    private javax.swing.JTable EV_MedicationTable;
    private javax.swing.JScrollPane EV_MedicationTable_ScrollPane;
    private javax.swing.JLabel EV_Medication_Label;
    private javax.swing.JButton EV_Medication_add_Bt;
    private javax.swing.JButton EV_Medication_delete_Bt;
    private javax.swing.JPanel EV_PatientDataPanel;
    private javax.swing.JTextField EV_PatientName_Field;
    private javax.swing.JLabel EV_PatientName_Label;
    private javax.swing.JComboBox EV_Sex_Box;
    private javax.swing.JLabel EV_Sex_Lbl;
    private javax.swing.JLabel EV_SkinFoldCM_Lbl;
    private javax.swing.JTextField EV_SkinFold_Field;
    private javax.swing.JLabel EV_SkinFold_Label;
    private javax.swing.JToolBar EV_ToolBar;
    private javax.swing.JPanel EV_VisitDataPanel;
    private javax.swing.JTextField EV_WaistCercunference_Field;
    private javax.swing.JLabel EV_WaistCircumferenceCM_Lbl;
    private javax.swing.JLabel EV_WaistCircumference_Label;
    private javax.swing.JButton EV_WaistHipRatio_Bt;
    private javax.swing.JTextField EV_WaistHipRatio_Field;
    private javax.swing.JLabel EV_WaistHipRatio_Label;
    private javax.swing.JLabel EV_WieghtKg_Lbl;
    private javax.swing.JTextField EV_Wieght_Field;
    private javax.swing.JLabel EV_Wieght_Label;
    private javax.swing.JTextField EV_age_Field;
    private javax.swing.JTextField EV_diteType_Field;
    private javax.swing.JLabel EV_diteType_Label;
    private javax.swing.JButton EV_exitBt;
    private javax.swing.JTextField EV_mobile_Field;
    private javax.swing.JLabel EV_mobile_Label;
    private javax.swing.JButton EV_saveBt;
    private javax.swing.JLabel EV_year_Label;
    private javax.swing.JPanel Save_Opers_DataPanel3;
    // End of variables declaration//GEN-END:variables
}
