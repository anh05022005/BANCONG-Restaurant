
package BCRestaurant.View.Form.Staff_Form.Staff;

//import BCRestaurant.View.Form.Customer_Form.*;
import BCRestaurant.Controller.Service.ServiceStaff;
import BCRestaurant.Model.NguoiDung;
import BCRestaurant.Model.Ban;
import BCRestaurant.Model.NhanVien;
import BCRestaurant.View.Component.Staff_Component.CardBanS;
import BCRestaurant.View.Form.MainForm;
import BCRestaurant.View.Swing.CustomScrollBar.ScrollBarCustom;
import BCRestaurant.View.Swing.WrapLayout;
import java.sql.SQLException;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.logging.Level;
import java.util.logging.Logger;



public class TableMenuS_Form extends javax.swing.JPanel {

    private final String floor;
    private ServiceStaff serviceS;
    private ArrayList<Ban> list;
    private final NguoiDung user;
    private NhanVien staff;
    private final MainForm main;

    public TableMenuS_Form(String floor,NguoiDung user,MainForm main) {
        this.floor=floor;
        this.user=user;
        this.main=main;
        serviceS=new ServiceStaff();    
        initComponents();
        init();
    }

    public void init(){
        try {
            staff=serviceS.getStaff(user.getUserID());
            panel.setLayout(new WrapLayout(WrapLayout.LEADING,20,20));
            jScrollPane1.setVerticalScrollBar(new ScrollBarCustom());
            SimpleDateFormat sdf = new SimpleDateFormat("dd-MM-yyyy");
            ngay.setDate(new Date());
            //Thêm data cho Menu
            initMenuTableState(tang.getSelectedItem().toString(),sdf.format(ngay.getDate()),khunggio.getSelectedItem().toString(),state.getSelectedItem().toString());
            
            
        } catch (SQLException ex) {
            Logger.getLogger(TableMenuS_Form.class.getName()).log(Level.SEVERE, null, ex);
        }
          
 
    }
    public void initMenuTable(String day,String gio){
        try {           
            list = serviceS.MenuTable(tang.getSelectedItem().toString(),day,gio);
            for(Ban data:list){
            panel.add(new CardBanS(user,staff,data,main,day,gio));
            }
        }catch(SQLException ex) {
            ex.printStackTrace();
        }
    }
    public void searchTable(String txt,String day,String gio){
        panel.removeAll();
        for(Ban data:list){
            if(data.getName().toLowerCase().contains(txt.toLowerCase())){
                panel.add(new CardBanS(user,staff,data,main,day,gio));
            }
        }
        panel.repaint();
        panel.revalidate();
    }
    
    public void initMenuTableState(String tang,String day,String gio,String txt){
        try {
            list=serviceS.MenuTableState(tang,day,gio,txt);
            panel.removeAll();
            for(Ban data:list){   
            panel.add(new CardBanS(user,staff,data,main,day,gio));
            }
            
        } catch (SQLException ex) {
            Logger.getLogger(TableMenuS_Form.class.getName()).log(Level.SEVERE, null, ex);
        }
        panel.repaint();
        panel.revalidate();
    }
    
   
    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        jLabel1 = new javax.swing.JLabel();
        state = new javax.swing.JComboBox<>();
        jScrollPane1 = new javax.swing.JScrollPane();
        panel = new javax.swing.JPanel();
        lbTitle = new javax.swing.JLabel();
        ngay = new com.toedter.calendar.JDateChooser();
        khunggio = new javax.swing.JComboBox<>();
        tang = new javax.swing.JComboBox<>();
        cmdFind = new BCRestaurant.View.Swing.Button();

        setBackground(new java.awt.Color(247, 247, 247));

        jLabel1.setFont(new java.awt.Font("Segoe UI", 0, 14)); // NOI18N
        jLabel1.setForeground(new java.awt.Color(108, 91, 123));
        jLabel1.setText("Hiển thị theo");

        state.setEditable(true);
        state.setFont(new java.awt.Font("Segoe UI", 0, 14)); // NOI18N
        state.setForeground(new java.awt.Color(142, 109, 84));
        state.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "Tất cả", "Còn trống", "Đã đặt trước" }));
        state.setToolTipText("Sắp xếp");
        state.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(142, 109, 84), 2));
        state.setFocusable(false);

        jScrollPane1.setBorder(null);
        jScrollPane1.setHorizontalScrollBarPolicy(javax.swing.ScrollPaneConstants.HORIZONTAL_SCROLLBAR_NEVER);

        panel.setBackground(new java.awt.Color(224, 224, 224));

        javax.swing.GroupLayout panelLayout = new javax.swing.GroupLayout(panel);
        panel.setLayout(panelLayout);
        panelLayout.setHorizontalGroup(
            panelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 905, Short.MAX_VALUE)
        );
        panelLayout.setVerticalGroup(
            panelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 536, Short.MAX_VALUE)
        );

        jScrollPane1.setViewportView(panel);

        lbTitle.setFont(new java.awt.Font("Segoe UI", 1, 15)); // NOI18N
        lbTitle.setForeground(new java.awt.Color(142, 109, 84));
        lbTitle.setText("Quản lý Bàn/Tầng 1");
        lbTitle.setIconTextGap(10);

        ngay.setDateFormatString("dd-MM-yyyy");
        ngay.setFont(new java.awt.Font("Segoe UI", 0, 18)); // NOI18N

        khunggio.setEditable(true);
        khunggio.setFont(new java.awt.Font("Segoe UI", 0, 14)); // NOI18N
        khunggio.setForeground(new java.awt.Color(142, 109, 84));
        khunggio.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "Bua sang", "Bua toi" }));
        khunggio.setToolTipText("Sắp xếp");
        khunggio.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(142, 109, 84), 2));
        khunggio.setFocusable(false);

        tang.setEditable(true);
        tang.setForeground(new java.awt.Color(142, 109, 84));
        tang.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "Tang 1", "Tang 2", "Tang 3" }));
        tang.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(142, 109, 84), 2));
        tang.setFocusable(false);

        cmdFind.setBackground(new java.awt.Color(142, 109, 84));
        cmdFind.setForeground(new java.awt.Color(255, 255, 255));
        cmdFind.setText("Tìm kiếm");
        cmdFind.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        cmdFind.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                cmdFindActionPerformed(evt);
            }
        });

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(this);
        this.setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addContainerGap()
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(layout.createSequentialGroup()
                        .addComponent(jScrollPane1, javax.swing.GroupLayout.PREFERRED_SIZE, 0, Short.MAX_VALUE)
                        .addContainerGap())
                    .addGroup(layout.createSequentialGroup()
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(lbTitle)
                            .addGroup(layout.createSequentialGroup()
                                .addGap(14, 14, 14)
                                .addComponent(ngay, javax.swing.GroupLayout.PREFERRED_SIZE, 160, javax.swing.GroupLayout.PREFERRED_SIZE)))
                        .addGap(37, 37, 37)
                        .addComponent(khunggio, javax.swing.GroupLayout.PREFERRED_SIZE, 115, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(40, 40, 40)
                        .addComponent(tang, javax.swing.GroupLayout.PREFERRED_SIZE, 92, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(45, 45, 45)
                        .addComponent(jLabel1)
                        .addGap(18, 18, 18)
                        .addComponent(state, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, 33, Short.MAX_VALUE)
                        .addComponent(cmdFind, javax.swing.GroupLayout.PREFERRED_SIZE, 108, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(30, 30, 30))))
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addGap(18, 18, 18)
                .addComponent(lbTitle)
                .addGap(34, 34, 34)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                        .addComponent(khunggio, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addComponent(tang, javax.swing.GroupLayout.PREFERRED_SIZE, 28, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addComponent(jLabel1, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                        .addComponent(state, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addComponent(cmdFind, javax.swing.GroupLayout.PREFERRED_SIZE, 29, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addComponent(ngay, javax.swing.GroupLayout.PREFERRED_SIZE, 28, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(17, 17, 17)
                .addComponent(jScrollPane1, javax.swing.GroupLayout.DEFAULT_SIZE, 527, Short.MAX_VALUE))
        );
    }// </editor-fold>//GEN-END:initComponents

    private void cmdFindActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_cmdFindActionPerformed
        // TODO add your handling code here:
        SimpleDateFormat sdf = new SimpleDateFormat("dd-MM-yyyy");
        initMenuTableState(tang.getSelectedItem().toString(),sdf.format(ngay.getDate()),khunggio.getSelectedItem().toString(),state.getSelectedItem().toString());
        switch (tang.getSelectedItem().toString()) {
                case "Tang 1" -> {
                    lbTitle.setText("Quản lý Bàn/Tầng 1");
             
                }
                case "Tang 2" -> {
                    lbTitle.setText("Quản lý Bàn/Tầng 2");
                    
                }
                case "Tang 3" -> {
                    lbTitle.setText("Quản lý Bàn/Tầng 3");
                    
                }
                default -> {
                }
            }
    }//GEN-LAST:event_cmdFindActionPerformed


    // Variables declaration - do not modify//GEN-BEGIN:variables
    private BCRestaurant.View.Swing.Button cmdFind;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JScrollPane jScrollPane1;
    private javax.swing.JComboBox<String> khunggio;
    private javax.swing.JLabel lbTitle;
    private com.toedter.calendar.JDateChooser ngay;
    private javax.swing.JPanel panel;
    private javax.swing.JComboBox<String> state;
    private javax.swing.JComboBox<String> tang;
    // End of variables declaration//GEN-END:variables
}
