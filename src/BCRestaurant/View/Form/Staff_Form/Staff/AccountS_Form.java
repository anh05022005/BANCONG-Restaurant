    package BCRestaurant.View.Form.Staff_Form.Staff;

import BCRestaurant.Controller.Service.ServiceStaff;
import BCRestaurant.Model.NhanVien;
import BCRestaurant.Model.NguoiDung;
import BCRestaurant.View.Dialog.MS_ChangePassword;
import BCRestaurant.View.Dialog.MS_ConfirmRename;
import BCRestaurant.View.MainFrame.Main_Staff_Frame;
import java.sql.SQLException;
import java.util.logging.Level;
import java.util.logging.Logger;
import javax.swing.Icon;
import javax.swing.ImageIcon;

public class AccountS_Form extends javax.swing.JPanel {

    private NguoiDung user;
    private NhanVien staff;
    private ServiceStaff service;
    private Icon hide;
    private Icon show;
    private char def;
private MS_ChangePassword changepass;
    public AccountS_Form() {
        service = new ServiceStaff();
        initComponents();
    }

    public AccountS_Form(NguoiDung user) {
        this.user = user;
        initComponents();
        init();
    }

    public void init() {
        service = new ServiceStaff();
        changepass = new MS_ChangePassword(Main_Staff_Frame.getFrames()[0], true);
        hide = new ImageIcon(getClass().getResource("/Icons/hide.png"));
        show = new ImageIcon(getClass().getResource("/Icons/view.png"));
        def = txtmatkhau.getEchoChar();
        initUser_information();
        initStaff_information();
    }

    public void initUser_information() {
        txtemail.setText(user.getEmail());
        txtmatkhau.setText(user.getPassword());
        txtmatkhau.setSuffixIcon(hide);
    }

    public void initStaff_information() {
        try {
            staff= service.getStaff(user.getUserID());
            txtmaNV.setText(staff.getId_NV()+"");
            txttenNV.setText(staff.getTenNV());
            txtngVL.setText(staff.getNgayVL());
            txtCvu.setText(staff.getChucvu());
        } catch (SQLException ex) {
            Logger.getLogger(AccountS_Form.class.getName()).log(Level.SEVERE, null, ex);
        }
            
        
    }

    private void confirmRename(String message) {
        MS_ConfirmRename obj = new MS_ConfirmRename(Main_Staff_Frame.getFrames()[0], true);
        obj.ConfirmReName(message, staff);
        obj.show = true;
    }

    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        bg = new BCRestaurant.View.Swing.PanelRound();
        titleKH = new javax.swing.JLabel();
        titleND = new javax.swing.JLabel();
        lbmaNV = new javax.swing.JLabel();
        lbtenNV = new javax.swing.JLabel();
        lbngVL = new javax.swing.JLabel();
        lbCvu = new javax.swing.JLabel();
        lbEmail = new javax.swing.JLabel();
        lbmk = new javax.swing.JLabel();
        txtmaNV = new BCRestaurant.View.Swing.MyTextField();
        txttenNV = new BCRestaurant.View.Swing.MyTextField();
        txtngVL = new BCRestaurant.View.Swing.MyTextField();
        txtCvu = new BCRestaurant.View.Swing.MyTextField();
        pic = new BCRestaurant.View.Swing.ImageAvatar();
        txtemail = new BCRestaurant.View.Swing.MyTextField();
        txtmatkhau = new BCRestaurant.View.Swing.MyPasswordField();
        cmdDMK = new BCRestaurant.View.Swing.Button();

        setBackground(new java.awt.Color(222, 222, 222));

        bg.setBackground(new java.awt.Color(247, 247, 247));
        bg.setMinimumSize(new java.awt.Dimension(0, 0));

        titleKH.setBackground(new java.awt.Color(255, 255, 255));
        titleKH.setFont(new java.awt.Font("Segoe UI", 0, 22)); // NOI18N
        titleKH.setForeground(new java.awt.Color(142, 109, 84));
        titleKH.setText("Thông tin NHÂN VIÊN");

        titleND.setBackground(new java.awt.Color(255, 255, 255));
        titleND.setFont(new java.awt.Font("Segoe UI", 0, 22)); // NOI18N
        titleND.setForeground(new java.awt.Color(142, 109, 84));
        titleND.setText("Thông tin TÀI KHOẢN");

        lbmaNV.setFont(new java.awt.Font("Segoe UI", 0, 16)); // NOI18N
        lbmaNV.setForeground(new java.awt.Color(89, 89, 89));
        lbmaNV.setHorizontalAlignment(javax.swing.SwingConstants.RIGHT);
        lbmaNV.setText("Mã Nhân Viên");

        lbtenNV.setFont(new java.awt.Font("Segoe UI", 0, 16)); // NOI18N
        lbtenNV.setForeground(new java.awt.Color(89, 89, 89));
        lbtenNV.setHorizontalAlignment(javax.swing.SwingConstants.RIGHT);
        lbtenNV.setText("Tên Nhân Viên");

        lbngVL.setFont(new java.awt.Font("Segoe UI", 0, 16)); // NOI18N
        lbngVL.setForeground(new java.awt.Color(89, 89, 89));
        lbngVL.setHorizontalAlignment(javax.swing.SwingConstants.RIGHT);
        lbngVL.setText("Ngày vào làm");

        lbCvu.setFont(new java.awt.Font("Segoe UI", 0, 16)); // NOI18N
        lbCvu.setForeground(new java.awt.Color(89, 89, 89));
        lbCvu.setHorizontalAlignment(javax.swing.SwingConstants.RIGHT);
        lbCvu.setText("Chức vụ");

        lbEmail.setFont(new java.awt.Font("Segoe UI", 0, 16)); // NOI18N
        lbEmail.setForeground(new java.awt.Color(89, 89, 89));
        lbEmail.setHorizontalAlignment(javax.swing.SwingConstants.RIGHT);
        lbEmail.setText("Tài Khoản");

        lbmk.setFont(new java.awt.Font("Segoe UI", 0, 16)); // NOI18N
        lbmk.setForeground(new java.awt.Color(89, 89, 89));
        lbmk.setHorizontalAlignment(javax.swing.SwingConstants.RIGHT);
        lbmk.setText("Mật Khẩu");

        txtmaNV.setEditable(false);
        txtmaNV.setHorizontalAlignment(javax.swing.JTextField.CENTER);
        txtmaNV.setFont(new java.awt.Font("sansserif", 0, 16)); // NOI18N

        txttenNV.setHorizontalAlignment(javax.swing.JTextField.CENTER);
        txttenNV.setFont(new java.awt.Font("sansserif", 0, 16)); // NOI18N
        txttenNV.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                txttenNVActionPerformed(evt);
            }
        });

        txtngVL.setEditable(false);
        txtngVL.setHorizontalAlignment(javax.swing.JTextField.CENTER);
        txtngVL.setFont(new java.awt.Font("sansserif", 0, 16)); // NOI18N

        txtCvu.setHorizontalAlignment(javax.swing.JTextField.CENTER);
        txtCvu.setFont(new java.awt.Font("sansserif", 0, 16)); // NOI18N

        pic.setIcon(new javax.swing.ImageIcon(getClass().getResource("/Icons/profil.jpg"))); // NOI18N

        txtemail.setEditable(false);
        txtemail.setBackground(new java.awt.Color(175, 185, 203));
        txtemail.setForeground(new java.awt.Color(93, 98, 101));
        txtemail.setHorizontalAlignment(javax.swing.JTextField.CENTER);
        txtemail.setFont(new java.awt.Font("sansserif", 0, 16)); // NOI18N

        txtmatkhau.setEditable(false);
        txtmatkhau.setForeground(new java.awt.Color(93, 98, 101));
        txtmatkhau.setHorizontalAlignment(javax.swing.JTextField.CENTER);
        txtmatkhau.setFont(new java.awt.Font("sansserif", 0, 16)); // NOI18N
        txtmatkhau.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                txtmatkhauMouseClicked(evt);
            }
        });

        cmdDMK.setBackground(new java.awt.Color(215, 221, 232));
        cmdDMK.setForeground(new java.awt.Color(89, 89, 89));
        cmdDMK.setText("Đổi mật khẩu");
        cmdDMK.setFont(new java.awt.Font("Segoe UI", 1, 24)); // NOI18N
        cmdDMK.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                cmdDMKActionPerformed(evt);
            }
        });

        javax.swing.GroupLayout bgLayout = new javax.swing.GroupLayout(bg);
        bg.setLayout(bgLayout);
        bgLayout.setHorizontalGroup(
            bgLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(bgLayout.createSequentialGroup()
                .addGap(79, 79, 79)
                .addGroup(bgLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(bgLayout.createSequentialGroup()
                        .addGroup(bgLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(titleND)
                            .addComponent(titleKH)
                            .addComponent(pic, javax.swing.GroupLayout.PREFERRED_SIZE, 297, javax.swing.GroupLayout.PREFERRED_SIZE))
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                        .addGroup(bgLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                            .addComponent(lbtenNV, javax.swing.GroupLayout.DEFAULT_SIZE, 139, Short.MAX_VALUE)
                            .addComponent(lbmaNV, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                            .addComponent(lbngVL, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                            .addComponent(lbCvu, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
                        .addGap(54, 54, 54)
                        .addGroup(bgLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                            .addComponent(txtmaNV, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                            .addComponent(txttenNV, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                            .addComponent(txtngVL, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                            .addComponent(txtCvu, javax.swing.GroupLayout.DEFAULT_SIZE, 202, Short.MAX_VALUE))
                        .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
                    .addGroup(bgLayout.createSequentialGroup()
                        .addGroup(bgLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(lbEmail, javax.swing.GroupLayout.PREFERRED_SIZE, 100, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(lbmk, javax.swing.GroupLayout.PREFERRED_SIZE, 100, javax.swing.GroupLayout.PREFERRED_SIZE))
                        .addGap(46, 46, 46)
                        .addGroup(bgLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                            .addComponent(txtemail, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                            .addComponent(txtmatkhau, javax.swing.GroupLayout.DEFAULT_SIZE, 237, Short.MAX_VALUE))
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, 120, Short.MAX_VALUE)
                        .addComponent(cmdDMK, javax.swing.GroupLayout.PREFERRED_SIZE, 238, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(81, 81, 81))))
        );
        bgLayout.setVerticalGroup(
            bgLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(bgLayout.createSequentialGroup()
                .addGap(27, 27, 27)
                .addComponent(titleKH)
                .addGap(69, 69, 69)
                .addGroup(bgLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(bgLayout.createSequentialGroup()
                        .addGroup(bgLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                            .addGroup(bgLayout.createSequentialGroup()
                                .addGroup(bgLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                                    .addComponent(lbmaNV, javax.swing.GroupLayout.PREFERRED_SIZE, 38, javax.swing.GroupLayout.PREFERRED_SIZE)
                                    .addComponent(txtmaNV, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                                .addGap(33, 33, 33)
                                .addComponent(lbtenNV, javax.swing.GroupLayout.PREFERRED_SIZE, 38, javax.swing.GroupLayout.PREFERRED_SIZE))
                            .addComponent(txttenNV, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                        .addGap(33, 33, 33)
                        .addGroup(bgLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                            .addComponent(lbngVL, javax.swing.GroupLayout.PREFERRED_SIZE, 38, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(txtngVL, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                        .addGap(33, 33, 33)
                        .addGroup(bgLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                            .addComponent(lbCvu, javax.swing.GroupLayout.PREFERRED_SIZE, 38, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(txtCvu, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)))
                    .addComponent(pic, javax.swing.GroupLayout.PREFERRED_SIZE, 257, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, 80, Short.MAX_VALUE)
                .addComponent(titleND)
                .addGroup(bgLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(bgLayout.createSequentialGroup()
                        .addGap(32, 32, 32)
                        .addGroup(bgLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                            .addComponent(lbEmail, javax.swing.GroupLayout.PREFERRED_SIZE, 38, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(txtemail, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                        .addGap(22, 22, 22)
                        .addGroup(bgLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                            .addComponent(lbmk, javax.swing.GroupLayout.PREFERRED_SIZE, 38, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(txtmatkhau, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                        .addGap(37, 37, 37))
                    .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, bgLayout.createSequentialGroup()
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(cmdDMK, javax.swing.GroupLayout.PREFERRED_SIZE, 49, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(60, 60, 60))))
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

    private void cmdDMKActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_cmdDMKActionPerformed
        // TODO add your handling code here:
        changepass.ChangePassword(user);
        changepass.show = true;
        txtmatkhau.setText(user.getPassword());
    }//GEN-LAST:event_cmdDMKActionPerformed

    private void txtmatkhauMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_txtmatkhauMouseClicked
        // TODO add your handling code here:
        if (txtmatkhau.getSuffixIcon().equals(hide)) {
            txtmatkhau.setSuffixIcon(show);
            txtmatkhau.setEchoChar((char) 0);

        } else {
            txtmatkhau.setSuffixIcon(hide);
            txtmatkhau.setEchoChar(def);
        }
    }//GEN-LAST:event_txtmatkhauMouseClicked

    private void txttenNVActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_txttenNVActionPerformed
        // TODO add your handling code here:
        confirmRename(txttenNV.getText().trim());
    }//GEN-LAST:event_txttenNVActionPerformed


    // Variables declaration - do not modify//GEN-BEGIN:variables
    private BCRestaurant.View.Swing.PanelRound bg;
    private BCRestaurant.View.Swing.Button cmdDMK;
    private javax.swing.JLabel lbCvu;
    private javax.swing.JLabel lbEmail;
    private javax.swing.JLabel lbmaNV;
    private javax.swing.JLabel lbmk;
    private javax.swing.JLabel lbngVL;
    private javax.swing.JLabel lbtenNV;
    private BCRestaurant.View.Swing.ImageAvatar pic;
    private javax.swing.JLabel titleKH;
    private javax.swing.JLabel titleND;
    private BCRestaurant.View.Swing.MyTextField txtCvu;
    private BCRestaurant.View.Swing.MyTextField txtemail;
    private BCRestaurant.View.Swing.MyTextField txtmaNV;
    private BCRestaurant.View.Swing.MyPasswordField txtmatkhau;
    private BCRestaurant.View.Swing.MyTextField txtngVL;
    private BCRestaurant.View.Swing.MyTextField txttenNV;
    // End of variables declaration//GEN-END:variables
}
