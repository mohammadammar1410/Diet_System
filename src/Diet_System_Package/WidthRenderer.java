
package Diet_System_Package;

import java.awt.Color;
import java.awt.Component;
import java.awt.ComponentOrientation;
import javax.swing.BorderFactory;
import javax.swing.JLabel;
import javax.swing.JTable;
import javax.swing.border.EtchedBorder;
import javax.swing.table.DefaultTableCellRenderer;

public class WidthRenderer extends DefaultTableCellRenderer
{
    @Override
    public Component getTableCellRendererComponent(JTable table, Object value, boolean isSelected, boolean hasFocus, int row, int column)
    {
        Component comp = super.getTableCellRendererComponent(table,value,isSelected,hasFocus,row,column);
        this.setHorizontalAlignment(JLabel.CENTER);
        ((DefaultTableCellRenderer)table.getTableHeader().getDefaultRenderer()).setHorizontalAlignment(JLabel.CENTER);
        table.setBorder(new EtchedBorder(EtchedBorder.RAISED));
        table.setFont(new java.awt.Font("SansSerif", 1, 15));
        table.setRowHeight(25);
        table.setShowGrid(true);
        int width = comp.getSize().width+100;//comp.getPreferredSize().width+100;
        int tcWidth = table.getColumnModel().getColumn(column).getWidth();
        if(width > tcWidth) 
            table.getColumnModel().getColumn(column).setPreferredWidth(width);
        this.setBorder(BorderFactory.createEmptyBorder(1, 1, 1, 1));
        //table.setComponentOrientation(ComponentOrientation.RIGHT_TO_LEFT);
        
        if (!isSelected)
        {
            if (row % 2 == 0)
            {
                comp.setBackground(Color.decode("#fffff0"));
            }
            else
            {
                comp.setBackground(Color.decode("#e6e6fa"));
            }
        }
        else comp.setBackground(new Color(65,105,225));
        
        return comp;
    }
}