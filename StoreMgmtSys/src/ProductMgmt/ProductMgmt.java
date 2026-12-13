/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/GUIForms/JFrame.java to edit this template
 */
package ProductMgmt;

import Entities.Product;
import java.awt.Color;
import java.awt.Font;
import java.util.ArrayList;
import java.util.List;
import javax.swing.JPanel;
import javax.swing.UIManager;
import javax.swing.plaf.FontUIResource;
import javax.swing.table.DefaultTableModel;


public class ProductMgmt extends javax.swing.JFrame {
    List<Product> list = new ArrayList<Product>();
    private static int selected_row = 0;
    private static boolean is_row_selected = false;
    JPanel panel;
    
    private static final java.util.logging.Logger logger = java.util.logging.Logger.getLogger(ProductMgmt.class.getName());

    public ProductMgmt() {
        initComponents();
        this.jPanel2.setBackground(Color.LIGHT_GRAY);
        list.add(new Product("0000001","260300001","Bánh mỳ Anh Đức",15.0,5.0,30,"Đang bán"));
        list.add(new Product("0000002","260300002","Bánh rán Bảo Bảo",13.0,6.0,50,"Đang bán"));
        list.add(new Product("0000003","260300003","Bánh tráng trộn Ngọc Ánh",20.0,8.0,100,"Đang bán"));
        list.add(new Product("0000001","260300001","Khoai tây Ngọc Trung",25.0,12.0,25,"Đang bán"));
        list.add(new Product("0000001","260300001","Nem cuộn Văn Tuyên",17.0,7.0,26,"Đang bán"));
        list.add(new Product("0000001","260300001","Nem chua Anh Đức",5.0,2.0,200,"Đang bán"));
        list.add(new Product("0000001","260300001","Chả cá Bảo Bảo",16.0,8.0,40,"Đang bán"));
        list.add(new Product("0000001","260300001","Thịt bò Ngọc Trung",15.0,5.0,30,"Đang bán"));
        list.add(new Product("0000001","260300001","Kem tràng tiền Ngọc Ánh",15.0,5.0,30,"Đang bán"));
        list.add(new Product("0000001","260300001","Xúc xích lắc Văn Tuyên",15.0,5.0,30,"Đang bán"));
        ViewSelectedRowData();
        ViewTable();
    }
    public void ViewSelectedRowData(){
        Product x = list.get(selected_row);
        this.jTFNameProduct.setText(x.get_name());
        this.jTFIdProduct.setText(x.get_id());
        this.jTFBarCode.setText(x.get_barcode());
        this.jTFSellingPrice.setText(""+x.get_selling_price());
        this.jTFPurchasePrice.setText(""+x.get_purchase_price());
        this.jTFRemain.setText(""+x.get_quantity());
        this.jTFStatus.setText(""+x.get_status());
        ActivateEditButtons(false);
    }
    
    public void ViewTable(){
        DefaultTableModel model = (DefaultTableModel)
                this.TableMgm.getModel();
        model.setNumRows(0);
        int n = 1;
        for (Product x : list){
            model.addRow(new Object[]{
                n++,
                x.get_id(),
                x.get_barcode(),
                x.get_name(),
                x.get_selling_price(),
                x.get_purchase_price(),
                x.get_quantity(),
                x.get_status()
            });
        }
        /*this.TableMgm.setRowHeght(24);*/
    }
    
    public void ActivateEditButtons(boolean checked) {
        this.ButtonSave.show(checked);
        this.ButtonCancel.show(checked);
        
        this.ButtonAdd.show(!checked);
        this.ButtonEdit.show(!checked);
    }

    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        jPanel1 = new javax.swing.JPanel();
        jLabel1 = new javax.swing.JLabel();
        jPanel2 = new javax.swing.JPanel();
        jLabel2 = new javax.swing.JLabel();
        jLbNameProduct = new javax.swing.JLabel();
        jLbIdProduct = new javax.swing.JLabel();
        jLbBarCode = new javax.swing.JLabel();
        jTFNameProduct = new javax.swing.JTextField();
        jTFIdProduct = new javax.swing.JTextField();
        jTFBarCode = new javax.swing.JTextField();
        jLbSellingPrice = new javax.swing.JLabel();
        jLbPurchasePrice = new javax.swing.JLabel();
        jLbRemain = new javax.swing.JLabel();
        jTFSellingPrice = new javax.swing.JTextField();
        jTFPurchasePrice = new javax.swing.JTextField();
        jTFRemain = new javax.swing.JTextField();
        ButtonAdd = new javax.swing.JButton();
        ButtonEdit = new javax.swing.JButton();
        ButtonSave = new javax.swing.JButton();
        ButtonCancel = new javax.swing.JButton();
        ButtonDelete = new javax.swing.JButton();
        jPanel3 = new javax.swing.JPanel();
        jScrollPane1 = new javax.swing.JScrollPane();
        TableMgm = new javax.swing.JTable();
        jLbStatus = new javax.swing.JLabel();
        jTFStatus = new javax.swing.JTextField();
        jOptionPane1 = new javax.swing.JOptionPane();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);
        setTitle("Chương trình quản lý hàng hóa");

        jLabel1.setFont(new java.awt.Font("Segoe UI", 0, 24)); // NOI18N
        jLabel1.setText("Hàng hóa & danh mục");

        javax.swing.GroupLayout jPanel1Layout = new javax.swing.GroupLayout(jPanel1);
        jPanel1.setLayout(jPanel1Layout);
        jPanel1Layout.setHorizontalGroup(
            jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel1Layout.createSequentialGroup()
                .addGap(56, 56, 56)
                .addComponent(jLabel1, javax.swing.GroupLayout.PREFERRED_SIZE, 400, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );
        jPanel1Layout.setVerticalGroup(
            jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jPanel1Layout.createSequentialGroup()
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addComponent(jLabel1)
                .addGap(21, 21, 21))
        );

        jLabel2.setText("Tìm kiếm:");

        jLbNameProduct.setText("Tên sản phẩm");

        jLbIdProduct.setText("Mã sản phẩm");

        jLbBarCode.setText("Mã vạch");

        jTFNameProduct.addActionListener(this::jTFNameProductActionPerformed);

        jTFIdProduct.addActionListener(this::jTFIdProductActionPerformed);

        jTFBarCode.addActionListener(this::jTFBarCodeActionPerformed);

        jLbSellingPrice.setText("Giá bán");

        jLbPurchasePrice.setText("Giá nhập");

        jLbRemain.setText("Tồn kho");

        jTFPurchasePrice.addActionListener(this::jTFPurchasePriceActionPerformed);

        jTFRemain.addActionListener(this::jTFRemainActionPerformed);

        ButtonAdd.setText("Thêm");
        ButtonAdd.addActionListener(this::ButtonAddActionPerformed);

        ButtonEdit.setText("Sửa");
        ButtonEdit.addActionListener(this::ButtonEditActionPerformed);

        ButtonSave.setText("Lưu");
        ButtonSave.addActionListener(this::ButtonSaveActionPerformed);

        ButtonCancel.setText("Hủy bỏ");
        ButtonCancel.addActionListener(this::ButtonCancelActionPerformed);

        ButtonDelete.setText("Xóa");
        ButtonDelete.addActionListener(this::ButtonDeleteActionPerformed);

        javax.swing.GroupLayout jPanel2Layout = new javax.swing.GroupLayout(jPanel2);
        jPanel2.setLayout(jPanel2Layout);
        jPanel2Layout.setHorizontalGroup(
            jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel2Layout.createSequentialGroup()
                .addGap(24, 24, 24)
                .addComponent(jLabel2)
                .addGap(0, 0, Short.MAX_VALUE))
            .addGroup(jPanel2Layout.createSequentialGroup()
                .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(jPanel2Layout.createSequentialGroup()
                        .addGap(46, 46, 46)
                        .addComponent(ButtonAdd)
                        .addGap(18, 18, 18)
                        .addComponent(ButtonEdit)
                        .addGap(18, 18, 18)
                        .addComponent(ButtonSave))
                    .addGroup(jPanel2Layout.createSequentialGroup()
                        .addGap(62, 62, 62)
                        .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(jLbNameProduct, javax.swing.GroupLayout.PREFERRED_SIZE, 92, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(jLbIdProduct)
                            .addComponent(jLbBarCode, javax.swing.GroupLayout.PREFERRED_SIZE, 64, javax.swing.GroupLayout.PREFERRED_SIZE))
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(jTFIdProduct, javax.swing.GroupLayout.PREFERRED_SIZE, 117, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(jTFBarCode, javax.swing.GroupLayout.PREFERRED_SIZE, 117, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(jTFNameProduct, javax.swing.GroupLayout.PREFERRED_SIZE, 117, javax.swing.GroupLayout.PREFERRED_SIZE))))
                .addGap(120, 120, 120)
                .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(jPanel2Layout.createSequentialGroup()
                        .addComponent(jLbPurchasePrice, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                        .addGap(24, 24, 24))
                    .addGroup(jPanel2Layout.createSequentialGroup()
                        .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(jLbRemain)
                            .addComponent(jLbSellingPrice, javax.swing.GroupLayout.PREFERRED_SIZE, 60, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(ButtonCancel))
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, 42, Short.MAX_VALUE)))
                .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(ButtonDelete)
                    .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                        .addComponent(jTFSellingPrice, javax.swing.GroupLayout.DEFAULT_SIZE, 91, Short.MAX_VALUE)
                        .addComponent(jTFPurchasePrice)
                        .addComponent(jTFRemain)))
                .addContainerGap())
        );
        jPanel2Layout.setVerticalGroup(
            jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel2Layout.createSequentialGroup()
                .addContainerGap()
                .addComponent(jLabel2)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLbNameProduct)
                    .addComponent(jLbSellingPrice)
                    .addComponent(jTFSellingPrice, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(jTFNameProduct, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(29, 29, 29)
                .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLbIdProduct)
                    .addComponent(jLbPurchasePrice)
                    .addComponent(jTFPurchasePrice, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(jTFIdProduct, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(18, 18, 18)
                .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLbBarCode)
                    .addComponent(jLbRemain)
                    .addComponent(jTFRemain, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(jTFBarCode, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(18, 18, 18)
                .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(ButtonEdit)
                    .addComponent(ButtonAdd)
                    .addComponent(ButtonSave)
                    .addComponent(ButtonCancel)
                    .addComponent(ButtonDelete))
                .addContainerGap(29, Short.MAX_VALUE))
        );

        TableMgm.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {
                {null, null, null, null, null, null, null, null},
                {null, null, null, null, null, null, null, null},
                {null, null, null, null, null, null, null, null},
                {null, null, null, null, null, null, null, null}
            },
            new String [] {
                "Số thứ tự", "Mã sản phẩm", "Mã vạch", "Tên sản phẩm", "Giá bán", "Giá nhập", "Tồn kho", "Hạn sử dụng"
            }
        ));
        TableMgm.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                TableMgmMouseClicked(evt);
            }
        });
        TableMgm.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyReleased(java.awt.event.KeyEvent evt) {
                TableMgmKeyReleased(evt);
            }
        });
        jScrollPane1.setViewportView(TableMgm);

        javax.swing.GroupLayout jPanel3Layout = new javax.swing.GroupLayout(jPanel3);
        jPanel3.setLayout(jPanel3Layout);
        jPanel3Layout.setHorizontalGroup(
            jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jPanel3Layout.createSequentialGroup()
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addComponent(jScrollPane1, javax.swing.GroupLayout.PREFERRED_SIZE, 909, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(23, 23, 23))
        );
        jPanel3Layout.setVerticalGroup(
            jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel3Layout.createSequentialGroup()
                .addContainerGap()
                .addComponent(jScrollPane1, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );

        jLbStatus.setText("Hạn sử dụng");

        jTFStatus.addActionListener(this::jTFStatusActionPerformed);

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(layout.createSequentialGroup()
                        .addContainerGap()
                        .addComponent(jPanel3, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addGroup(layout.createSequentialGroup()
                        .addGap(58, 58, 58)
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(jPanel1, javax.swing.GroupLayout.PREFERRED_SIZE, 444, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addGroup(layout.createSequentialGroup()
                                .addComponent(jPanel2, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                    .addGroup(layout.createSequentialGroup()
                                        .addGap(49, 49, 49)
                                        .addComponent(jLbStatus)
                                        .addGap(38, 38, 38)
                                        .addComponent(jTFStatus, javax.swing.GroupLayout.PREFERRED_SIZE, 71, javax.swing.GroupLayout.PREFERRED_SIZE))
                                    .addGroup(layout.createSequentialGroup()
                                        .addGap(294, 294, 294)
                                        .addComponent(jOptionPane1, javax.swing.GroupLayout.PREFERRED_SIZE, 1, javax.swing.GroupLayout.PREFERRED_SIZE)))))))
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addGap(14, 14, 14)
                .addComponent(jPanel1, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(layout.createSequentialGroup()
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addGroup(layout.createSequentialGroup()
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                                .addComponent(jPanel2, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addGap(57, 57, 57))
                            .addGroup(layout.createSequentialGroup()
                                .addGap(97, 97, 97)
                                .addComponent(jOptionPane1, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)))
                        .addComponent(jPanel3, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(38, 38, 38))
                    .addGroup(layout.createSequentialGroup()
                        .addGap(26, 26, 26)
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                            .addComponent(jLbStatus)
                            .addComponent(jTFStatus, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                        .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))))
        );

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void jTFIdProductActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jTFIdProductActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_jTFIdProductActionPerformed

    private void jTFBarCodeActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jTFBarCodeActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_jTFBarCodeActionPerformed

    private void jTFPurchasePriceActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jTFPurchasePriceActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_jTFPurchasePriceActionPerformed

    private void jTFRemainActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jTFRemainActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_jTFRemainActionPerformed

    private void jTFNameProductActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jTFNameProductActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_jTFNameProductActionPerformed

    private void ButtonEditActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_ButtonEditActionPerformed
        // TODO add your handling code here:
        ActivateEditButtons(true);
        //is_row_selected = false;
    }//GEN-LAST:event_ButtonEditActionPerformed

    private void ButtonSaveActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_ButtonSaveActionPerformed
        // TODO add your handling code here:
        String id = this.jTFIdProduct.getText();
        String barcode = this.jTFBarCode.getText();
        String name = this.jTFNameProduct.getText();
        double selling_price = Double.valueOf(this.jTFSellingPrice.getText());
        double purchase_price = Double.valueOf(this.jTFPurchasePrice.getText());
        int quantity = Integer.valueOf(this.jTFRemain.getText());
        String status = this.jTFStatus.getText();
        
        Product new_product = new Product(id, barcode, name, selling_price, purchase_price, quantity, status);
        
        if (!is_row_selected){
            list.add(new_product);
        } else {
            list.set(selected_row, new_product);
        }
        is_row_selected = false;
        ViewSelectedRowData();
        ViewTable();
    }//GEN-LAST:event_ButtonSaveActionPerformed
     
    private void TableMgmMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_TableMgmMouseClicked
        // TODO add your handling code here:
        selected_row = this.TableMgm.getSelectedRow();
        is_row_selected = true;
        ViewSelectedRowData();
    }//GEN-LAST:event_TableMgmMouseClicked

    private void TableMgmKeyReleased(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_TableMgmKeyReleased
        // TODO add your handling code here:
        selected_row = this.TableMgm.getSelectedRow();
        is_row_selected = true;
        ViewSelectedRowData();
    }//GEN-LAST:event_TableMgmKeyReleased

    private void ButtonAddActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_ButtonAddActionPerformed
        // TODO add your handling code here:
        this.jTFNameProduct.setText("");
        this.jTFIdProduct.setText("");
        this.jTFBarCode.setText("");
        this.jTFSellingPrice.setText("");
        this.jTFPurchasePrice.setText("");
        this.jTFRemain.setText("");
        this.jTFStatus.setText("");
        
        ActivateEditButtons(true);
        /*
        Product new_product = GetProductFromText();
        list.add(new_product);
        
        ViewSelectedRowData();
        ViewTable();
        
        
        
        */
    }//GEN-LAST:event_ButtonAddActionPerformed


    private void jTFStatusActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jTFStatusActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_jTFStatusActionPerformed

    private void ButtonCancelActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_ButtonCancelActionPerformed
        // TODO add your handling code here:
        ViewSelectedRowData();
        
    }//GEN-LAST:event_ButtonCancelActionPerformed

    private void ButtonDeleteActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_ButtonDeleteActionPerformed
        // TODO add your handling code here:
       UIManager.put("OptionPane.messageFont", new FontUIResource(new Font("Arial",Font.BOLD,20)));
        int n = jOptionPane1.showConfirmDialog(panel,"Bạn có muốn xóa không?","Alert",jOptionPane1.YES_NO_OPTION);
        if (n == jOptionPane1.YES_NO_OPTION){
            list.remove(selected_row);
            if (selected_row > list.size() - 1)
                selected_row--;
            if (selected_row < 0)
                selected_row = 0;
            ViewSelectedRowData();
            ViewTable();
        }
    }//GEN-LAST:event_ButtonDeleteActionPerformed


    public static void main(String args[]) {

        java.awt.EventQueue.invokeLater(() -> new ProductMgmt().setVisible(true));
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton ButtonAdd;
    private javax.swing.JButton ButtonCancel;
    private javax.swing.JButton ButtonDelete;
    private javax.swing.JButton ButtonEdit;
    private javax.swing.JButton ButtonSave;
    private javax.swing.JTable TableMgm;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JLabel jLabel2;
    private javax.swing.JLabel jLbBarCode;
    private javax.swing.JLabel jLbIdProduct;
    private javax.swing.JLabel jLbNameProduct;
    private javax.swing.JLabel jLbPurchasePrice;
    private javax.swing.JLabel jLbRemain;
    private javax.swing.JLabel jLbSellingPrice;
    private javax.swing.JLabel jLbStatus;
    private javax.swing.JOptionPane jOptionPane1;
    private javax.swing.JPanel jPanel1;
    private javax.swing.JPanel jPanel2;
    private javax.swing.JPanel jPanel3;
    private javax.swing.JScrollPane jScrollPane1;
    private javax.swing.JTextField jTFBarCode;
    private javax.swing.JTextField jTFIdProduct;
    private javax.swing.JTextField jTFNameProduct;
    private javax.swing.JTextField jTFPurchasePrice;
    private javax.swing.JTextField jTFRemain;
    private javax.swing.JTextField jTFSellingPrice;
    private javax.swing.JTextField jTFStatus;
    // End of variables declaration//GEN-END:variables
}
