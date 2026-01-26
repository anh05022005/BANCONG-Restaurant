package BCRestaurant.View.Form.Staff_Form.Staff;

//import BCRestaurant.Controller.Service.ServiceCustomer;
import BCRestaurant.Controller.Service.ServiceStaff;
import BCRestaurant.Model.Ban;
import BCRestaurant.Model.MonAn;
import BCRestaurant.Model.HoaDon;
import BCRestaurant.Model.NguoiDung;
import BCRestaurant.Model.NhanVien;
import BCRestaurant.View.Component.Staff_Component.CardMonAn;
import BCRestaurant.View.Form.MainForm;
import BCRestaurant.View.Swing.CustomScrollBar.ScrollBarCustom;
import BCRestaurant.View.Swing.WrapLayout;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.logging.Level;
import java.util.logging.Logger;

public class OrderFood_Form extends javax.swing.JPanel {

    private final ServiceStaff serviceS;
    //private final ServiceCustomer serviceC;
    private ArrayList<MonAn> list;
    private final NhanVien staff;
    private NguoiDung user;
    private Ban table;
    private MainForm main;
    private HoaDon hd;
    private String tenKH;
    private String sdtKH;

    public OrderFood_Form(NguoiDung user,NhanVien staff,Ban table,MainForm main,HoaDon hd) {
        this.user=user;
        this.staff=staff;
        this.table=table;
        this.main=main;
        this.hd = hd;
        serviceS = new ServiceStaff();
        //serviceC = new ServiceCustomer();
        initComponents();
        init();

    }

    public void init() {

        panel.setLayout(new WrapLayout(WrapLayout.LEADING, 20, 20));
        txtSearch.setHint("Tìm kiếm món ăn . . .");
        jScrollPane1.setVerticalScrollBar(new ScrollBarCustom());
        
        //Tìm thông tin hóa đơn
        txtTableID.setText(table.getID()+"");
        txtKH.setText(hd.getTenKH()+"");
        //Tìm thông tin Hóa Đơn mà Khách Hàng vừa tạo
        //Thêm data cho Menu
        initMenuFood("Banh mi kep thit");
        //Thêm event cho nút Xem hóa đơn
        cmdShowBill.addActionListener(new ActionListener(){
            @Override
            public void actionPerformed(ActionEvent e) {
                main.showForm(new BillS_Form(user,staff,table,hd,main));
            }
        });
    }

    public void initMenuFood(String type) {
        try {
            list = serviceS.MenuFood(type);
            panel.removeAll();
            for (MonAn data : list) {
                panel.add(new CardMonAn(data, hd));
            }
        } catch (SQLException ex) {
            ex.printStackTrace();
        }
        panel.repaint();
        panel.revalidate();
    }

    public void searchFood(String txt) {
        panel.removeAll();
        for (MonAn data : list) {
            if (data.getTitle().toLowerCase().contains(txt.toLowerCase())) {
                panel.add(new CardMonAn(data, hd));
            }
        }
        panel.repaint();
        panel.revalidate();
    }

    public void initMenuFoodOrderby(String txt) {
        try {
            list = serviceS.MenuFoodOrder((String) TypeMenu.getSelectedItem(), txt);
            panel.removeAll();
            for (MonAn data : list) {
                panel.add(new CardMonAn(data, hd));
            }

        } catch (SQLException ex) {
            Logger.getLogger(OrderFood_Form.class.getName()).log(Level.SEVERE, null, ex);
        }
        panel.repaint();
        panel.revalidate();
    }
    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        cmdBack = new javax.swing.JLabel();
        lbTable = new javax.swing.JLabel();
        lbMenu = new javax.swing.JLabel();
        TypeMenu = new javax.swing.JComboBox<>();
        txtTableID = new BCRestaurant.View.Swing.MyTextField();
        jLabel1 = new javax.swing.JLabel();
        txtSearch = new BCRestaurant.View.Swing.MyTextField();
        orderby = new javax.swing.JComboBox<>();
        jScrollPane1 = new javax.swing.JScrollPane();
        panel = new javax.swing.JPanel();
        lbKH = new javax.swing.JLabel();
        txtKH = new BCRestaurant.View.Swing.MyTextField();
        cmdShowBill = new BCRestaurant.View.Swing.Button();

        cmdBack.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        cmdBack.setIcon(new javax.swing.ImageIcon(getClass().getResource("/Icons/back.png"))); // NOI18N
        cmdBack.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                cmdBackMouseClicked(evt);
            }
        });

        lbTable.setFont(new java.awt.Font("Segoe UI", 1, 18)); // NOI18N
        lbTable.setForeground(new java.awt.Color(89, 89, 89));
        lbTable.setText("Mã Bàn");

        lbMenu.setFont(new java.awt.Font("Segoe UI", 1, 15)); // NOI18N
        lbMenu.setForeground(new java.awt.Color(142, 109, 84));
        lbMenu.setText("Danh sách Thực Đơn");
        lbMenu.setIconTextGap(10);
        lbMenu.setInheritsPopupMenu(false);

        TypeMenu.setEditable(true);
        TypeMenu.setFont(new java.awt.Font("Segoe UI", 0, 16)); // NOI18N
        TypeMenu.setForeground(new java.awt.Color(142, 109, 84));
        TypeMenu.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "Banh mi kep thit", "Bua sang", "Do an nhe", "Mi ong", "Mon A", "Mon chinh", "Mon khai vi", "Pizzas", "Sa lat", "Set menu", "Sup", "Trang mieng" }));
        TypeMenu.setToolTipText("Sắp xếp");
        TypeMenu.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(142, 109, 84), 2));
        TypeMenu.setFocusable(false);
        TypeMenu.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                TypeMenuActionPerformed(evt);
            }
        });

        jLabel1.setFont(new java.awt.Font("Segoe UI", 0, 14)); // NOI18N
        jLabel1.setForeground(new java.awt.Color(108, 91, 123));
        jLabel1.setText("Sắp xếp theo");

        txtSearch.setPrefixIcon(new javax.swing.ImageIcon(getClass().getResource("/Icons/loupe (1).png"))); // NOI18N
        txtSearch.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseEntered(java.awt.event.MouseEvent evt) {
                txtSearchMouseEntered(evt);
            }
        });
        txtSearch.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                txtSearchActionPerformed(evt);
            }
        });

        orderby.setEditable(true);
        orderby.setFont(new java.awt.Font("Segoe UI", 0, 16)); // NOI18N
        orderby.setForeground(new java.awt.Color(142, 109, 84));
        orderby.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "Tên A->Z", "Giá tăng dần", "Giá giảm dần" }));
        orderby.setSelectedIndex(-1);
        orderby.setToolTipText("Sắp xếp");
        orderby.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(142, 109, 84), 2));
        orderby.setFocusable(false);
        orderby.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                orderbyActionPerformed(evt);
            }
        });

        jScrollPane1.setBorder(null);
        jScrollPane1.setHorizontalScrollBarPolicy(javax.swing.ScrollPaneConstants.HORIZONTAL_SCROLLBAR_NEVER);

        panel.setBackground(new java.awt.Color(215, 221, 232));

        javax.swing.GroupLayout panelLayout = new javax.swing.GroupLayout(panel);
        panel.setLayout(panelLayout);
        panelLayout.setHorizontalGroup(
            panelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 963, Short.MAX_VALUE)
        );
        panelLayout.setVerticalGroup(
            panelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 542, Short.MAX_VALUE)
        );

        jScrollPane1.setViewportView(panel);

        lbKH.setFont(new java.awt.Font("Segoe UI", 1, 18)); // NOI18N
        lbKH.setForeground(new java.awt.Color(89, 89, 89));
        lbKH.setText("TÊN KHÁCH HÀNG");

        txtKH.setEditable(false);
        txtKH.setHorizontalAlignment(javax.swing.JTextField.CENTER);

        cmdShowBill.setBackground(new java.awt.Color(142, 109, 84));
        cmdShowBill.setForeground(new java.awt.Color(255, 255, 255));
        cmdShowBill.setText("XEM HÓA ĐƠN");
        cmdShowBill.setFocusable(false);
        cmdShowBill.setFont(new java.awt.Font("Segoe UI", 0, 14)); // NOI18N

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(this);
        this.setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addContainerGap()
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(layout.createSequentialGroup()
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addGroup(layout.createSequentialGroup()
                                .addComponent(lbTable)
                                .addGap(45, 45, 45)
                                .addComponent(txtTableID, javax.swing.GroupLayout.PREFERRED_SIZE, 176, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addGap(61, 61, 61)
                                .addComponent(lbKH, javax.swing.GroupLayout.PREFERRED_SIZE, 174, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addGap(18, 18, 18)
                                .addComponent(txtKH, javax.swing.GroupLayout.PREFERRED_SIZE, 181, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
                            .addGroup(layout.createSequentialGroup()
                                .addComponent(txtSearch, javax.swing.GroupLayout.PREFERRED_SIZE, 413, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                                .addComponent(jLabel1)
                                .addGap(30, 30, 30)))
                        .addComponent(orderby, javax.swing.GroupLayout.PREFERRED_SIZE, 150, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(14, 14, 14))
                    .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, layout.createSequentialGroup()
                        .addComponent(jScrollPane1)
                        .addContainerGap())
                    .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, layout.createSequentialGroup()
                        .addGap(0, 0, Short.MAX_VALUE)
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, layout.createSequentialGroup()
                                .addComponent(cmdBack, javax.swing.GroupLayout.PREFERRED_SIZE, 41, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addContainerGap())
                            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, layout.createSequentialGroup()
                                .addComponent(lbMenu)
                                .addGap(32, 32, 32)
                                .addComponent(TypeMenu, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addGap(444, 444, 444)
                                .addComponent(cmdShowBill, javax.swing.GroupLayout.PREFERRED_SIZE, 129, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addGap(24, 24, 24))))))
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addContainerGap()
                .addComponent(cmdBack)
                .addGap(3, 3, 3)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(lbTable, javax.swing.GroupLayout.PREFERRED_SIZE, 41, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(txtTableID, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(lbKH, javax.swing.GroupLayout.PREFERRED_SIZE, 42, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(txtKH, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(layout.createSequentialGroup()
                        .addGap(18, 18, 18)
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                            .addComponent(TypeMenu, javax.swing.GroupLayout.PREFERRED_SIZE, 35, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(lbMenu, javax.swing.GroupLayout.PREFERRED_SIZE, 35, javax.swing.GroupLayout.PREFERRED_SIZE)))
                    .addGroup(layout.createSequentialGroup()
                        .addGap(7, 7, 7)
                        .addComponent(cmdShowBill, javax.swing.GroupLayout.PREFERRED_SIZE, 34, javax.swing.GroupLayout.PREFERRED_SIZE)))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(txtSearch, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(jLabel1)
                    .addComponent(orderby, javax.swing.GroupLayout.DEFAULT_SIZE, 39, Short.MAX_VALUE))
                .addGap(18, 18, 18)
                .addComponent(jScrollPane1, javax.swing.GroupLayout.PREFERRED_SIZE, 500, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap(9, Short.MAX_VALUE))
        );
    }// </editor-fold>//GEN-END:initComponents

    private void cmdBackMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_cmdBackMouseClicked
        main.showForm(new TableMenuS_Form("Tang 1", user, main));
    }//GEN-LAST:event_cmdBackMouseClicked

    private void TypeMenuActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_TypeMenuActionPerformed
        initMenuFood((String) TypeMenu.getSelectedItem());
    }//GEN-LAST:event_TypeMenuActionPerformed

    private void orderbyActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_orderbyActionPerformed
        initMenuFoodOrderby((String) orderby.getSelectedItem());
    }//GEN-LAST:event_orderbyActionPerformed

    private void txtSearchActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_txtSearchActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_txtSearchActionPerformed

    private void txtSearchMouseEntered(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_txtSearchMouseEntered
        // TODO add your handling code here:
    }//GEN-LAST:event_txtSearchMouseEntered


    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JComboBox<String> TypeMenu;
    private javax.swing.JLabel cmdBack;
    private BCRestaurant.View.Swing.Button cmdShowBill;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JScrollPane jScrollPane1;
    private javax.swing.JLabel lbKH;
    private javax.swing.JLabel lbMenu;
    private javax.swing.JLabel lbTable;
    private javax.swing.JComboBox<String> orderby;
    private javax.swing.JPanel panel;
    private BCRestaurant.View.Swing.MyTextField txtKH;
    private BCRestaurant.View.Swing.MyTextField txtSearch;
    private BCRestaurant.View.Swing.MyTextField txtTableID;
    // End of variables declaration//GEN-END:variables
}
