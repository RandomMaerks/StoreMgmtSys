package Addon;

import javax.swing.table.DefaultTableModel;

public class ReadOnlyTableModel extends DefaultTableModel {
    public ReadOnlyTableModel(Object[] columns, int rows) {
        super(columns, rows);
    }
    
    @Override
    public boolean isCellEditable(int row, int column) {
        return false;
    }
}
