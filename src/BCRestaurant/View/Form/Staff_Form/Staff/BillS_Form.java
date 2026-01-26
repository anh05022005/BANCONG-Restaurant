package BCRestaurant.View.Form.Staff_Form.Staff;

import BCRestaurant.Controller.Service.ServiceStaff;
import BCRestaurant.Model.Ban;
import BCRestaurant.Model.CTHD;
import BCRestaurant.Model.HoaDon;
import BCRestaurant.Model.NguoiDung;
import BCRestaurant.Model.NhanVien;
import BCRestaurant.View.Form.MainForm;
import BCRestaurant.View.Swing.CustomScrollBar.ScrollBarCustom;
import java.awt.Color;
import java.sql.SQLException;
import java.text.DecimalFormat;
import java.util.ArrayList;
import java.util.logging.Level;
import java.util.logging.Logger;


public class BillS_Form extends javax.swing.JPanel {

    private ServiceStaff serviceS;
    //private ServiceCustomer serviceC;
    private final NguoiDung user;
    private final NhanVien staff;
    private final Ban table;
    private final HoaDon bill;
    private final MainForm main;
    private ArrayList<CTHD> cthd;
    private DecimalFormat df;


    public BillS_Form(NguoiDung user, NhanVien staff, Ban table, HoaDon bill, MainForm main) {
        this.user = user;
        this.staff = staff;
        this.table = table;
        this.bill = bill;
        this.main = main;
        initComponents();
        init();
    }

    public void init() {
        serviceS = new ServiceStaff();
        jScrollPane1.setVerticalScrollBar(new ScrollBarCustom());
        jScrollPane1.getViewport().setBackground(Color.WHITE);
        df = new DecimalFormat("##,###,###");
        //Thêm data cho CTHD 
        initTable();
        //Thêm data cho Tiền hóa đơn
        initCash();

        txtidHD.setText(bill.getIdHoaDon() + "");
        txttenKH.setText(bill.getTenKH() + "");
        lbNgHD.setText("Ngày: " + bill.getNgayHD());
    }

    public void initTable() {
        try {
            //Lấy danh sách CTHD từ mã hóa đơn
            cthd = serviceS.getCTHD(bill.getIdHoaDon());
            for (CTHD data : cthd) {
                table1.addRow(new Object[]{data.getTenMonAn(), data.getSoluong(), df.format(data.getThanhTien()) + "d"});
            }
        } catch (SQLException ex) {
            Logger.getLogger(BillS_Form.class.getName()).log(Level.SEVERE, null, ex);
        }
    }

    public void initCash() {
        int tongtien = 0;
        for (CTHD data : cthd) {
            tongtien = tongtien + data.getThanhTien();
        }
        txtTongtien.setText(df.format(tongtien) + "d");
    }
    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        bg = new BCRestaurant.View.Swing.PanelRound();
        lbTitle = new javax.swing.JLabel();
        lbNgHD = new javax.swing.JLabel();
        lbidHD = new javax.swing.JLabel();
        lbidKH = new javax.swing.JLabel();
        txtidHD = new BCRestaurant.View.Swing.MyTextField();
        txttenKH = new BCRestaurant.View.Swing.MyTextField();
        lbtt = new javax.swing.JLabel();
        txtTongtien = new BCRestaurant.View.Swing.MyTextField();
        jScrollPane1 = new javax.swing.JScrollPane();
        table1 = new BCRestaurant.View.Swing.Table();
        jLabel1 = new javax.swing.JLabel();
        cmdBack = new javax.swing.JLabel();

        setBackground(new java.awt.Color(222, 222, 222));

        bg.setBackground(new java.awt.Color(247, 247, 247));

        lbTitle.setBackground(new java.awt.Color(255, 255, 255));
        lbTitle.setFont(new java.awt.Font("Segoe UI", 0, 22)); // NOI18N
        lbTitle.setForeground(new java.awt.Color(142, 109, 84));
        lbTitle.setText("Thông tin Hóa Đơn");
        lbTitle.setIconTextGap(10);

        lbNgHD.setFont(new java.awt.Font("Segoe UI", 0, 18)); // NOI18N
        lbNgHD.setForeground(new java.awt.Color(89, 89, 89));
        lbNgHD.setText("Ngày ");

        lbidHD.setFont(new java.awt.Font("Segoe UI", 1, 18)); // NOI18N
        lbidHD.setForeground(new java.awt.Color(89, 89, 89));
        lbidHD.setText("Mã Hóa Đơn");

        lbidKH.setFont(new java.awt.Font("Segoe UI", 1, 18)); // NOI18N
        lbidKH.setForeground(new java.awt.Color(89, 89, 89));
        lbidKH.setText("Tên Khách Hàng");

        lbtt.setFont(new java.awt.Font("Segoe UI", 1, 18)); // NOI18N
        lbtt.setForeground(new java.awt.Color(89, 89, 89));
        lbtt.setHorizontalAlignment(javax.swing.SwingConstants.RIGHT);
        lbtt.setText("TỔNG TIỀN");

        table1.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {

            },
            new String [] {
                "Mon an", "So luong", "Thanh tien"
            }
        ) {
            boolean[] canEdit = new boolean [] {
                false, false, false
            };

            public boolean isCellEditable(int rowIndex, int columnIndex) {
                return canEdit [columnIndex];
            }
        });
        table1.setFont(new java.awt.Font("Segoe UI", 0, 16)); // NOI18N
        jScrollPane1.setViewportView(table1);

        cmdBack.setIcon(new javax.swing.ImageIcon(getClass().getResource("/Icons/back.png"))); // NOI18N
        cmdBack.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                cmdBackMouseClicked(evt);
            }
        });

        javax.swing.GroupLayout bgLayout = new javax.swing.GroupLayout(bg);
        bg.setLayout(bgLayout);
        bgLayout.setHorizontalGroup(
            bgLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(bgLayout.createSequentialGroup()
                .addGroup(bgLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(bgLayout.createSequentialGroup()
                        .addContainerGap()
                        .addComponent(jScrollPane1))
                    .addGroup(bgLayout.createSequentialGroup()
                        .addContainerGap()
                        .addGroup(bgLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addGroup(bgLayout.createSequentialGroup()
                                .addComponent(lbidHD)
                                .addGap(18, 18, 18)
                                .addComponent(txtidHD, javax.swing.GroupLayout.PREFERRED_SIZE, 118, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addGap(70, 70, 70)
                                .addComponent(lbidKH)
                                .addGap(31, 31, 31)
                                .addComponent(txttenKH, javax.swing.GroupLayout.PREFERRED_SIZE, 144, javax.swing.GroupLayout.PREFERRED_SIZE))
                            .addComponent(lbTitle))
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, 149, Short.MAX_VALUE)
                        .addGroup(bgLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                            .addGroup(bgLayout.createSequentialGroup()
                                .addComponent(lbNgHD)
                                .addGap(29, 29, 29))
                            .addGroup(bgLayout.createSequentialGroup()
                                .addGap(38, 38, 38)
                                .addComponent(jLabel1)
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                                .addComponent(cmdBack, javax.swing.GroupLayout.PREFERRED_SIZE, 43, javax.swing.GroupLayout.PREFERRED_SIZE))))
                    .addGroup(bgLayout.createSequentialGroup()
                        .addGap(201, 201, 201)
                        .addComponent(lbtt, javax.swing.GroupLayout.PREFERRED_SIZE, 125, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(70, 70, 70)
                        .addComponent(txtTongtien, javax.swing.GroupLayout.PREFERRED_SIZE, 144, javax.swing.GroupLayout.PREFERRED_SIZE)))
                .addContainerGap())
        );
        bgLayout.setVerticalGroup(
            bgLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(bgLayout.createSequentialGroup()
                .addGroup(bgLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(jLabel1, javax.swing.GroupLayout.PREFERRED_SIZE, 35, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addGroup(bgLayout.createSequentialGroup()
                        .addGap(14, 14, 14)
                        .addComponent(lbTitle))
                    .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, bgLayout.createSequentialGroup()
                        .addContainerGap()
                        .addComponent(cmdBack, javax.swing.GroupLayout.PREFERRED_SIZE, 38, javax.swing.GroupLayout.PREFERRED_SIZE)))
                .addGap(18, 18, 18)
                .addGroup(bgLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(bgLayout.createSequentialGroup()
                        .addGroup(bgLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addGroup(bgLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                                .addComponent(lbidHD, javax.swing.GroupLayout.PREFERRED_SIZE, 41, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addComponent(lbidKH, javax.swing.GroupLayout.PREFERRED_SIZE, 41, javax.swing.GroupLayout.PREFERRED_SIZE))
                            .addComponent(txtidHD, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(txttenKH, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                        .addGap(62, 62, 62)
                        .addComponent(jScrollPane1, javax.swing.GroupLayout.PREFERRED_SIZE, 378, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(50, 50, 50)
                        .addGroup(bgLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                            .addComponent(txtTongtien, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(lbtt, javax.swing.GroupLayout.PREFERRED_SIZE, 36, javax.swing.GroupLayout.PREFERRED_SIZE)))
                    .addComponent(lbNgHD, javax.swing.GroupLayout.PREFERRED_SIZE, 41, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addContainerGap(76, Short.MAX_VALUE))
        );

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(this);
        this.setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addContainerGap()
                .addComponent(bg, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addContainerGap())
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addContainerGap()
                .addComponent(bg, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addContainerGap())
        );
    }// </editor-fold>//GEN-END:initComponents

    private void cmdBackMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_cmdBackMouseClicked
        // TODO add your handling code here:
        main.showForm(new OrderFood_Form(user, staff, table, main,bill));
    }//GEN-LAST:event_cmdBackMouseClicked


    // Variables declaration - do not modify//GEN-BEGIN:variables
    private BCRestaurant.View.Swing.PanelRound bg;
    private javax.swing.JLabel cmdBack;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JScrollPane jScrollPane1;
    private javax.swing.JLabel lbNgHD;
    private javax.swing.JLabel lbTitle;
    private javax.swing.JLabel lbidHD;
    private javax.swing.JLabel lbidKH;
    private javax.swing.JLabel lbtt;
    private BCRestaurant.View.Swing.Table table1;
    private BCRestaurant.View.Swing.MyTextField txtTongtien;
    private BCRestaurant.View.Swing.MyTextField txtidHD;
    private BCRestaurant.View.Swing.MyTextField txttenKH;
    // End of variables declaration//GEN-END:variables
}
