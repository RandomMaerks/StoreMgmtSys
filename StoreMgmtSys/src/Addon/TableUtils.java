/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Addon;

import javax.swing.*;
import javax.swing.border.*;
import javax.swing.table.*;
import java.awt.*;
import java.util.IdentityHashMap;
import java.util.Map;

/**
 *
 * @author Admin
 */
public final class TableUtils {
    public static void set_cell_padding(JTable table, int top, int left, int bottom, int right) {
        EmptyBorder padding = new EmptyBorder(top, left, bottom, right);
        
        for (int col = 0; col < table.getColumnCount(); col++) {
            TableColumn column = table.getColumnModel().getColumn(col);
            TableCellRenderer original = column.getCellRenderer();
            if (original == null) {
                original = table.getDefaultRenderer(table.getColumnClass(col));
            }
            
            if (!(original instanceof PaddedRenderer)) {
                column.setCellRenderer(new PaddedRenderer(original, padding));
            }
        }
    }
    
    private static class PaddedRenderer implements TableCellRenderer {
        private final TableCellRenderer delegate;
        private final EmptyBorder padding;
        
        private final Map<JComponent, Border> originalBorders = new IdentityHashMap<>();
        
        PaddedRenderer(TableCellRenderer delegate, EmptyBorder padding) {
            this.delegate = delegate;
            this.padding = padding;
        }
        
        @Override
        public Component getTableCellRendererComponent(JTable table, Object value, boolean selected, boolean focus, int row, int column) {
            Component component = delegate.getTableCellRendererComponent(table, value, selected, focus, row, column);
            
            if (component instanceof JComponent jc) {
                Border original = originalBorders.computeIfAbsent(jc, c -> c.getBorder());
                
                jc.setBorder(
                    original == null
                        ? padding
                        : BorderFactory.createCompoundBorder(original, padding)
                );
            }
            return component;
        }
    }
    
    public static void adjust_table_height(JTable table) {
        for (int row = 0; row < table.getRowCount(); row++) {
            int maxHeight = table.getRowHeight();

            for (int col = 0; col < table.getColumnCount(); col++) {
                TableCellRenderer renderer = table.getCellRenderer(row, col);

                Component component = table.prepareRenderer(renderer, row, col);
                component.setSize(table.getColumnModel().getColumn(col).getWidth(), Short.MAX_VALUE);

                int height = component.getPreferredSize().height;
                maxHeight = Math.max(maxHeight, height);
            }

            table.setRowHeight(row, maxHeight);
        }
        table.repaint();
    }
}
