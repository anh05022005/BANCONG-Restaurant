
package BCRestaurant.View.Dialog;

import BCRestaurant.Controller.Service.ServiceUser;
import BCRestaurant.Model.NguoiDung;
import java.awt.Color;
import java.awt.Frame;
import java.awt.GradientPaint;
import java.awt.Graphics;
import java.awt.Graphics2D;
import java.awt.RenderingHints;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.sql.SQLException;
import java.util.logging.Level;
import java.util.logging.Logger;
import javax.swing.Icon;
import javax.swing.ImageIcon;
import org.jdesktop.animation.timing.Animator;
import org.jdesktop.animation.timing.TimingTarget;
import org.jdesktop.animation.timing.TimingTargetAdapter;


public class MS_ChangePassword extends javax.swing.JDialog {

    private final Animator animator;
    public boolean show = true;
    private Frame frame;
    private ServiceUser service;
    private Icon ihide;
    private Icon ishow;
    private char def;

    public MS_ChangePassword(java.awt.Frame parent, boolean modal) {
        super(parent, modal);
        initComponents();
        service = new ServiceUser();
        this.frame = parent;
        setOpacity(0f);
        getContentPane().setBackground(Color.WHITE);
        TimingTarget target = new TimingTargetAdapter() {
            @Override
            public void timingEvent(float fraction) {
                if (show) {
                    setOpacity(fraction);
                } else {
                    setOpacity(1f - fraction);
                }
            }

            @Override
            public void end() {
                if (show == false) {
                    setVisible(false);
                }
            }

        };
        animator = new Animator(200, target);
        animator.setResolution(0);
        animator.setAcceleration(0.5f);
        ihide = new ImageIcon(getClass().getResource("/Icons/hide.png"));
        ishow = new ImageIcon(getClass().getResource("/Icons/view.png"));
        def = txtnewPass.getEchoChar();
        txtnewPass.setSuffixIcon(ihide);
        txtconfirm.setSuffixIcon(ihide);
    }

    public void ChangePassword(NguoiDung user) {
        
        setLocationRelativeTo(frame);
        lbMessage.setVisible(false);
        animator.start();
        cmdOK.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                try {
                    String newPass = String.valueOf(txtnewPass.getPassword());
                    String confmPass = String.valueOf(txtconfirm.getPassword());
                    //Nếu mật khẩu mới và xác nhận mật khẩu giống nhau thực 
                    //hiện đổi mật khẩu và hiển thị thông báo đổi thành công
                    if(service.isStrictValid(newPass)) {
                        if (newPass.equals(confmPass)) {
                        lbMessage.setBackground(new Color(186, 225, 186));
                        lbMessage.setForeground(new Color(60, 117, 60));
                        lbMessage.setText("Mật khẩu của bạn đã được đổi thành công");
                        lbMessage.setVisible(true);
                        service.changePassword(user.getUserID(), newPass);
                        user.setPassword(newPass);
                        }                       
                        else {
                        lbMessage.setBackground(new Color(249, 181, 181));
                        lbMessage.setForeground(new Color(130, 38, 38));
                        lbMessage.setText("Xác nhận Mật Khẩu không khớp");
                        lbMessage.setVisible(true);
                    }
                    }
                    else {
                        lbMessage.setBackground(new Color(249, 181, 181));
                        lbMessage.setForeground(new Color(130, 38, 38));
                        lbMessage.setText("Nhập sai định dạng");
                        lbMessage.setVisible(true);
                    }  

                } catch (SQLException ex) {
                    Logger.getLogger(MS_ChangePassword.class.getName()).log(Level.SEVERE, null, ex);
                }
            }

        });
        setVisible(true);
    }
    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        panelRound1 = new BCRestaurant.View.Swing.PanelRound();
        lbTitle = new javax.swing.JLabel();
        lbMessage = new javax.swing.JLabel();
        lbnewPass = new javax.swing.JLabel();
        lbconfirmPass = new javax.swing.JLabel();
        txtnewPass = new BCRestaurant.View.Swing.MyPasswordField();
        txtconfirm = new BCRestaurant.View.Swing.MyPasswordField();
        cmdOK = new BCRestaurant.View.Swing.ButtonOutLine();
        cmdCancel = new BCRestaurant.View.Swing.ButtonOutLine();
        cmdClose = new javax.swing.JLabel();

        setDefaultCloseOperation(javax.swing.WindowConstants.DISPOSE_ON_CLOSE);
        setBackground(new java.awt.Color(215, 215, 215));
        setUndecorated(true);

        panelRound1.setBackground(new java.awt.Color(244, 244, 244));
        panelRound1.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(102, 204, 255), 2));
        panelRound1.setOpaque(true);

        lbTitle.setFont(new java.awt.Font("Segoe UI", 1, 24)); // NOI18N
        lbTitle.setForeground(new java.awt.Color(142, 109, 84));
        lbTitle.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        lbTitle.setText("ĐỔI MẬT KHẨU TÀI KHOẢN");

        lbMessage.setBackground(new java.awt.Color(249, 181, 181));
        lbMessage.setFont(new java.awt.Font("Segoe UI", 0, 16)); // NOI18N
        lbMessage.setForeground(new java.awt.Color(130, 38, 38));
        lbMessage.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        lbMessage.setText("Xác nhận Mật Khẩu không khớp");
        lbMessage.setOpaque(true);

        lbnewPass.setFont(new java.awt.Font("Segoe UI", 0, 16)); // NOI18N
        lbnewPass.setForeground(new java.awt.Color(89, 89, 89));
        lbnewPass.setHorizontalAlignment(javax.swing.SwingConstants.RIGHT);
        lbnewPass.setText("Mật Khẩu mới");

        lbconfirmPass.setFont(new java.awt.Font("Segoe UI", 0, 16)); // NOI18N
        lbconfirmPass.setForeground(new java.awt.Color(89, 89, 89));
        lbconfirmPass.setHorizontalAlignment(javax.swing.SwingConstants.RIGHT);
        lbconfirmPass.setText("Xác nhận Mật Khẩu mới");

        txtnewPass.setForeground(new java.awt.Color(93, 98, 101));
        txtnewPass.setHorizontalAlignment(javax.swing.JTextField.CENTER);
        txtnewPass.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                txtnewPassMouseClicked(evt);
            }
        });

        txtconfirm.setForeground(new java.awt.Color(93, 98, 101));
        txtconfirm.setHorizontalAlignment(javax.swing.JTextField.CENTER);
        txtconfirm.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                txtconfirmMouseClicked(evt);
            }
        });

        cmdOK.setBackground(new java.awt.Color(42, 174, 17));
        cmdOK.setForeground(new java.awt.Color(63, 63, 63));
        cmdOK.setText("OK");
        cmdOK.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                cmdOKActionPerformed(evt);
            }
        });

        cmdCancel.setBackground(new java.awt.Color(235, 23, 30));
        cmdCancel.setForeground(new java.awt.Color(63, 63, 63));
        cmdCancel.setText("CANCEL");
        cmdCancel.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                cmdCancelActionPerformed(evt);
            }
        });

        cmdClose.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        cmdClose.setIcon(new javax.swing.ImageIcon(getClass().getResource("/Icons/close (2).png"))); // NOI18N
        cmdClose.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                cmdCloseMouseClicked(evt);
            }
        });

        javax.swing.GroupLayout panelRound1Layout = new javax.swing.GroupLayout(panelRound1);
        panelRound1.setLayout(panelRound1Layout);
        panelRound1Layout.setHorizontalGroup(
            panelRound1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, panelRound1Layout.createSequentialGroup()
                .addGap(0, 0, Short.MAX_VALUE)
                .addComponent(cmdClose, javax.swing.GroupLayout.PREFERRED_SIZE, 32, javax.swing.GroupLayout.PREFERRED_SIZE))
            .addGroup(panelRound1Layout.createSequentialGroup()
                .addGroup(panelRound1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(panelRound1Layout.createSequentialGroup()
                        .addGap(107, 107, 107)
                        .addComponent(cmdOK, javax.swing.GroupLayout.PREFERRED_SIZE, 92, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(110, 110, 110)
                        .addComponent(cmdCancel, javax.swing.GroupLayout.PREFERRED_SIZE, 92, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addGroup(panelRound1Layout.createSequentialGroup()
                        .addGap(27, 27, 27)
                        .addGroup(panelRound1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(lbMessage, javax.swing.GroupLayout.PREFERRED_SIZE, 478, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addGroup(panelRound1Layout.createSequentialGroup()
                                .addGroup(panelRound1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING, false)
                                    .addComponent(lbconfirmPass, javax.swing.GroupLayout.Alignment.LEADING, javax.swing.GroupLayout.DEFAULT_SIZE, 199, Short.MAX_VALUE)
                                    .addComponent(lbnewPass, javax.swing.GroupLayout.Alignment.LEADING, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
                                .addGap(56, 56, 56)
                                .addGroup(panelRound1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                                    .addComponent(txtnewPass, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                                    .addComponent(txtconfirm, javax.swing.GroupLayout.DEFAULT_SIZE, 175, Short.MAX_VALUE)))
                            .addComponent(lbTitle, javax.swing.GroupLayout.PREFERRED_SIZE, 478, javax.swing.GroupLayout.PREFERRED_SIZE))))
                .addContainerGap(27, Short.MAX_VALUE))
        );
        panelRound1Layout.setVerticalGroup(
            panelRound1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(panelRound1Layout.createSequentialGroup()
                .addComponent(cmdClose, javax.swing.GroupLayout.PREFERRED_SIZE, 32, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(39, 39, 39)
                .addComponent(lbTitle, javax.swing.GroupLayout.PREFERRED_SIZE, 34, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(76, 76, 76)
                .addComponent(lbMessage, javax.swing.GroupLayout.PREFERRED_SIZE, 24, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(18, 18, 18)
                .addGroup(panelRound1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(lbnewPass, javax.swing.GroupLayout.PREFERRED_SIZE, 36, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(txtnewPass, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addGroup(panelRound1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(lbconfirmPass, javax.swing.GroupLayout.PREFERRED_SIZE, 41, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(txtconfirm, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(18, 18, 18)
                .addGroup(panelRound1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(cmdOK, javax.swing.GroupLayout.PREFERRED_SIZE, 35, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(cmdCancel, javax.swing.GroupLayout.PREFERRED_SIZE, 35, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addContainerGap(25, Short.MAX_VALUE))
        );

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, layout.createSequentialGroup()
                .addContainerGap()
                .addComponent(panelRound1, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addContainerGap())
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, layout.createSequentialGroup()
                .addContainerGap()
                .addComponent(panelRound1, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addContainerGap())
        );

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void cmdCancelActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_cmdCancelActionPerformed
        // TODO add your handling code here:
        closeMenu();
    }//GEN-LAST:event_cmdCancelActionPerformed

    private void cmdOKActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_cmdOKActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_cmdOKActionPerformed

    private void cmdCloseMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_cmdCloseMouseClicked
        closeMenu();
    }//GEN-LAST:event_cmdCloseMouseClicked

    private void txtnewPassMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_txtnewPassMouseClicked
        if (txtnewPass.getSuffixIcon().equals(ihide)) {
            txtnewPass.setSuffixIcon(ishow);
            txtnewPass.setEchoChar((char) 0);

        } else {
            txtnewPass.setSuffixIcon(ihide);
            txtnewPass.setEchoChar(def);
        }
    }//GEN-LAST:event_txtnewPassMouseClicked

    private void txtconfirmMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_txtconfirmMouseClicked
        if (txtconfirm.getSuffixIcon().equals(ihide)) {
            txtconfirm.setSuffixIcon(ishow);
            txtconfirm.setEchoChar((char) 0);

        } else {
            txtconfirm.setSuffixIcon(ihide);
            txtconfirm.setEchoChar(def);
        }
    }//GEN-LAST:event_txtconfirmMouseClicked
    private void closeMenu() {
    if (animator.isRunning()) {
        animator.stop();
    }
    show = false;
    animator.start();
}

    public void paintComponent(Graphics g) {
    Graphics2D g2 = (Graphics2D) g;
    g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
    GradientPaint gp = new GradientPaint(0, 0, Color.decode("#516395"), 0, getHeight(), Color.decode("#614385"));
    g2.setPaint(gp);
    g2.fillRoundRect(0, 0, getWidth(), getHeight(), 15, 15);
    g2.fillRect(0, 0, getWidth(), getHeight());
    super.paintComponents(g);
}

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private BCRestaurant.View.Swing.ButtonOutLine cmdCancel;
    private javax.swing.JLabel cmdClose;
    private BCRestaurant.View.Swing.ButtonOutLine cmdOK;
    private javax.swing.JLabel lbMessage;
    private javax.swing.JLabel lbTitle;
    private javax.swing.JLabel lbconfirmPass;
    private javax.swing.JLabel lbnewPass;
    private BCRestaurant.View.Swing.PanelRound panelRound1;
    private BCRestaurant.View.Swing.MyPasswordField txtconfirm;
    private BCRestaurant.View.Swing.MyPasswordField txtnewPass;
    // End of variables declaration//GEN-END:variables
}
