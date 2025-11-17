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
import javax.swing.RowFilter;
import javax.swing.event.DocumentEvent;
import javax.swing.event.DocumentListener;
import javax.swing.table.DefaultTableModel;
import javax.swing.table.JTableHeader;
import javax.swing.table.TableModel;
import javax.swing.table.TableRowSorter;
import org.apache.poi.hssf.usermodel.HSSFWorkbook;
import org.apache.poi.ss.usermodel.Cell;
import org.apache.poi.ss.usermodel.Row;
/**
 *
 * @author Mos3b
 */
public class View_All_Patients_Frame extends javax.swing.JFrame {

    /**
     * Creates new form QEmpD_InternalFrame
     */
    public View_All_Patients_Frame() {
        initComponents();
        
        getAllPatients();
	
        JTableHeader Oper_Rep_table_header = VAPs_PatientNames_table.getTableHeader();
        Oper_Rep_table_header.setFont(new java.awt.Font("SansSerif", 1, 15));
		
        VAPs_PatientNames_table.setFont(new java.awt.Font("SansSerif", 1, 15));
        
        VAPs_PatientNames_table.setSelectionMode(0);
        VAPs_PatientNames_table.setRowHeight(30);
       
        
        ViewAllPatients_rowSorter = new TableRowSorter<>(VAPs_PatientNames_table.getModel());
        VAPs_PatientNames_table.setRowSorter(ViewAllPatients_rowSorter);
        VAPs_Filter_Field.getDocument().addDocumentListener(new DocumentListener()
        {
            @Override
            public void insertUpdate(DocumentEvent e) 
            {
                String text = VAPs_Filter_Field.getText();

                if (text.trim().length() == 0) 
                {
                    ViewAllPatients_rowSorter.setRowFilter(null);
                    
                    VAPs_PatientNames_table.clearSelection();
                } 
                else 
                {
                    ViewAllPatients_rowSorter.setRowFilter(RowFilter.regexFilter("(?i)" + text,1));
                    
                    VAPs_PatientNames_table.clearSelection();
                }
            }

            @Override
            public void removeUpdate(DocumentEvent e) 
            {
                String text = VAPs_Filter_Field.getText();

                if (text.trim().length() == 0) 
                {
                    ViewAllPatients_rowSorter.setRowFilter(null);
                    
                    VAPs_PatientNames_table.clearSelection();
                } 
                else 
                {
                    ViewAllPatients_rowSorter.setRowFilter(RowFilter.regexFilter("(?i)" + text,1));
                    
                    VAPs_PatientNames_table.clearSelection();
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

        VAPs_ToolBar = new javax.swing.JToolBar();
        VAPs_refreshBt2 = new javax.swing.JButton();
        VAPs_refreshBt1 = new javax.swing.JButton();
        VAPs_deleteBt = new javax.swing.JButton();
        VAP2_exitBt = new javax.swing.JButton();
        VAPs_PatientNamesTablePanel = new javax.swing.JPanel();
        VAPs_PatientNames_table_ScrollPane = new javax.swing.JScrollPane();
        VAPs_PatientNames_table = new javax.swing.JTable();
        VAPs_Filter_Field = new javax.swing.JTextField();
        VAPs_Filter_Lbl = new javax.swing.JLabel();

        setDefaultCloseOperation(javax.swing.WindowConstants.DISPOSE_ON_CLOSE);
        setTitle("View All Patients");
        setLocation(new java.awt.Point(300, 50));

        VAPs_ToolBar.setBorder(javax.swing.BorderFactory.createEtchedBorder());
        VAPs_ToolBar.setRollover(true);
        //QV_ToolBar.setComponentOrientation(ComponentOrientation.RIGHT_TO_LEFT);

        VAPs_refreshBt2.setIcon(new javax.swing.ImageIcon(getClass().getResource("/Diet_System_Package/list (3).png"))); // NOI18N
        VAPs_refreshBt2.setText("View Patient");
        VAPs_refreshBt2.setToolTipText("View Patient Details");
        VAPs_refreshBt2.setBorder(javax.swing.BorderFactory.createBevelBorder(javax.swing.border.BevelBorder.RAISED));
        VAPs_refreshBt2.setFocusable(false);
        VAPs_refreshBt2.setHorizontalTextPosition(javax.swing.SwingConstants.CENTER);
        VAPs_refreshBt2.setMaximumSize(new java.awt.Dimension(120, 60));
        VAPs_refreshBt2.setPreferredSize(new java.awt.Dimension(120, 50));
        VAPs_refreshBt2.setVerticalTextPosition(javax.swing.SwingConstants.BOTTOM);
        VAPs_refreshBt2.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                VAPs_refreshBt2ActionPerformed(evt);
            }
        });
        VAPs_ToolBar.add(VAPs_refreshBt2);

        VAPs_refreshBt1.setIcon(new javax.swing.ImageIcon(getClass().getResource("/Diet_System_Package/refresh.png"))); // NOI18N
        VAPs_refreshBt1.setText("Refresh");
        VAPs_refreshBt1.setToolTipText("Refresh the view");
        VAPs_refreshBt1.setBorder(javax.swing.BorderFactory.createBevelBorder(javax.swing.border.BevelBorder.RAISED));
        VAPs_refreshBt1.setFocusable(false);
        VAPs_refreshBt1.setHorizontalTextPosition(javax.swing.SwingConstants.CENTER);
        VAPs_refreshBt1.setMaximumSize(new java.awt.Dimension(80, 60));
        VAPs_refreshBt1.setPreferredSize(new java.awt.Dimension(70, 50));
        VAPs_refreshBt1.setVerticalTextPosition(javax.swing.SwingConstants.BOTTOM);
        VAPs_refreshBt1.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                VAPs_refreshBt1ActionPerformed(evt);
            }
        });
        VAPs_ToolBar.add(VAPs_refreshBt1);

        VAPs_deleteBt.setIcon(new javax.swing.ImageIcon(getClass().getResource("/Diet_System_Package/delete.png"))); // NOI18N
        VAPs_deleteBt.setText("Delete");
        VAPs_deleteBt.setToolTipText("Delete Patient Data");
        VAPs_deleteBt.setBorder(javax.swing.BorderFactory.createBevelBorder(javax.swing.border.BevelBorder.RAISED));
        VAPs_deleteBt.setFocusable(false);
        VAPs_deleteBt.setHorizontalTextPosition(javax.swing.SwingConstants.CENTER);
        VAPs_deleteBt.setMaximumSize(new java.awt.Dimension(80, 60));
        VAPs_deleteBt.setPreferredSize(new java.awt.Dimension(70, 50));
        VAPs_deleteBt.setVerticalTextPosition(javax.swing.SwingConstants.BOTTOM);
        VAPs_deleteBt.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                VAPs_deleteBtActionPerformed(evt);
            }
        });
        VAPs_ToolBar.add(VAPs_deleteBt);

        VAP2_exitBt.setIcon(new javax.swing.ImageIcon(getClass().getResource("/Diet_System_Package/exit.png"))); // NOI18N
        VAP2_exitBt.setText("  Exit  ");
        VAP2_exitBt.setToolTipText("Exit");
        VAP2_exitBt.setBorder(javax.swing.BorderFactory.createBevelBorder(javax.swing.border.BevelBorder.RAISED));
        VAP2_exitBt.setFocusable(false);
        VAP2_exitBt.setHorizontalTextPosition(javax.swing.SwingConstants.CENTER);
        VAP2_exitBt.setMaximumSize(new java.awt.Dimension(80, 60));
        VAP2_exitBt.setPreferredSize(new java.awt.Dimension(70, 50));
        VAP2_exitBt.setVerticalTextPosition(javax.swing.SwingConstants.BOTTOM);
        VAP2_exitBt.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                VAP2_exitBtActionPerformed(evt);
            }
        });
        VAPs_ToolBar.add(VAP2_exitBt);

        VAPs_PatientNamesTablePanel.setBorder(javax.swing.BorderFactory.createEtchedBorder());

        VAPs_PatientNames_table_ScrollPane.setVerticalScrollBarPolicy(javax.swing.ScrollPaneConstants.VERTICAL_SCROLLBAR_ALWAYS);
        //Oper_Rep_Table_ScrollPane.setComponentOrientation(ComponentOrientation.RIGHT_TO_LEFT);

        PatientNames_tableModel = new javax.swing.table.DefaultTableModel(
            new Object [][]
            {},
            new String []
            {
                "Pateint ID","Patient Name"
            }

        )
        {public boolean isCellEditable(int row, int column){return false;}}
        ;
        VAPs_PatientNames_table.setShowGrid(true);
        //QV_tableModel.setFont( "Serif", Font.BOLD, 15));
    VAPs_PatientNames_table.setModel(PatientNames_tableModel);

    JTableHeader PatientNames_table_header = VAPs_PatientNames_table.getTableHeader();
    PatientNames_table_header.setFont(new java.awt.Font("SansSerif", 1, 15));

    //
    /*
    VAPs_PatientNames_table.setBackground(new java.awt.Color(102, 255, 255));
    VAPs_PatientNames_table.setModel(new javax.swing.table.DefaultTableModel(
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
    VAPs_PatientNames_table.setAutoResizeMode(javax.swing.JTable.AUTO_RESIZE_ALL_COLUMNS);
    VAPs_PatientNames_table_ScrollPane.setViewportView(VAPs_PatientNames_table);
    //PatientNames_table.setAutoResizeMode(JTable.AUTO_RESIZE_OFF);

    VAPs_PatientNames_table.setDefaultRenderer(Object.class, new WidthRenderer());
    //PatientNames_table.setComponentOrientation(ComponentOrientation.LEFT_TO_RIGHT);

    VAPs_Filter_Field.setFont(new java.awt.Font("SansSerif", 1, 18)); // NOI18N
    VAPs_Filter_Field.setHorizontalAlignment(javax.swing.JTextField.LEFT);

    VAPs_Filter_Lbl.setFont(new java.awt.Font("SansSerif", 1, 20)); // NOI18N
    VAPs_Filter_Lbl.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
    VAPs_Filter_Lbl.setText("Filter:");

    javax.swing.GroupLayout VAPs_PatientNamesTablePanelLayout = new javax.swing.GroupLayout(VAPs_PatientNamesTablePanel);
    VAPs_PatientNamesTablePanel.setLayout(VAPs_PatientNamesTablePanelLayout);
    VAPs_PatientNamesTablePanelLayout.setHorizontalGroup(
        VAPs_PatientNamesTablePanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
        .addComponent(VAPs_PatientNames_table_ScrollPane, javax.swing.GroupLayout.DEFAULT_SIZE, 635, Short.MAX_VALUE)
        .addGroup(VAPs_PatientNamesTablePanelLayout.createSequentialGroup()
            .addGap(15, 15, 15)
            .addComponent(VAPs_Filter_Lbl)
            .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
            .addComponent(VAPs_Filter_Field))
    );
    VAPs_PatientNamesTablePanelLayout.setVerticalGroup(
        VAPs_PatientNamesTablePanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
        .addGroup(VAPs_PatientNamesTablePanelLayout.createSequentialGroup()
            .addContainerGap()
            .addComponent(VAPs_PatientNames_table_ScrollPane, javax.swing.GroupLayout.DEFAULT_SIZE, 546, Short.MAX_VALUE)
            .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
            .addGroup(VAPs_PatientNamesTablePanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                .addComponent(VAPs_Filter_Field, javax.swing.GroupLayout.PREFERRED_SIZE, 35, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addComponent(VAPs_Filter_Lbl, javax.swing.GroupLayout.PREFERRED_SIZE, 30, javax.swing.GroupLayout.PREFERRED_SIZE))
            .addContainerGap())
    );

    javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
    getContentPane().setLayout(layout);
    layout.setHorizontalGroup(
        layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
        .addGroup(layout.createSequentialGroup()
            .addGap(16, 16, 16)
            .addComponent(VAPs_PatientNamesTablePanel, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
            .addContainerGap())
        .addGroup(layout.createSequentialGroup()
            .addContainerGap()
            .addComponent(VAPs_ToolBar, javax.swing.GroupLayout.DEFAULT_SIZE, 637, Short.MAX_VALUE)
            .addGap(18, 18, 18))
    );
    layout.setVerticalGroup(
        layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
        .addGroup(layout.createSequentialGroup()
            .addGap(34, 34, 34)
            .addComponent(VAPs_ToolBar, javax.swing.GroupLayout.PREFERRED_SIZE, 62, javax.swing.GroupLayout.PREFERRED_SIZE)
            .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
            .addComponent(VAPs_PatientNamesTablePanel, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
            .addContainerGap())
    );

    pack();
    }// </editor-fold>//GEN-END:initComponents
           
    private void VAP2_exitBtActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_VAP2_exitBtActionPerformed
        
        this.dispose();
    }//GEN-LAST:event_VAP2_exitBtActionPerformed

    private void VAPs_deleteBtActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_VAPs_deleteBtActionPerformed

        try
        {
            if(VAPs_PatientNames_table.getSelectionModel().isSelectionEmpty())
            {
                new Show_Message_Dialog(this ,"Please select the Patient you want to delete").setVisible(true);
            }
            else
            {
                if(new Show_Confirm_Dialog (this," Are you sure you want to delete the selected Patient ? ","/Operations_Package/delete.png").getConfirmation())
                {
                    int ww = Integer.parseInt( VAPs_PatientNames_table.getValueAt( VAPs_PatientNames_table.getSelectedRow(),0).toString().trim());
                    ViewAllPs_Conn = new DietDB_Connection().getConnection();
                    
                    String sql1 = "DELETE FROM Patients WHERE ID = "+ww;
                    VAPs_delete_stmt1 = ViewAllPs_Conn.createStatement();
                    String sql2 = "DELETE FROM Patient_Chronic WHERE PatientID = "+ww;
                    VAPs_delete_stmt2 = ViewAllPs_Conn.createStatement();
                    String sql3 = "DELETE FROM Patient_Medication WHERE PatientID = "+ww;
                    VAPs_delete_stmt3 = ViewAllPs_Conn.createStatement();
                    String sql4 = "DELETE FROM Visits WHERE PatientID = "+ww;
                    VAPs_delete_stmt4 = ViewAllPs_Conn.createStatement();
                    
                    int delete1 = VAPs_delete_stmt1.executeUpdate(sql1);
                    int delete2 = VAPs_delete_stmt1.executeUpdate(sql2);
                    int delete3 = VAPs_delete_stmt1.executeUpdate(sql3);
                    int delete4 = VAPs_delete_stmt1.executeUpdate(sql4);
                    ViewAllPs_Conn.commit();
                    if(delete1 >= 1)
                    {
                        new Show_Message_Dialog(this ,"The selected Patient has been deleted").setVisible(true);
                        PatientNames_tableModel.setRowCount(0);
                        getAllPatients();
                        VAPs_Filter_Field.setText(VAPs_Filter_Field.getText());
                    }
                }
            }
        }
        catch(SQLException | ClassNotFoundException sqe)
        {
            new SQL_ErrorMessag_Dialog(this ,"SQL Error : "+ sqe,"/Operations_Package/delete.png").setVisible(true);
        }
        finally
        {
            try
            {
                if (ViewAllPs_Conn != null) ViewAllPs_Conn.close();
                if (VAPs_delete_stmt1 != null) VAPs_delete_stmt1.close();
                if (VAPs_delete_stmt2 != null) VAPs_delete_stmt2.close();
            }
            catch(SQLException se)
            {}
        }
    }//GEN-LAST:event_VAPs_deleteBtActionPerformed

    private void VAPs_refreshBt1ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_VAPs_refreshBt1ActionPerformed
       VAPs_PatientNames_table.clearSelection();
        VAPs_Filter_Field.setText("");
        getAllPatients();
        
    }//GEN-LAST:event_VAPs_refreshBt1ActionPerformed

    private void VAPs_refreshBt2ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_VAPs_refreshBt2ActionPerformed
        if(VAPs_PatientNames_table.getSelectionModel().isSelectionEmpty())
        {
            new Show_Message_Dialog(this ,"Please select a Patient to View his Details").setVisible(true);
        }
        else
        {
            View_Patients_Frame View_Patients_frame = new View_Patients_Frame
                (Integer.parseInt(VAPs_PatientNames_table.getValueAt(VAPs_PatientNames_table.getSelectedRow(),0).toString().trim()));
            View_Patients_frame.setVisible(true);
        }
    }//GEN-LAST:event_VAPs_refreshBt2ActionPerformed

    private void getAllPatients()
    {
        String queryOneTypeRS ;
        
        PatientNames_tableModel.setRowCount(0);
        try
        {
            ViewAllPs_Conn = new DietDB_Connection().getConnection();
            
            queryOneTypeRS = "SELECT ID,PatientName from Patients order by ID";
		
            getAllPatients_stmt = ViewAllPs_Conn.prepareStatement(queryOneTypeRS,ResultSet.TYPE_SCROLL_INSENSITIVE, ResultSet.CONCUR_READ_ONLY);
            
            getAllPatients_Rs = getAllPatients_stmt.executeQuery();
                
            while(getAllPatients_Rs.next())
            {
                String [] myrow = new String[2];
                myrow[0] = getAllPatients_Rs.getInt(1)+"";
                myrow[1] = getAllPatients_Rs.getString(2);
                    
                PatientNames_tableModel.addRow(myrow);
            }
        }
        catch(SQLException | ClassNotFoundException sqe)
        {
            new SQL_ErrorMessag_Dialog(this ,"SQL Error : "+ sqe,"/Operations_Package/delete.png").setVisible(true);
            
        }
        finally
        {
            try
            {
                if (ViewAllPs_Conn != null) ViewAllPs_Conn.close();
                if (getAllPatients_Rs != null) getAllPatients_Rs.close();
                if (getAllPatients_stmt != null) getAllPatients_stmt.close();                        
            }
            catch(SQLException se)
            {}
        }
    }
     
    private Connection ViewAllPs_Conn;//,VAPs_deleteConn;             
    private PreparedStatement getAllPatients_stmt;
    private Statement VAPs_delete_stmt1,VAPs_delete_stmt2,VAPs_delete_stmt3,VAPs_delete_stmt4;
    private ResultSet getAllPatients_Rs;
    private DefaultTableModel PatientNames_tableModel;
    
    private TableRowSorter<TableModel> ViewAllPatients_rowSorter;
    
    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton VAP2_exitBt;
    private javax.swing.JTextField VAPs_Filter_Field;
    private javax.swing.JLabel VAPs_Filter_Lbl;
    private javax.swing.JPanel VAPs_PatientNamesTablePanel;
    private javax.swing.JTable VAPs_PatientNames_table;
    private javax.swing.JScrollPane VAPs_PatientNames_table_ScrollPane;
    private javax.swing.JToolBar VAPs_ToolBar;
    private javax.swing.JButton VAPs_deleteBt;
    private javax.swing.JButton VAPs_refreshBt1;
    private javax.swing.JButton VAPs_refreshBt2;
    // End of variables declaration//GEN-END:variables
}
