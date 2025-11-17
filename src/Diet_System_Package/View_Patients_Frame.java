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
import javax.swing.ListSelectionModel;
import javax.swing.RowFilter;
import javax.swing.event.DocumentEvent;
import javax.swing.event.DocumentListener;
import javax.swing.event.ListSelectionEvent;
import javax.swing.event.ListSelectionListener;
import javax.swing.table.DefaultTableModel;
import javax.swing.table.JTableHeader;
import javax.swing.table.TableModel;
import javax.swing.table.TableRowSorter;
/**
 *
 * @author Mos3b
 */
public class View_Patients_Frame extends javax.swing.JFrame {

    /**
     * Creates new form QEmpD_InternalFrame
     * @param patient_id
     */
    public View_Patients_Frame(int patient_id) {
        initComponents();
        
        VPs_patientID = patient_id;
        get_Patient_All_Visits_Data(VPs_patientID);
        
        JTableHeader Oper_Rep_table_header = VPs_Patients_table.getTableHeader();
        Oper_Rep_table_header.setFont(new java.awt.Font("SansSerif", 1, 15));
		
        VPs_Patients_table.setFont(new java.awt.Font("SansSerif", 1, 15));
        VPs_Patients_table.setSelectionMode(0);
        VPs_Patients_table.setRowHeight(30);
        ListSelectionModel cellSelectionModel = VPs_Patients_table.getSelectionModel();
        cellSelectionModel.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);
        cellSelectionModel.addListSelectionListener(new ListSelectionListener()
        {
            @Override
            public void valueChanged(ListSelectionEvent e )
            {            
                if(!VPs_Patients_table.getSelectionModel().isSelectionEmpty())
                {
                    get_Patient_Visit_Data(Integer.parseInt(VPs_Patients_table.getValueAt(VPs_Patients_table.getSelectedRow(),0).toString().trim()));
                }
                else 
                {}
            }  
        });
        
        VPs_rowSorter = new TableRowSorter<>(VPs_Patients_table.getModel());
        VPs_Patients_table.setRowSorter(VPs_rowSorter);
        VPs_Filter_Field.getDocument().addDocumentListener(new DocumentListener()
        {
            @Override
            public void insertUpdate(DocumentEvent e) 
            {
                String text = VPs_Filter_Field.getText();

                if (text.trim().length() == 0) 
                {
                    VPs_rowSorter.setRowFilter(null);
                    VPs_Patients_table.clearSelection();
                    ClearAllFields();
                    
                } 
                else 
                {
                    VPs_rowSorter.setRowFilter(RowFilter.regexFilter("(?i)" + text,1));
                    VPs_Patients_table.clearSelection();
                    ClearAllFields();
                }
            }

            @Override
            public void removeUpdate(DocumentEvent e) 
            {
                String text = VPs_Filter_Field.getText();

                if (text.trim().length() == 0) 
                {
                    VPs_rowSorter.setRowFilter(null);
                    VPs_Patients_table.clearSelection();
                    ClearAllFields();
                } 
                else 
                {
                    VPs_rowSorter.setRowFilter(RowFilter.regexFilter("(?i)" + text,1));
                    VPs_Patients_table.clearSelection();
                    ClearAllFields();
                }
            }

            @Override
            public void changedUpdate(DocumentEvent e) 
            {
                throw new UnsupportedOperationException("Not supported yet."); 
            }

        });
    }

    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        VPs_ToolBar = new javax.swing.JToolBar();
        VPs_newBt = new javax.swing.JButton();
        VPs_refreshBt = new javax.swing.JButton();
        VPs_editBt = new javax.swing.JButton();
        VPs_deleteBt = new javax.swing.JButton();
        VPs_exitBt = new javax.swing.JButton();
        VPs_TablePanel = new javax.swing.JPanel();
        VPs_Filter_Field = new javax.swing.JTextField();
        VPs_Filter_Lbl = new javax.swing.JLabel();
        VPs_Patients_table_ScrollPane = new javax.swing.JScrollPane();
        VPs_Patients_table = new javax.swing.JTable();
        VPs_DataPanel_1 = new javax.swing.JPanel();
        VPs_Sex_Lbl = new javax.swing.JLabel();
        VPs_Age_Label = new javax.swing.JLabel();
        VPs_Age_Field = new javax.swing.JTextField();
        VPs_PatientName_Label = new javax.swing.JLabel();
        VPs_PatientName_Field = new javax.swing.JTextField();
        VPs_Year_Label = new javax.swing.JLabel();
        VPs_Address_Label = new javax.swing.JLabel();
        VPs_Address_Field = new javax.swing.JTextField();
        VPs_Mobile_Label = new javax.swing.JLabel();
        VPs_mobile_Field = new javax.swing.JTextField();
        VPs_Diet_Label = new javax.swing.JLabel();
        VPs_Diet_Field = new javax.swing.JTextField();
        VPs_Sex_Field = new javax.swing.JTextField();
        VPs_DataPanel_2 = new javax.swing.JPanel();
        VPs_WaistCircumferenceCM_Lbl = new javax.swing.JLabel();
        VPs_WaistCircumference_Label = new javax.swing.JLabel();
        VPs_WaistCercunference_Field = new javax.swing.JTextField();
        VPs_Wieght_Label = new javax.swing.JLabel();
        VPs_Wieght_Field = new javax.swing.JTextField();
        VPs_Height_Label = new javax.swing.JLabel();
        VPs_Height_Field = new javax.swing.JTextField();
        VPs_HipCircumference_Label = new javax.swing.JLabel();
        VPs_HipCircumference_Field = new javax.swing.JTextField();
        VPs_HipCircumferenceCM_Lbl = new javax.swing.JLabel();
        VPs_WieghtCM_Lbl = new javax.swing.JLabel();
        VPs_HeightCM_Lbl = new javax.swing.JLabel();
        VPs_BreastCircumference_Label = new javax.swing.JLabel();
        VPs_BreastCircumference_Field = new javax.swing.JTextField();
        VPs_BreastCircumferenceCM_Lbl = new javax.swing.JLabel();
        VPs_SkinFold_Label = new javax.swing.JLabel();
        VPs_SkinFold_Field = new javax.swing.JTextField();
        VPs_SkinFoldCM_Lbl = new javax.swing.JLabel();
        VPs_BMI_Label = new javax.swing.JLabel();
        VPs_BMI_Field = new javax.swing.JTextField();
        VPs_BMI_UnilLabel = new javax.swing.JLabel();
        VPs_WaistHipRatio_Label = new javax.swing.JLabel();
        VPs_WaistHipRatio_Field = new javax.swing.JTextField();
        VPs_DataPanel_3 = new javax.swing.JPanel();
        VPs_Maedication_Label = new javax.swing.JLabel();
        VPs_Chronic_Label = new javax.swing.JLabel();
        VPs_MedicationTable_ScrollPane = new javax.swing.JScrollPane();
        VPs_MedicationTable = new javax.swing.JTable();
        VPs_ChronicDeseaseTable_ScrollPane = new javax.swing.JScrollPane();
        VPs_ChronicDeseaseTable = new javax.swing.JTable();
        VPs_DataPanel_4 = new javax.swing.JPanel();
        VPs_Comments_Label = new javax.swing.JLabel();
        VPs_Comments_TextArea_ScrollPane = new javax.swing.JScrollPane();
        VPs_Comments_TextArea = new javax.swing.JTextArea();

        setDefaultCloseOperation(javax.swing.WindowConstants.DISPOSE_ON_CLOSE);
        setTitle("View Patient Details");

        VPs_ToolBar.setBorder(javax.swing.BorderFactory.createEtchedBorder());
        VPs_ToolBar.setRollover(true);
        //QV_ToolBar.setComponentOrientation(ComponentOrientation.RIGHT_TO_LEFT);

        VPs_newBt.setIcon(new javax.swing.ImageIcon(getClass().getResource("/Diet_System_Package/new.png"))); // NOI18N
        VPs_newBt.setText("  New  ");
        VPs_newBt.setToolTipText("New Visit");
        VPs_newBt.setBorder(javax.swing.BorderFactory.createBevelBorder(javax.swing.border.BevelBorder.RAISED));
        VPs_newBt.setFocusable(false);
        VPs_newBt.setHorizontalTextPosition(javax.swing.SwingConstants.CENTER);
        VPs_newBt.setMaximumSize(new java.awt.Dimension(80, 50));
        VPs_newBt.setPreferredSize(new java.awt.Dimension(70, 50));
        VPs_newBt.setVerticalTextPosition(javax.swing.SwingConstants.BOTTOM);
        VPs_newBt.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                VPs_newBtActionPerformed(evt);
            }
        });
        VPs_ToolBar.add(VPs_newBt);

        VPs_refreshBt.setIcon(new javax.swing.ImageIcon(getClass().getResource("/Diet_System_Package/refresh.png"))); // NOI18N
        VPs_refreshBt.setText("Refresh");
        VPs_refreshBt.setToolTipText("Refresh Visits View");
        VPs_refreshBt.setBorder(javax.swing.BorderFactory.createBevelBorder(javax.swing.border.BevelBorder.RAISED));
        VPs_refreshBt.setFocusable(false);
        VPs_refreshBt.setHorizontalTextPosition(javax.swing.SwingConstants.CENTER);
        VPs_refreshBt.setMaximumSize(new java.awt.Dimension(80, 50));
        VPs_refreshBt.setPreferredSize(new java.awt.Dimension(70, 50));
        VPs_refreshBt.setVerticalTextPosition(javax.swing.SwingConstants.BOTTOM);
        VPs_refreshBt.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                VPs_refreshBtActionPerformed(evt);
            }
        });
        VPs_ToolBar.add(VPs_refreshBt);

        VPs_editBt.setIcon(new javax.swing.ImageIcon(getClass().getResource("/Diet_System_Package/save.png"))); // NOI18N
        VPs_editBt.setText("Edit");
        VPs_editBt.setToolTipText("Edit Visit");
        VPs_editBt.setBorder(javax.swing.BorderFactory.createBevelBorder(javax.swing.border.BevelBorder.RAISED));
        VPs_editBt.setFocusable(false);
        VPs_editBt.setHorizontalTextPosition(javax.swing.SwingConstants.CENTER);
        VPs_editBt.setMaximumSize(new java.awt.Dimension(80, 50));
        VPs_editBt.setPreferredSize(new java.awt.Dimension(70, 50));
        VPs_editBt.setVerticalTextPosition(javax.swing.SwingConstants.BOTTOM);
        VPs_editBt.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                VPs_editBtActionPerformed(evt);
            }
        });
        VPs_ToolBar.add(VPs_editBt);

        VPs_deleteBt.setIcon(new javax.swing.ImageIcon(getClass().getResource("/Diet_System_Package/delete.png"))); // NOI18N
        VPs_deleteBt.setText("Delete");
        VPs_deleteBt.setToolTipText("Delete Visit");
        VPs_deleteBt.setBorder(javax.swing.BorderFactory.createBevelBorder(javax.swing.border.BevelBorder.RAISED));
        VPs_deleteBt.setFocusable(false);
        VPs_deleteBt.setHorizontalTextPosition(javax.swing.SwingConstants.CENTER);
        VPs_deleteBt.setMaximumSize(new java.awt.Dimension(80, 50));
        VPs_deleteBt.setPreferredSize(new java.awt.Dimension(70, 50));
        VPs_deleteBt.setVerticalTextPosition(javax.swing.SwingConstants.BOTTOM);
        VPs_deleteBt.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                VPs_deleteBtActionPerformed(evt);
            }
        });
        VPs_ToolBar.add(VPs_deleteBt);

        VPs_exitBt.setIcon(new javax.swing.ImageIcon(getClass().getResource("/Diet_System_Package/exit.png"))); // NOI18N
        VPs_exitBt.setText("  Exit  ");
        VPs_exitBt.setToolTipText("Exit visit view");
        VPs_exitBt.setBorder(javax.swing.BorderFactory.createBevelBorder(javax.swing.border.BevelBorder.RAISED));
        VPs_exitBt.setFocusable(false);
        VPs_exitBt.setHorizontalTextPosition(javax.swing.SwingConstants.CENTER);
        VPs_exitBt.setMaximumSize(new java.awt.Dimension(80, 50));
        VPs_exitBt.setPreferredSize(new java.awt.Dimension(70, 50));
        VPs_exitBt.setVerticalTextPosition(javax.swing.SwingConstants.BOTTOM);
        VPs_exitBt.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                VPs_exitBtActionPerformed(evt);
            }
        });
        VPs_ToolBar.add(VPs_exitBt);

        VPs_TablePanel.setBorder(javax.swing.BorderFactory.createEtchedBorder());

        VPs_Filter_Field.setFont(new java.awt.Font("SansSerif", 1, 18)); // NOI18N
        VPs_Filter_Field.setHorizontalAlignment(javax.swing.JTextField.LEFT);

        VPs_Filter_Lbl.setFont(new java.awt.Font("SansSerif", 1, 20)); // NOI18N
        VPs_Filter_Lbl.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        VPs_Filter_Lbl.setText("Filter:");

        VPs_Patients_table_ScrollPane.setVerticalScrollBarPolicy(javax.swing.ScrollPaneConstants.VERTICAL_SCROLLBAR_ALWAYS);
        //Oper_Rep_Table_ScrollPane.setComponentOrientation(ComponentOrientation.RIGHT_TO_LEFT);

        Visits_tableModel = new javax.swing.table.DefaultTableModel(
            new Object [][]
            {},
            new String []
            {
                "Visit ID","Visit Date"
            }

        )
        {public boolean isCellEditable(int row, int column){return false;}}
        ;
        VPs_Patients_table.setShowGrid(true);
        //QV_tableModel.setFont( "Serif", Font.BOLD, 15));
    VPs_Patients_table.setModel(Visits_tableModel);

    JTableHeader Visits_table_header = VPs_Patients_table.getTableHeader();
    Visits_table_header.setFont(new java.awt.Font("SansSerif", 1, 15));

    //
    /*
    VPs_Patients_table.setModel(new javax.swing.table.DefaultTableModel(
        new Object [][]
        {

            { null,null,null,null,null,null}},
        new String []
        {
            "—ﬁ„ ”Ã· «·„ƒÂ·","≈”„ «·„ƒÂ·", "œ—Ã… «·„ƒÂ·", "«· Œ’’", " «—ÌŒ «·Õ’Ê· ⁄·ÌÂ","«· ﬁœÌ— «·⁄«„"

        }
    )
    {public boolean isCellEditable(int row, int column){return false;}}
    );
    */
    VPs_Patients_table.setAutoResizeMode(javax.swing.JTable.AUTO_RESIZE_ALL_COLUMNS);
    VPs_Patients_table_ScrollPane.setViewportView(VPs_Patients_table);
    //Visits_table.setAutoResizeMode(JTable.AUTO_RESIZE_OFF);

    VPs_Patients_table.setDefaultRenderer(Object.class, new WidthRenderer());
    //PatientNames_table.setComponentOrientation(ComponentOrientation.LEFT_TO_RIGHT);

    javax.swing.GroupLayout VPs_TablePanelLayout = new javax.swing.GroupLayout(VPs_TablePanel);
    VPs_TablePanel.setLayout(VPs_TablePanelLayout);
    VPs_TablePanelLayout.setHorizontalGroup(
        VPs_TablePanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
        .addGroup(VPs_TablePanelLayout.createSequentialGroup()
            .addContainerGap()
            .addComponent(VPs_Filter_Lbl)
            .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
            .addComponent(VPs_Filter_Field, javax.swing.GroupLayout.PREFERRED_SIZE, 297, javax.swing.GroupLayout.PREFERRED_SIZE)
            .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, VPs_TablePanelLayout.createSequentialGroup()
            .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
            .addComponent(VPs_Patients_table_ScrollPane, javax.swing.GroupLayout.PREFERRED_SIZE, 376, javax.swing.GroupLayout.PREFERRED_SIZE)
            .addGap(23, 23, 23))
    );
    VPs_TablePanelLayout.setVerticalGroup(
        VPs_TablePanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
        .addGroup(VPs_TablePanelLayout.createSequentialGroup()
            .addContainerGap()
            .addComponent(VPs_Patients_table_ScrollPane)
            .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
            .addGroup(VPs_TablePanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                .addComponent(VPs_Filter_Lbl, javax.swing.GroupLayout.PREFERRED_SIZE, 30, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addComponent(VPs_Filter_Field, javax.swing.GroupLayout.PREFERRED_SIZE, 35, javax.swing.GroupLayout.PREFERRED_SIZE))
            .addGap(36, 36, 36))
    );

    VPs_DataPanel_1.setBackground(new java.awt.Color(153, 0, 153));
    VPs_DataPanel_1.setBorder(javax.swing.BorderFactory.createEtchedBorder());

    VPs_Sex_Lbl.setFont(new java.awt.Font("SansSerif", 1, 18)); // NOI18N
    VPs_Sex_Lbl.setForeground(new java.awt.Color(255, 255, 255));
    VPs_Sex_Lbl.setHorizontalAlignment(javax.swing.SwingConstants.RIGHT);
    VPs_Sex_Lbl.setText("Sex");

    VPs_Age_Label.setFont(new java.awt.Font("SansSerif", 1, 18)); // NOI18N
    VPs_Age_Label.setForeground(new java.awt.Color(255, 255, 255));
    VPs_Age_Label.setHorizontalAlignment(javax.swing.SwingConstants.RIGHT);
    VPs_Age_Label.setText("Age");

    VPs_Age_Field.setEditable(false);
    VPs_Age_Field.setBackground(new java.awt.Color(204, 204, 204));
    VPs_Age_Field.setFont(new java.awt.Font("SansSerif", 1, 14)); // NOI18N
    VPs_Age_Field.setHorizontalAlignment(javax.swing.JTextField.CENTER);

    VPs_PatientName_Label.setFont(new java.awt.Font("SansSerif", 1, 18)); // NOI18N
    VPs_PatientName_Label.setForeground(new java.awt.Color(255, 255, 255));
    VPs_PatientName_Label.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
    VPs_PatientName_Label.setText("Patient Name");

    VPs_PatientName_Field.setEditable(false);
    VPs_PatientName_Field.setBackground(new java.awt.Color(204, 204, 204));
    VPs_PatientName_Field.setFont(new java.awt.Font("SansSerif", 1, 14)); // NOI18N
    VPs_PatientName_Field.setHorizontalAlignment(javax.swing.JTextField.CENTER);

    VPs_Year_Label.setFont(new java.awt.Font("SansSerif", 1, 18)); // NOI18N
    VPs_Year_Label.setForeground(new java.awt.Color(255, 255, 255));
    VPs_Year_Label.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
    VPs_Year_Label.setText("Years");

    VPs_Address_Label.setFont(new java.awt.Font("SansSerif", 1, 18)); // NOI18N
    VPs_Address_Label.setForeground(new java.awt.Color(255, 255, 255));
    VPs_Address_Label.setHorizontalAlignment(javax.swing.SwingConstants.RIGHT);
    VPs_Address_Label.setText("Address");

    VPs_Address_Field.setEditable(false);
    VPs_Address_Field.setBackground(new java.awt.Color(204, 204, 204));
    VPs_Address_Field.setFont(new java.awt.Font("SansSerif", 1, 14)); // NOI18N
    VPs_Address_Field.setHorizontalAlignment(javax.swing.JTextField.CENTER);

    VPs_Mobile_Label.setFont(new java.awt.Font("SansSerif", 1, 18)); // NOI18N
    VPs_Mobile_Label.setForeground(new java.awt.Color(255, 255, 255));
    VPs_Mobile_Label.setHorizontalAlignment(javax.swing.SwingConstants.RIGHT);
    VPs_Mobile_Label.setText("Mobile");

    VPs_mobile_Field.setEditable(false);
    VPs_mobile_Field.setBackground(new java.awt.Color(204, 204, 204));
    VPs_mobile_Field.setFont(new java.awt.Font("SansSerif", 1, 14)); // NOI18N
    VPs_mobile_Field.setHorizontalAlignment(javax.swing.JTextField.CENTER);

    VPs_Diet_Label.setFont(new java.awt.Font("SansSerif", 1, 18)); // NOI18N
    VPs_Diet_Label.setForeground(new java.awt.Color(255, 255, 255));
    VPs_Diet_Label.setHorizontalAlignment(javax.swing.SwingConstants.RIGHT);
    VPs_Diet_Label.setText("Diet Type");

    VPs_Diet_Field.setEditable(false);
    VPs_Diet_Field.setBackground(new java.awt.Color(204, 204, 204));
    VPs_Diet_Field.setFont(new java.awt.Font("SansSerif", 1, 14)); // NOI18N
    VPs_Diet_Field.setHorizontalAlignment(javax.swing.JTextField.CENTER);

    VPs_Sex_Field.setEditable(false);
    VPs_Sex_Field.setBackground(new java.awt.Color(204, 204, 204));
    VPs_Sex_Field.setFont(new java.awt.Font("SansSerif", 1, 14)); // NOI18N
    VPs_Sex_Field.setHorizontalAlignment(javax.swing.JTextField.CENTER);

    javax.swing.GroupLayout VPs_DataPanel_1Layout = new javax.swing.GroupLayout(VPs_DataPanel_1);
    VPs_DataPanel_1.setLayout(VPs_DataPanel_1Layout);
    VPs_DataPanel_1Layout.setHorizontalGroup(
        VPs_DataPanel_1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
        .addGroup(VPs_DataPanel_1Layout.createSequentialGroup()
            .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
            .addGroup(VPs_DataPanel_1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                .addGroup(VPs_DataPanel_1Layout.createSequentialGroup()
                    .addGroup(VPs_DataPanel_1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                        .addComponent(VPs_Age_Label, javax.swing.GroupLayout.Alignment.TRAILING, javax.swing.GroupLayout.PREFERRED_SIZE, 114, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addComponent(VPs_Address_Label, javax.swing.GroupLayout.PREFERRED_SIZE, 114, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addGroup(VPs_DataPanel_1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                        .addGroup(VPs_DataPanel_1Layout.createSequentialGroup()
                            .addGap(32, 32, 32)
                            .addComponent(VPs_Age_Field, javax.swing.GroupLayout.PREFERRED_SIZE, 120, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                            .addComponent(VPs_Year_Label, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
                        .addGroup(VPs_DataPanel_1Layout.createSequentialGroup()
                            .addGap(29, 29, 29)
                            .addComponent(VPs_Address_Field))))
                .addGroup(VPs_DataPanel_1Layout.createSequentialGroup()
                    .addComponent(VPs_PatientName_Label)
                    .addGap(26, 26, 26)
                    .addComponent(VPs_PatientName_Field, javax.swing.GroupLayout.PREFERRED_SIZE, 275, javax.swing.GroupLayout.PREFERRED_SIZE)))
            .addGap(60, 60, 60)
            .addGroup(VPs_DataPanel_1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                .addComponent(VPs_Mobile_Label, javax.swing.GroupLayout.PREFERRED_SIZE, 79, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGroup(VPs_DataPanel_1Layout.createSequentialGroup()
                    .addComponent(VPs_Sex_Lbl, javax.swing.GroupLayout.PREFERRED_SIZE, 96, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addGap(5, 5, 5))
                .addComponent(VPs_Diet_Label))
            .addGap(18, 18, 18)
            .addGroup(VPs_DataPanel_1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                .addGroup(VPs_DataPanel_1Layout.createSequentialGroup()
                    .addComponent(VPs_Sex_Field, javax.swing.GroupLayout.PREFERRED_SIZE, 118, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addGap(0, 0, Short.MAX_VALUE))
                .addComponent(VPs_mobile_Field)
                .addComponent(VPs_Diet_Field, javax.swing.GroupLayout.Alignment.TRAILING))
            .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
    );
    VPs_DataPanel_1Layout.setVerticalGroup(
        VPs_DataPanel_1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
        .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, VPs_DataPanel_1Layout.createSequentialGroup()
            .addContainerGap(21, Short.MAX_VALUE)
            .addGroup(VPs_DataPanel_1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                .addComponent(VPs_PatientName_Field, javax.swing.GroupLayout.PREFERRED_SIZE, 30, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addComponent(VPs_PatientName_Label, javax.swing.GroupLayout.PREFERRED_SIZE, 35, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addComponent(VPs_Sex_Lbl, javax.swing.GroupLayout.PREFERRED_SIZE, 36, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addComponent(VPs_Sex_Field, javax.swing.GroupLayout.PREFERRED_SIZE, 30, javax.swing.GroupLayout.PREFERRED_SIZE))
            .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
            .addGroup(VPs_DataPanel_1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                .addComponent(VPs_Address_Field, javax.swing.GroupLayout.PREFERRED_SIZE, 30, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addComponent(VPs_Address_Label, javax.swing.GroupLayout.PREFERRED_SIZE, 35, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addComponent(VPs_Mobile_Label, javax.swing.GroupLayout.PREFERRED_SIZE, 35, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addComponent(VPs_mobile_Field, javax.swing.GroupLayout.PREFERRED_SIZE, 30, javax.swing.GroupLayout.PREFERRED_SIZE))
            .addGap(8, 8, 8)
            .addGroup(VPs_DataPanel_1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                .addComponent(VPs_Diet_Field, javax.swing.GroupLayout.PREFERRED_SIZE, 30, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addComponent(VPs_Diet_Label, javax.swing.GroupLayout.PREFERRED_SIZE, 30, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addComponent(VPs_Year_Label, javax.swing.GroupLayout.PREFERRED_SIZE, 35, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addComponent(VPs_Age_Field, javax.swing.GroupLayout.PREFERRED_SIZE, 30, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addComponent(VPs_Age_Label, javax.swing.GroupLayout.PREFERRED_SIZE, 35, javax.swing.GroupLayout.PREFERRED_SIZE))
            .addContainerGap(21, Short.MAX_VALUE))
    );

    VPs_DataPanel_2.setBackground(new java.awt.Color(0, 153, 153));
    VPs_DataPanel_2.setBorder(javax.swing.BorderFactory.createEtchedBorder());

    VPs_WaistCircumferenceCM_Lbl.setFont(new java.awt.Font("SansSerif", 1, 16)); // NOI18N
    VPs_WaistCircumferenceCM_Lbl.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
    VPs_WaistCircumferenceCM_Lbl.setText("Cm");

    VPs_WaistCircumference_Label.setBackground(new java.awt.Color(255, 255, 255));
    VPs_WaistCircumference_Label.setFont(new java.awt.Font("SansSerif", 1, 16)); // NOI18N
    VPs_WaistCircumference_Label.setHorizontalAlignment(javax.swing.SwingConstants.RIGHT);
    VPs_WaistCircumference_Label.setText("Waist Circumference");

    VPs_WaistCercunference_Field.setEditable(false);
    VPs_WaistCercunference_Field.setFont(new java.awt.Font("SansSerif", 1, 14)); // NOI18N
    VPs_WaistCercunference_Field.setHorizontalAlignment(javax.swing.JTextField.CENTER);

    VPs_Wieght_Label.setFont(new java.awt.Font("SansSerif", 1, 16)); // NOI18N
    VPs_Wieght_Label.setHorizontalAlignment(javax.swing.SwingConstants.RIGHT);
    VPs_Wieght_Label.setText("Wieght");

    VPs_Wieght_Field.setEditable(false);
    VPs_Wieght_Field.setFont(new java.awt.Font("SansSerif", 1, 14)); // NOI18N
    VPs_Wieght_Field.setHorizontalAlignment(javax.swing.JTextField.CENTER);

    VPs_Height_Label.setFont(new java.awt.Font("SansSerif", 1, 16)); // NOI18N
    VPs_Height_Label.setHorizontalAlignment(javax.swing.SwingConstants.RIGHT);
    VPs_Height_Label.setText("Height");

    VPs_Height_Field.setEditable(false);
    VPs_Height_Field.setFont(new java.awt.Font("SansSerif", 1, 14)); // NOI18N
    VPs_Height_Field.setHorizontalAlignment(javax.swing.JTextField.CENTER);

    VPs_HipCircumference_Label.setFont(new java.awt.Font("SansSerif", 1, 16)); // NOI18N
    VPs_HipCircumference_Label.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
    VPs_HipCircumference_Label.setText("Hip Circumference");

    VPs_HipCircumference_Field.setEditable(false);
    VPs_HipCircumference_Field.setFont(new java.awt.Font("SansSerif", 1, 14)); // NOI18N
    VPs_HipCircumference_Field.setHorizontalAlignment(javax.swing.JTextField.CENTER);

    VPs_HipCircumferenceCM_Lbl.setFont(new java.awt.Font("SansSerif", 1, 16)); // NOI18N
    VPs_HipCircumferenceCM_Lbl.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
    VPs_HipCircumferenceCM_Lbl.setText("Cm");

    VPs_WieghtCM_Lbl.setFont(new java.awt.Font("SansSerif", 1, 16)); // NOI18N
    VPs_WieghtCM_Lbl.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
    VPs_WieghtCM_Lbl.setText("Kg");

    VPs_HeightCM_Lbl.setFont(new java.awt.Font("SansSerif", 1, 16)); // NOI18N
    VPs_HeightCM_Lbl.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
    VPs_HeightCM_Lbl.setText("Cm");

    VPs_BreastCircumference_Label.setFont(new java.awt.Font("SansSerif", 1, 16)); // NOI18N
    VPs_BreastCircumference_Label.setHorizontalAlignment(javax.swing.SwingConstants.RIGHT);
    VPs_BreastCircumference_Label.setText("Breast Circumference");

    VPs_BreastCircumference_Field.setEditable(false);
    VPs_BreastCircumference_Field.setFont(new java.awt.Font("SansSerif", 1, 14)); // NOI18N
    VPs_BreastCircumference_Field.setHorizontalAlignment(javax.swing.JTextField.CENTER);

    VPs_BreastCircumferenceCM_Lbl.setFont(new java.awt.Font("SansSerif", 1, 16)); // NOI18N
    VPs_BreastCircumferenceCM_Lbl.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
    VPs_BreastCircumferenceCM_Lbl.setText("Cm");

    VPs_SkinFold_Label.setFont(new java.awt.Font("SansSerif", 1, 16)); // NOI18N
    VPs_SkinFold_Label.setHorizontalAlignment(javax.swing.SwingConstants.RIGHT);
    VPs_SkinFold_Label.setText("Skin Fold");

    VPs_SkinFold_Field.setEditable(false);
    VPs_SkinFold_Field.setFont(new java.awt.Font("SansSerif", 1, 14)); // NOI18N
    VPs_SkinFold_Field.setHorizontalAlignment(javax.swing.JTextField.CENTER);

    VPs_SkinFoldCM_Lbl.setFont(new java.awt.Font("SansSerif", 1, 16)); // NOI18N
    VPs_SkinFoldCM_Lbl.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
    VPs_SkinFoldCM_Lbl.setText("Cm");

    VPs_BMI_Label.setFont(new java.awt.Font("SansSerif", 1, 16)); // NOI18N
    VPs_BMI_Label.setHorizontalAlignment(javax.swing.SwingConstants.RIGHT);
    VPs_BMI_Label.setText("BMI");

    VPs_BMI_Field.setEditable(false);
    VPs_BMI_Field.setFont(new java.awt.Font("SansSerif", 1, 14)); // NOI18N
    VPs_BMI_Field.setHorizontalAlignment(javax.swing.JTextField.CENTER);

    VPs_BMI_UnilLabel.setFont(new java.awt.Font("SansSerif", 1, 16)); // NOI18N
    VPs_BMI_UnilLabel.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
    VPs_BMI_UnilLabel.setText("<html>Kg / m<sup>2</sup></html>");

    VPs_WaistHipRatio_Label.setFont(new java.awt.Font("SansSerif", 1, 16)); // NOI18N
    VPs_WaistHipRatio_Label.setHorizontalAlignment(javax.swing.SwingConstants.RIGHT);
    VPs_WaistHipRatio_Label.setText("Waist / Hip Ratio");

    VPs_WaistHipRatio_Field.setEditable(false);
    VPs_WaistHipRatio_Field.setFont(new java.awt.Font("SansSerif", 1, 14)); // NOI18N
    VPs_WaistHipRatio_Field.setHorizontalAlignment(javax.swing.JTextField.CENTER);

    javax.swing.GroupLayout VPs_DataPanel_2Layout = new javax.swing.GroupLayout(VPs_DataPanel_2);
    VPs_DataPanel_2.setLayout(VPs_DataPanel_2Layout);
    VPs_DataPanel_2Layout.setHorizontalGroup(
        VPs_DataPanel_2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
        .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, VPs_DataPanel_2Layout.createSequentialGroup()
            .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
            .addGroup(VPs_DataPanel_2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING, false)
                .addComponent(VPs_Wieght_Label, javax.swing.GroupLayout.Alignment.LEADING, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addComponent(VPs_Height_Label, javax.swing.GroupLayout.Alignment.LEADING, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addComponent(VPs_BMI_Label, javax.swing.GroupLayout.Alignment.LEADING, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addComponent(VPs_SkinFold_Label, javax.swing.GroupLayout.DEFAULT_SIZE, 172, Short.MAX_VALUE))
            .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
            .addGroup(VPs_DataPanel_2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                .addComponent(VPs_Wieght_Field, javax.swing.GroupLayout.DEFAULT_SIZE, 153, Short.MAX_VALUE)
                .addComponent(VPs_Height_Field)
                .addComponent(VPs_BMI_Field)
                .addComponent(VPs_SkinFold_Field))
            .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
            .addGroup(VPs_DataPanel_2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING, false)
                .addComponent(VPs_SkinFoldCM_Lbl, javax.swing.GroupLayout.Alignment.LEADING, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addComponent(VPs_BMI_UnilLabel, javax.swing.GroupLayout.Alignment.LEADING, javax.swing.GroupLayout.DEFAULT_SIZE, 61, Short.MAX_VALUE)
                .addComponent(VPs_WieghtCM_Lbl, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addComponent(VPs_HeightCM_Lbl, javax.swing.GroupLayout.Alignment.LEADING, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
            .addGap(55, 55, 55)
            .addGroup(VPs_DataPanel_2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                .addComponent(VPs_WaistCircumference_Label, javax.swing.GroupLayout.PREFERRED_SIZE, 166, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addComponent(VPs_BreastCircumference_Label)
                .addComponent(VPs_WaistHipRatio_Label, javax.swing.GroupLayout.PREFERRED_SIZE, 166, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addComponent(VPs_HipCircumference_Label, javax.swing.GroupLayout.PREFERRED_SIZE, 166, javax.swing.GroupLayout.PREFERRED_SIZE))
            .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
            .addGroup(VPs_DataPanel_2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                .addComponent(VPs_HipCircumference_Field, javax.swing.GroupLayout.DEFAULT_SIZE, 147, Short.MAX_VALUE)
                .addComponent(VPs_WaistCercunference_Field, javax.swing.GroupLayout.Alignment.TRAILING)
                .addComponent(VPs_WaistHipRatio_Field)
                .addComponent(VPs_BreastCircumference_Field))
            .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
            .addGroup(VPs_DataPanel_2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                .addComponent(VPs_HipCircumferenceCM_Lbl, javax.swing.GroupLayout.PREFERRED_SIZE, 47, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addComponent(VPs_WaistCircumferenceCM_Lbl, javax.swing.GroupLayout.PREFERRED_SIZE, 47, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addComponent(VPs_BreastCircumferenceCM_Lbl, javax.swing.GroupLayout.PREFERRED_SIZE, 47, javax.swing.GroupLayout.PREFERRED_SIZE))
            .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
    );
    VPs_DataPanel_2Layout.setVerticalGroup(
        VPs_DataPanel_2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
        .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, VPs_DataPanel_2Layout.createSequentialGroup()
            .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
            .addGroup(VPs_DataPanel_2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                .addComponent(VPs_WaistCircumference_Label, javax.swing.GroupLayout.PREFERRED_SIZE, 35, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addComponent(VPs_WaistCercunference_Field, javax.swing.GroupLayout.PREFERRED_SIZE, 30, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addComponent(VPs_WaistCircumferenceCM_Lbl, javax.swing.GroupLayout.PREFERRED_SIZE, 36, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addComponent(VPs_WieghtCM_Lbl, javax.swing.GroupLayout.PREFERRED_SIZE, 36, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addComponent(VPs_Wieght_Field, javax.swing.GroupLayout.PREFERRED_SIZE, 30, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addComponent(VPs_Wieght_Label, javax.swing.GroupLayout.PREFERRED_SIZE, 35, javax.swing.GroupLayout.PREFERRED_SIZE))
            .addGroup(VPs_DataPanel_2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                .addGroup(VPs_DataPanel_2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(VPs_DataPanel_2Layout.createSequentialGroup()
                        .addGap(10, 10, 10)
                        .addGroup(VPs_DataPanel_2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                            .addComponent(VPs_HipCircumference_Field, javax.swing.GroupLayout.PREFERRED_SIZE, 30, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(VPs_HipCircumferenceCM_Lbl, javax.swing.GroupLayout.PREFERRED_SIZE, 36, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(VPs_Height_Field, javax.swing.GroupLayout.PREFERRED_SIZE, 30, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(VPs_Height_Label, javax.swing.GroupLayout.PREFERRED_SIZE, 35, javax.swing.GroupLayout.PREFERRED_SIZE)))
                    .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, VPs_DataPanel_2Layout.createSequentialGroup()
                        .addGap(2, 2, 2)
                        .addComponent(VPs_HipCircumference_Label, javax.swing.GroupLayout.PREFERRED_SIZE, 43, javax.swing.GroupLayout.PREFERRED_SIZE)))
                .addGroup(VPs_DataPanel_2Layout.createSequentialGroup()
                    .addGap(18, 18, 18)
                    .addComponent(VPs_HeightCM_Lbl, javax.swing.GroupLayout.PREFERRED_SIZE, 36, javax.swing.GroupLayout.PREFERRED_SIZE)))
            .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
            .addGroup(VPs_DataPanel_2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                .addComponent(VPs_WaistHipRatio_Field, javax.swing.GroupLayout.PREFERRED_SIZE, 30, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addComponent(VPs_WaistHipRatio_Label, javax.swing.GroupLayout.PREFERRED_SIZE, 35, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addComponent(VPs_BMI_UnilLabel, javax.swing.GroupLayout.PREFERRED_SIZE, 35, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addComponent(VPs_BMI_Field, javax.swing.GroupLayout.PREFERRED_SIZE, 30, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addComponent(VPs_BMI_Label, javax.swing.GroupLayout.PREFERRED_SIZE, 35, javax.swing.GroupLayout.PREFERRED_SIZE))
            .addGap(10, 10, 10)
            .addGroup(VPs_DataPanel_2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                .addComponent(VPs_SkinFold_Field, javax.swing.GroupLayout.PREFERRED_SIZE, 30, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addComponent(VPs_SkinFold_Label, javax.swing.GroupLayout.PREFERRED_SIZE, 35, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addComponent(VPs_SkinFoldCM_Lbl, javax.swing.GroupLayout.PREFERRED_SIZE, 36, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addComponent(VPs_BreastCircumference_Label, javax.swing.GroupLayout.PREFERRED_SIZE, 35, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addComponent(VPs_BreastCircumference_Field, javax.swing.GroupLayout.PREFERRED_SIZE, 30, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addComponent(VPs_BreastCircumferenceCM_Lbl, javax.swing.GroupLayout.PREFERRED_SIZE, 36, javax.swing.GroupLayout.PREFERRED_SIZE))
            .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
    );

    VPs_DataPanel_3.setBackground(new java.awt.Color(153, 51, 255));
    VPs_DataPanel_3.setBorder(javax.swing.BorderFactory.createEtchedBorder());

    VPs_Maedication_Label.setFont(new java.awt.Font("SansSerif", 1, 18)); // NOI18N
    VPs_Maedication_Label.setForeground(new java.awt.Color(255, 255, 255));
    VPs_Maedication_Label.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
    VPs_Maedication_Label.setText("Medication");

    VPs_Chronic_Label.setFont(new java.awt.Font("SansSerif", 1, 18)); // NOI18N
    VPs_Chronic_Label.setForeground(new java.awt.Color(255, 255, 255));
    VPs_Chronic_Label.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
    VPs_Chronic_Label.setText("Chronic Desease");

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
    VPs_MedicationTable.setShowGrid(true);
    JTableHeader MedicationTable_header = VPs_MedicationTable.getTableHeader();
    MedicationTable_header.setFont(new java.awt.Font("SansSerif", 1, 15));

    VPs_MedicationTable.setFont(new java.awt.Font("SansSerif", 1, 15));
    VPs_MedicationTable.setSelectionMode(0);
    VPs_MedicationTable.setRowHeight(35);
    ListSelectionModel MedicationTable_cellSelectionModel = VPs_MedicationTable.getSelectionModel();
    MedicationTable_cellSelectionModel.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);

    //QV_tableModel.setFont( "Serif", Font.BOLD, 15));
    VPs_MedicationTable.setModel(MedicationTableModel);
    VPs_MedicationTable_ScrollPane.setViewportView(VPs_MedicationTable);
    //MedicationTable.setAutoResizeMode(JTable.AUTO_RESIZE_OFF);

    VPs_MedicationTable.setDefaultRenderer(Object.class, new WidthRenderer());
    //MedicationTable.setComponentOrientation(ComponentOrientation.RIGHT_TO_LEFT);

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
    VPs_ChronicDeseaseTable.setShowGrid(true);
    JTableHeader ChronicDeseaseTable_header = VPs_ChronicDeseaseTable.getTableHeader();
    ChronicDeseaseTable_header.setFont(new java.awt.Font("SansSerif", 1, 15));

    VPs_ChronicDeseaseTable.setFont(new java.awt.Font("SansSerif", 1, 15));
    VPs_ChronicDeseaseTable.setSelectionMode(0);
    VPs_ChronicDeseaseTable.setRowHeight(35);
    ListSelectionModel ChronicDeseaseTable_cellSelectionModel = VPs_ChronicDeseaseTable.getSelectionModel();
    ChronicDeseaseTable_cellSelectionModel.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);

    //QV_tableModel.setFont( "Serif", Font.BOLD, 15));
    VPs_ChronicDeseaseTable.setModel(ChronicDeseaseTableModel);
    VPs_ChronicDeseaseTable_ScrollPane.setViewportView(VPs_ChronicDeseaseTable);
    //ChronicDeseaseTable.setAutoResizeMode(JTable.AUTO_RESIZE_OFF);

    VPs_ChronicDeseaseTable.setDefaultRenderer(Object.class, new WidthRenderer());
    //MedicationTable.setComponentOrientation(ComponentOrientation.RIGHT_TO_LEFT);

    javax.swing.GroupLayout VPs_DataPanel_3Layout = new javax.swing.GroupLayout(VPs_DataPanel_3);
    VPs_DataPanel_3.setLayout(VPs_DataPanel_3Layout);
    VPs_DataPanel_3Layout.setHorizontalGroup(
        VPs_DataPanel_3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
        .addGroup(VPs_DataPanel_3Layout.createSequentialGroup()
            .addContainerGap(77, Short.MAX_VALUE)
            .addGroup(VPs_DataPanel_3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                .addComponent(VPs_MedicationTable_ScrollPane, javax.swing.GroupLayout.DEFAULT_SIZE, 400, Short.MAX_VALUE)
                .addComponent(VPs_Maedication_Label, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
            .addGap(40, 40, 40)
            .addGroup(VPs_DataPanel_3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                .addComponent(VPs_ChronicDeseaseTable_ScrollPane, javax.swing.GroupLayout.DEFAULT_SIZE, 400, Short.MAX_VALUE)
                .addComponent(VPs_Chronic_Label, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
            .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
    );
    VPs_DataPanel_3Layout.setVerticalGroup(
        VPs_DataPanel_3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
        .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, VPs_DataPanel_3Layout.createSequentialGroup()
            .addContainerGap(21, Short.MAX_VALUE)
            .addGroup(VPs_DataPanel_3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                .addComponent(VPs_Maedication_Label, javax.swing.GroupLayout.PREFERRED_SIZE, 35, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addComponent(VPs_Chronic_Label, javax.swing.GroupLayout.PREFERRED_SIZE, 35, javax.swing.GroupLayout.PREFERRED_SIZE))
            .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
            .addGroup(VPs_DataPanel_3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                .addComponent(VPs_MedicationTable_ScrollPane, javax.swing.GroupLayout.DEFAULT_SIZE, 120, Short.MAX_VALUE)
                .addComponent(VPs_ChronicDeseaseTable_ScrollPane, javax.swing.GroupLayout.PREFERRED_SIZE, 0, Short.MAX_VALUE))
            .addContainerGap(21, Short.MAX_VALUE))
    );

    VPs_DataPanel_4.setBackground(new java.awt.Color(255, 204, 204));
    VPs_DataPanel_4.setBorder(javax.swing.BorderFactory.createEtchedBorder());

    VPs_Comments_Label.setFont(new java.awt.Font("SansSerif", 1, 22)); // NOI18N
    VPs_Comments_Label.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
    VPs_Comments_Label.setText("Other Comments");

    VPs_Comments_TextArea.setEditable(false);
    VPs_Comments_TextArea.setColumns(20);
    VPs_Comments_TextArea.setFont(new java.awt.Font("SansSerif", 1, 14)); // NOI18N
    VPs_Comments_TextArea.setLineWrap(true);
    VPs_Comments_TextArea.setRows(5);
    VPs_Comments_TextArea_ScrollPane.setViewportView(VPs_Comments_TextArea);
    //Save_Opers_Notes_TextArea.setComponentOrientation(ComponentOrientation.RIGHT_TO_LEFT);

    javax.swing.GroupLayout VPs_DataPanel_4Layout = new javax.swing.GroupLayout(VPs_DataPanel_4);
    VPs_DataPanel_4.setLayout(VPs_DataPanel_4Layout);
    VPs_DataPanel_4Layout.setHorizontalGroup(
        VPs_DataPanel_4Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
        .addGroup(VPs_DataPanel_4Layout.createSequentialGroup()
            .addContainerGap(24, Short.MAX_VALUE)
            .addComponent(VPs_Comments_Label, javax.swing.GroupLayout.PREFERRED_SIZE, 214, javax.swing.GroupLayout.PREFERRED_SIZE)
            .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
            .addComponent(VPs_Comments_TextArea_ScrollPane, javax.swing.GroupLayout.PREFERRED_SIZE, 581, javax.swing.GroupLayout.PREFERRED_SIZE)
            .addContainerGap(108, Short.MAX_VALUE))
    );
    VPs_DataPanel_4Layout.setVerticalGroup(
        VPs_DataPanel_4Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
        .addGroup(VPs_DataPanel_4Layout.createSequentialGroup()
            .addContainerGap(21, Short.MAX_VALUE)
            .addComponent(VPs_Comments_TextArea_ScrollPane, javax.swing.GroupLayout.PREFERRED_SIZE, 59, javax.swing.GroupLayout.PREFERRED_SIZE)
            .addContainerGap(22, Short.MAX_VALUE))
        .addGroup(VPs_DataPanel_4Layout.createSequentialGroup()
            .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
            .addComponent(VPs_Comments_Label)
            .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
    );

    javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
    getContentPane().setLayout(layout);
    layout.setHorizontalGroup(
        layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
        .addGroup(layout.createSequentialGroup()
            .addContainerGap()
            .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                .addComponent(VPs_ToolBar, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addGroup(layout.createSequentialGroup()
                    .addComponent(VPs_TablePanel, javax.swing.GroupLayout.PREFERRED_SIZE, 409, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addGap(10, 10, 10)
                    .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                        .addComponent(VPs_DataPanel_1, javax.swing.GroupLayout.Alignment.LEADING, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                        .addComponent(VPs_DataPanel_2, javax.swing.GroupLayout.Alignment.LEADING, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                        .addComponent(VPs_DataPanel_3, javax.swing.GroupLayout.Alignment.LEADING, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                        .addComponent(VPs_DataPanel_4, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))))
            .addContainerGap())
    );
    layout.setVerticalGroup(
        layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
        .addGroup(layout.createSequentialGroup()
            .addContainerGap()
            .addComponent(VPs_ToolBar, javax.swing.GroupLayout.PREFERRED_SIZE, 63, javax.swing.GroupLayout.PREFERRED_SIZE)
            .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
            .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                .addGroup(layout.createSequentialGroup()
                    .addComponent(VPs_DataPanel_1, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                    .addComponent(VPs_DataPanel_2, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                    .addComponent(VPs_DataPanel_3, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                    .addComponent(VPs_DataPanel_4, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
                .addGroup(layout.createSequentialGroup()
                    .addComponent(VPs_TablePanel, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addGap(18, 18, 18)))
            .addContainerGap())
    );

    pack();
    }// </editor-fold>//GEN-END:initComponents

    private void VPs_newBtActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_VPs_newBtActionPerformed
        NewVisit_Frame NewVisit_frame = new NewVisit_Frame(VPs_patientID);
        NewVisit_frame.setVisible(true);
    }//GEN-LAST:event_VPs_newBtActionPerformed
           
    private void VPs_exitBtActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_VPs_exitBtActionPerformed
        
        this.dispose();
    }//GEN-LAST:event_VPs_exitBtActionPerformed

    private void VPs_editBtActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_VPs_editBtActionPerformed
        if(!VPs_Patients_table.getSelectionModel().isSelectionEmpty())
        {
            int visit_id = Integer.parseInt(VPs_Patients_table.getValueAt(VPs_Patients_table.getSelectedRow(), 0).toString().trim());
            EditVisit_Frame EditVisit_frame = new EditVisit_Frame(VPs_patientID,visit_id);
            EditVisit_frame.setVisible(true);
        }
        else
        new Show_Message_Dialog(this ," Please Select the Visit you want to Edit ") .setVisible(true);
        
    }//GEN-LAST:event_VPs_editBtActionPerformed

    private void VPs_deleteBtActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_VPs_deleteBtActionPerformed
        
        try
        {
            
            if(VPs_Patients_table.getSelectionModel().isSelectionEmpty())
            {
                new Show_Message_Dialog(this ," Please select the you want to delete ").setVisible(true);
            }
            else
            {
                if(new Show_Confirm_Dialog (this," Are you sure you want to delete the selected Visit ?","/Operations_Package/delete.png").getConfirmation())
                {
                    int Selected_Visit = Integer.parseInt( VPs_Patients_table.getValueAt( VPs_Patients_table.getSelectedRow(),0).toString().trim());
                    VPF_deleteConn = new DietDB_Connection().getConnection();
                    
                    
                    String sql1 = "DELETE FROM Visits WHERE ID = "+Selected_Visit +" and PatientID = "+VPs_patientID;
                    String sql2 = "DELETE FROM Patient_Medication WHERE VisitID = "+Selected_Visit+" and PatientID = "+VPs_patientID;
                    VPF_delete_stmt1 = VPF_deleteConn.createStatement();
                    VPF_delete_stmt2 = VPF_deleteConn.createStatement();
                    int delete1 = VPF_delete_stmt1.executeUpdate(sql1);
                    int delete2 = VPF_delete_stmt2.executeUpdate(sql2);
                    VPF_deleteConn.commit();
                    if(delete1 == 1 )
                    {
                        new Show_Message_Dialog(this ,"The Visit has been deleted").setVisible(true);
                        
                        get_Patient_All_Visits_Data(VPs_patientID);
                    }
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
                if (VPF_deleteConn != null) VPF_deleteConn.close();
                if (VPF_delete_stmt1 != null) VPF_delete_stmt1.close();
                if (VPF_delete_stmt2 != null) VPF_delete_stmt2.close();
            }
            catch(SQLException se)
            {}
        }
    }//GEN-LAST:event_VPs_deleteBtActionPerformed

    private void VPs_refreshBtActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_VPs_refreshBtActionPerformed
        VPs_Patients_table.clearSelection();
        VPs_Filter_Field.setText("");
        get_Patient_All_Visits_Data(VPs_patientID);
        ClearAllFields();
    }//GEN-LAST:event_VPs_refreshBtActionPerformed

    private void ClearAllFields()
    {
        VPs_PatientName_Field.setText("");
        VPs_Address_Field.setText("");
        VPs_mobile_Field.setText("");
        VPs_Age_Field.setText("");
        VPs_Diet_Field.setText("");
        VPs_Sex_Field.setText("");
        
        VPs_WaistCercunference_Field.setText("");
        VPs_BreastCircumference_Field.setText("");
        VPs_SkinFold_Field.setText("");
        VPs_HipCircumference_Field.setText("");
        VPs_Height_Field.setText("");
        VPs_Wieght_Field.setText("");
        VPs_BMI_Field.setText("");
        VPs_WaistHipRatio_Field.setText("");
        
        VPs_Comments_TextArea.setText("");
        
        if(VPs_MedicationTable != null)
        {
           MedicationTableModel.setRowCount(0);
        }
        
        if(VPs_ChronicDeseaseTable != null)
        {
            ChronicDeseaseTableModel.setRowCount(0);
        }  
    }
    
    private void get_Patient_All_Visits_Data(int Patient_Id)
    {
        Visits_tableModel.setRowCount(0);
        int selectedPatientID = Patient_Id;
        try
        {
            gPAVsData_Conn = new DietDB_Connection().getConnection();
            
            String queryOneTypeRS2 = ("select ID,VisitDate from Visits where PatientID = ? "); 
                            
            gPAVsData_Pstmt = gPAVsData_Conn.prepareStatement(queryOneTypeRS2,ResultSet.TYPE_SCROLL_INSENSITIVE, ResultSet.CONCUR_READ_ONLY);
                           
            gPAVsData_Pstmt.setInt(1,selectedPatientID);
                            
            gPAVsData_Rs = gPAVsData_Pstmt.executeQuery();
                                
            while(gPAVsData_Rs.next())
            {
                String [] pp = new String[2];
                pp[0] = gPAVsData_Rs.getInt(1)+"";
                pp[1] = gPAVsData_Rs.getObject(2).toString().substring(0, 10);
                
                Visits_tableModel.addRow(pp);
            }
        }
        catch(SQLException | ClassNotFoundException sqe)
        {
            new SQL_ErrorMessag_Dialog(View_Patients_Frame.this ,"SQL Error : "+ sqe,"/Operations_Package/delete.png").setVisible(true);
        }
        finally
        {
            try
            {
                if (gPAVsData_Conn != null) gPAVsData_Conn.close();
                if (gPAVsData_Rs != null) gPAVsData_Rs.close();
                if (gPAVsData_Pstmt != null) gPAVsData_Pstmt.close(); 
                 
            }
            catch(SQLException se)
            {}
        }
    }
    private void get_Patient_Visit_Data(int visit_id)
    {
        int VisitID = visit_id;
        String queryOneTypeRS ;
        
        try
        {
            gPVsData_Conn = new DietDB_Connection().getConnection();
            queryOneTypeRS 	= "SELECT * from Visits where ID = ? and PatientID = ?";
		
            gPVsData_Pstmt = gPVsData_Conn.prepareStatement(queryOneTypeRS,ResultSet.TYPE_SCROLL_INSENSITIVE, ResultSet.CONCUR_READ_ONLY);
            
            gPVsData_Pstmt.setInt(1,VisitID);
            gPVsData_Pstmt.setInt(2,VPs_patientID);
            
            gPVsData_Rs = gPVsData_Pstmt.executeQuery();
                
            while(gPVsData_Rs.next())
            {
                String VP_PName = gPVsData_Rs.getString(3);
                if(VP_PName.equals("NA"))
                    VP_PName = "";
                VPs_PatientName_Field.setText(VP_PName);
                
                String VP_PSex = gPVsData_Rs.getString(4);
                if(VP_PSex.equals("NA"))
                    VP_PSex = "";
                VPs_Sex_Field.setText(VP_PSex);
                
                int VP_PAge = gPVsData_Rs.getInt(5);
                if(VP_PAge == 0)
                    VPs_Age_Field.setText("");
                else 
                    VPs_Age_Field.setText(VP_PAge+"");
                
                String VP_PAddress = gPVsData_Rs.getString(6);
                if(VP_PAddress.equals("NA"))
                    VP_PAddress = "";
                VPs_Address_Field.setText(VP_PAddress);
                
                String VP_PMobile = gPVsData_Rs.getString(7);
                if(VP_PMobile.equals("NA"))
                    VP_PMobile = "";
                VPs_mobile_Field.setText(VP_PMobile);
                
                String VP_PDiet = gPVsData_Rs.getString(8);
                if(VP_PDiet.equals("NA"))
                    VP_PDiet = "";
                VPs_Diet_Field.setText(VP_PDiet);
                
                float VP_PWieght = gPVsData_Rs.getFloat(9);
                if(VP_PWieght == 0)
                    VPs_Wieght_Field.setText("");
                else 
                    VPs_Wieght_Field.setText(VP_PWieght+"");
                
                float VP_PHeight = gPVsData_Rs.getFloat(10);
                if(VP_PHeight == 0)
                    VPs_Height_Field.setText("");
                else 
                    VPs_Height_Field.setText(VP_PHeight+"");
                
                float VP_PBMI = gPVsData_Rs.getFloat(11);
                if(VP_PBMI == 0)
                    VPs_BMI_Field.setText("");
                else 
                    VPs_BMI_Field.setText(String.format("%.2f", VP_PBMI));
                    
                
                float VP_PWaistCercunference = gPVsData_Rs.getFloat(12);
                if(VP_PWaistCercunference == 0)
                    VPs_WaistCercunference_Field.setText("");
                else 
                    VPs_WaistCercunference_Field.setText(VP_PWaistCercunference+"");
                
                float VP_PHipCircumference = gPVsData_Rs.getFloat(13);
                if(VP_PHipCircumference == 0)
                    VPs_HipCircumference_Field.setText("");
                else 
                    VPs_HipCircumference_Field.setText(VP_PHipCircumference+"");
                
                float VP_PWaistHipRatio = gPVsData_Rs.getFloat(14);
                if(VP_PWaistHipRatio == 0.00)
                    VPs_WaistHipRatio_Field.setText("");
                else 
                    VPs_WaistHipRatio_Field.setText(String.format("%.2f", VP_PWaistHipRatio));
                
                float VP_PBreastCircumference = gPVsData_Rs.getFloat(15);
                if(VP_PBreastCircumference == 0)
                    VPs_BreastCircumference_Field.setText("");
                else 
                    VPs_BreastCircumference_Field.setText(VP_PBreastCircumference+"");
                
                float VP_PSkinFold = gPVsData_Rs.getFloat(16);
                if(VP_PSkinFold == 0)
                    VPs_SkinFold_Field.setText("");
                else 
                    VPs_SkinFold_Field.setText(VP_PSkinFold+"");
                
                String date = gPVsData_Rs.getString(17);
                
                String VP_Comments = gPVsData_Rs.getString(18);
                if(VP_Comments.equals("NA"))
                    VP_Comments = "";
                VPs_Comments_TextArea.setText(VP_Comments);
                
            }
                
            queryOneTypeRS = "SELECT MedicationName from Patient_Medication where PatientID = ? and VisitID = ? ";
		
            gPVsData_Pstmt_Medication = gPVsData_Conn.prepareStatement(queryOneTypeRS,ResultSet.TYPE_SCROLL_INSENSITIVE, ResultSet.CONCUR_READ_ONLY);
            
            gPVsData_Pstmt_Medication.setInt(1,VPs_patientID);
            gPVsData_Pstmt_Medication.setInt(2,VisitID);
			
            gPVsData_Rs_Medication = gPVsData_Pstmt_Medication.executeQuery();
            MedicationTableModel.setRowCount(0);
            while(gPVsData_Rs_Medication.next())
            {
                String [] Medications = new String[1];
                Medications[0] = gPVsData_Rs_Medication.getString(1);
                MedicationTableModel.addRow(Medications);
                   
            }
            String queryOneTypeRS_3 = ("select ChronicName from Patient_Chronic where PatientID = ?");
            
            gPVsData_Pstmt_Chronic = gPVsData_Conn.prepareStatement(queryOneTypeRS_3,ResultSet.TYPE_SCROLL_INSENSITIVE, ResultSet.CONCUR_READ_ONLY);
                                
            gPVsData_Pstmt_Chronic.setInt(1,VPs_patientID);
                                
            gPVsData_Rs_Chronic = gPVsData_Pstmt_Chronic.executeQuery();
            
            
            ChronicDeseaseTableModel.setRowCount(0);
            String [] bb = new String[1];
            
            while(gPVsData_Rs_Chronic.next())
            {
                bb[0] = gPVsData_Rs_Chronic.getString(1);
                ChronicDeseaseTableModel.addRow(bb);                 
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
                if (gPVsData_Conn != null) gPVsData_Conn.close();
                if (gPVsData_Rs != null) gPVsData_Rs.close();
                if (gPVsData_Pstmt != null) gPVsData_Pstmt.close();   
                if (gPVsData_Pstmt_Medication != null) gPVsData_Pstmt_Medication.close();
                if (gPVsData_Rs_Medication != null) gPVsData_Rs_Medication.close();   
                if (gPVsData_Pstmt_Chronic != null) gPVsData_Pstmt_Chronic.close();
                if (gPVsData_Rs_Chronic != null) gPVsData_Rs_Chronic.close();   
            }
            catch(SQLException se)
            {}
        }
    }
    
    private Connection gPVsData_Conn,gPAVsData_Conn,VPF_deleteConn;             
    private PreparedStatement gPVsData_Pstmt,gPAVsData_Pstmt,gPVsData_Pstmt_Chronic,gPVsData_Pstmt_Medication;
    private Statement VPF_delete_stmt1,VPF_delete_stmt2;
    private ResultSet gPVsData_Rs,gPAVsData_Rs,gPVsData_Rs_Chronic,gPVsData_Rs_Medication ;
    private DefaultTableModel Visits_tableModel,MedicationTableModel,ChronicDeseaseTableModel;
    private TableRowSorter<TableModel> VPs_rowSorter;
    private final int VPs_patientID;
    
    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JTextField VPs_Address_Field;
    private javax.swing.JLabel VPs_Address_Label;
    private javax.swing.JTextField VPs_Age_Field;
    private javax.swing.JLabel VPs_Age_Label;
    private javax.swing.JTextField VPs_BMI_Field;
    private javax.swing.JLabel VPs_BMI_Label;
    private javax.swing.JLabel VPs_BMI_UnilLabel;
    private javax.swing.JLabel VPs_BreastCircumferenceCM_Lbl;
    private javax.swing.JTextField VPs_BreastCircumference_Field;
    private javax.swing.JLabel VPs_BreastCircumference_Label;
    private javax.swing.JTable VPs_ChronicDeseaseTable;
    private javax.swing.JScrollPane VPs_ChronicDeseaseTable_ScrollPane;
    private javax.swing.JLabel VPs_Chronic_Label;
    private javax.swing.JLabel VPs_Comments_Label;
    private javax.swing.JTextArea VPs_Comments_TextArea;
    private javax.swing.JScrollPane VPs_Comments_TextArea_ScrollPane;
    private javax.swing.JPanel VPs_DataPanel_1;
    private javax.swing.JPanel VPs_DataPanel_2;
    private javax.swing.JPanel VPs_DataPanel_3;
    private javax.swing.JPanel VPs_DataPanel_4;
    private javax.swing.JTextField VPs_Diet_Field;
    private javax.swing.JLabel VPs_Diet_Label;
    private javax.swing.JTextField VPs_Filter_Field;
    private javax.swing.JLabel VPs_Filter_Lbl;
    private javax.swing.JLabel VPs_HeightCM_Lbl;
    private javax.swing.JTextField VPs_Height_Field;
    private javax.swing.JLabel VPs_Height_Label;
    private javax.swing.JLabel VPs_HipCircumferenceCM_Lbl;
    private javax.swing.JTextField VPs_HipCircumference_Field;
    private javax.swing.JLabel VPs_HipCircumference_Label;
    private javax.swing.JLabel VPs_Maedication_Label;
    private javax.swing.JTable VPs_MedicationTable;
    private javax.swing.JScrollPane VPs_MedicationTable_ScrollPane;
    private javax.swing.JLabel VPs_Mobile_Label;
    private javax.swing.JTextField VPs_PatientName_Field;
    private javax.swing.JLabel VPs_PatientName_Label;
    private javax.swing.JTable VPs_Patients_table;
    private javax.swing.JScrollPane VPs_Patients_table_ScrollPane;
    private javax.swing.JTextField VPs_Sex_Field;
    private javax.swing.JLabel VPs_Sex_Lbl;
    private javax.swing.JLabel VPs_SkinFoldCM_Lbl;
    private javax.swing.JTextField VPs_SkinFold_Field;
    private javax.swing.JLabel VPs_SkinFold_Label;
    private javax.swing.JPanel VPs_TablePanel;
    private javax.swing.JToolBar VPs_ToolBar;
    private javax.swing.JTextField VPs_WaistCercunference_Field;
    private javax.swing.JLabel VPs_WaistCircumferenceCM_Lbl;
    private javax.swing.JLabel VPs_WaistCircumference_Label;
    private javax.swing.JTextField VPs_WaistHipRatio_Field;
    private javax.swing.JLabel VPs_WaistHipRatio_Label;
    private javax.swing.JLabel VPs_WieghtCM_Lbl;
    private javax.swing.JTextField VPs_Wieght_Field;
    private javax.swing.JLabel VPs_Wieght_Label;
    private javax.swing.JLabel VPs_Year_Label;
    private javax.swing.JButton VPs_deleteBt;
    private javax.swing.JButton VPs_editBt;
    private javax.swing.JButton VPs_exitBt;
    private javax.swing.JTextField VPs_mobile_Field;
    private javax.swing.JButton VPs_newBt;
    private javax.swing.JButton VPs_refreshBt;
    // End of variables declaration//GEN-END:variables
}
