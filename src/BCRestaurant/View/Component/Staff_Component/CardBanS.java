package BCRestaurant.View.Component.Staff_Component;

import BCRestaurant.Model.Ban;
import BCRestaurant.Model.NguoiDung;
import BCRestaurant.Model.NhanVien;
import BCRestaurant.Model.HoaDon;
import BCRestaurant.Controller.Service.ServiceStaff;
import BCRestaurant.View.Dialog.MS_CancelReserve;
import BCRestaurant.View.Dialog.MS_ConfirmReserve;
import BCRestaurant.View.Form.MainForm;
import BCRestaurant.View.Dialog.MS_Warning;
import BCRestaurant.View.Form.Staff_Form.Staff.OrderFood_Form;
import BCRestaurant.View.MainFrame.Main_Staff_Frame;
import java.awt.Color;
import java.awt.Dimension;
import java.awt.Graphics;
import java.awt.Graphics2D;
import java.awt.RenderingHints;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.sql.SQLException;
import java.util.logging.Level;
import java.util.logging.Logger;

public class CardBanS extends javax.swing.JPanel {
    
    private final Ban table;
    private NhanVien staff;
    private MainForm main;
    private NguoiDung user;
    private MS_ConfirmReserve book;
    private MS_CancelReserve cancel;
    private MS_Warning warn;
    private String ngay;
    private String khunggio;
    private final ServiceStaff s;
    
    public CardBanS(NguoiDung user,NhanVien staff,Ban table,MainForm main,String ngay,String khunggio) {
        this.user=user;
        this.staff=staff;
        this.table = table;
        this.main=main;
        this.ngay = ngay;
        this.khunggio= khunggio;
        s = new ServiceStaff();
        initComponents();
        init();
    }
    
    public void init(){
        book = new MS_ConfirmReserve(Main_Staff_Frame.getFrames()[0], true);
        cancel = new MS_CancelReserve(Main_Staff_Frame.getFrames()[0], true);
        warn = new MS_Warning(Main_Staff_Frame.getFrames()[0], true);
        setPreferredSize(new Dimension(300, 325));
        lbTitle.setText("Mã bàn: "+table.getID()+" - "+table.getName());
        //lbValue.setText(table.getStatus());
        switch (table.getStatus()) {
            case "Con trong" -> {
                img.setBackground(Color.decode("#E9E4F0"));
                cmdAdj.setBackground(Color.decode("#8E6D54"));
                cmdAdj.setText("ĐẶT TRƯỚC");
                //Nếu bàn trống thì thêm event xử lý đặt bàn
                cmdAdj.addActionListener(new ActionListener() {
                    @Override
                    public void actionPerformed(ActionEvent e) {
                       book.ConfirmReserve(table,ngay,khunggio);
                       book.show = true;
                    }
                });
            }
            
            case "Da dat truoc" -> {
                img.setBackground(Color.decode("#FFE000"));
                cmdAdj.setText("HỦY ĐẶT BÀN");
                cmdAdj.setBackground(Color.decode("#c94b4b"));
                cmdAdj.addActionListener(new ActionListener() {
                    @Override
                    public void actionPerformed(ActionEvent e) {
                       cancel.CancelReserve(table,ngay,khunggio);
                       cancel.show = true;
                    }
                });
                
            }
            default -> {
            }
        }
        cmdOrder.addActionListener(new ActionListener() {
                    @Override
                    public void actionPerformed(ActionEvent e) {
                        if(table.getStatus().equals("Con trong")) {
                            warn.WarningBook();
                            warn.show = true;
                        }
                        else  {
                        try {
                            HoaDon hd = s.FindHoaDon(table.getID(), ngay, khunggio);
                            main.showForm(new OrderFood_Form(user,staff,table,main,hd));
                        } catch (SQLException ex) {
                            Logger.getLogger(CardBanS.class.getName()).log(Level.SEVERE, null, ex);
                        }
                        }
                    }
                    });
    }
    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        panelRound1 = new BCRestaurant.View.Swing.PanelRound();
        lbTitle = new javax.swing.JLabel();
        cmdAdj = new BCRestaurant.View.Swing.Button();
        img = new javax.swing.JLabel();
        cmdOrder = new BCRestaurant.View.Swing.Button();

        lbTitle.setFont(new java.awt.Font("Segoe UI", 1, 20)); // NOI18N
        lbTitle.setForeground(new java.awt.Color(142, 109, 84));
        lbTitle.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        lbTitle.setText("Title");

        cmdAdj.setBackground(new java.awt.Color(142, 109, 84));
        cmdAdj.setForeground(new java.awt.Color(255, 255, 255));
        cmdAdj.setText("TÙY CHỈNH");
        cmdAdj.setFocusable(false);
        cmdAdj.setFont(new java.awt.Font("Segoe UI", 1, 18)); // NOI18N
        cmdAdj.setHorizontalTextPosition(javax.swing.SwingConstants.RIGHT);

        img.setBackground(new java.awt.Color(233, 228, 240));
        img.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        img.setIcon(new javax.swing.ImageIcon(getClass().getResource("/Icons/table2.png"))); // NOI18N
        img.setOpaque(true);

        cmdOrder.setBackground(new java.awt.Color(102, 255, 0));
        cmdOrder.setForeground(new java.awt.Color(0, 153, 153));
        cmdOrder.setText("CHỌN MÓN");
        cmdOrder.setFocusable(false);
        cmdOrder.setFont(new java.awt.Font("Segoe UI", 1, 18)); // NOI18N
        cmdOrder.setHorizontalTextPosition(javax.swing.SwingConstants.RIGHT);

        javax.swing.GroupLayout panelRound1Layout = new javax.swing.GroupLayout(panelRound1);
        panelRound1.setLayout(panelRound1Layout);
        panelRound1Layout.setHorizontalGroup(
            panelRound1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(img, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, panelRound1Layout.createSequentialGroup()
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addGroup(panelRound1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(cmdOrder, javax.swing.GroupLayout.PREFERRED_SIZE, 234, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(cmdAdj, javax.swing.GroupLayout.PREFERRED_SIZE, 234, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(lbTitle, javax.swing.GroupLayout.PREFERRED_SIZE, 234, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(29, 29, 29))
        );
        panelRound1Layout.setVerticalGroup(
            panelRound1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, panelRound1Layout.createSequentialGroup()
                .addComponent(img, javax.swing.GroupLayout.PREFERRED_SIZE, 198, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(lbTitle, javax.swing.GroupLayout.PREFERRED_SIZE, 27, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(cmdAdj, javax.swing.GroupLayout.PREFERRED_SIZE, 32, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addComponent(cmdOrder, javax.swing.GroupLayout.PREFERRED_SIZE, 32, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap(16, Short.MAX_VALUE))
        );

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(this);
        this.setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(panelRound1, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(panelRound1, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
        );

        panelRound1.getAccessibleContext().setAccessibleName("");
    }// </editor-fold>//GEN-END:initComponents
    @Override
    protected void paintComponent(Graphics g) {
        Graphics2D g2 = (Graphics2D) g;
        g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
        g2.setColor(getBackground());
        g2.fillRoundRect(0, 0, getWidth(), getHeight(), 20, 20);
        super.paintComponent(g);
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private BCRestaurant.View.Swing.Button cmdAdj;
    private BCRestaurant.View.Swing.Button cmdOrder;
    private javax.swing.JLabel img;
    private javax.swing.JLabel lbTitle;
    private BCRestaurant.View.Swing.PanelRound panelRound1;
    // End of variables declaration//GEN-END:variables
}
