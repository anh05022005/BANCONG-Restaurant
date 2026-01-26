/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package BCRestaurant.Controller.Service;

import BCRestaurant.Controller.Connection.DatabaseConnection;
import BCRestaurant.Model.Login;
import BCRestaurant.Model.NguoiDung;
import java.sql.Connection;
import java.sql.SQLException;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.text.SimpleDateFormat;
import java.util.Date;
/**
 *
 * @author ADMIN
 */
public class ServiceUser {
    private final Connection con;
    public ServiceUser(){
        con = DatabaseConnection.getInstance().getConnection();
    }
    
    /*
        Kiểm tra thông tin đăng nhập
        Trả về : null <- Nếu Thông tin đăng nhập sai
                 ModelNguoiDung <- Nếu thông tin đăng nhập đúng
    */
    public NguoiDung login(Login login) throws SQLException {
        NguoiDung user = null;
        String sql = "SELECT * FROM NGUOIDUNG WHERE EMAIL=? AND MATKHAU=? FETCH FIRST 1 ROWS ONLY";
        PreparedStatement p =con.prepareStatement(sql);
        p.setString(1, login.getEmail());
        p.setString(2, login.getPassword());
        ResultSet r = p.executeQuery();
        if(r.next()){
            int UserID= r.getInt("ID_ND");
            String email=r.getString("Email");
            String password=r.getString("Matkhau");
            String role=r.getString("Vaitro");
            user=new NguoiDung(UserID,email,password,role);
        }
        r.close();
        p.close();
        return user;
    } 
    /*
        Phần đăng ký , sau khi đăng ký thành công:
        Thêm thông tin Người dùng gồm email, mật khẩu, verifycode với
          Vai trò mặc định là 'Nhan vien' xuống bảng NguoiDung.
    */
    public void insertUser(NguoiDung user)throws SQLException{
        //Lấy ID của User tiếp theo 
        PreparedStatement p1=con.prepareStatement("SELECT MAX(ID_ND) as ID_ND FROM NguoiDung");
        ResultSet r= p1.executeQuery();
        r.next();
        int userID=r.getInt("ID_ND")+1;
        
        //Thêm Người Dùng
        String sql_ND = "INSERT INTO NguoiDung (ID_ND,Email, MatKhau,Vaitro) VALUES (?,?, ?,'Nhan Vien')";
        PreparedStatement p=con.prepareStatement(sql_ND);
        p.setInt(1, userID);
        p.setString(2, user.getEmail());
        p.setString(3, user.getPassword());
        p.execute();
        
        r.close();
        p.close();
        p1.close();
        
        user.setUserID(userID);
        user.setRole("Nhan Vien");
    }
    
    /*
        Kiểm tra Email đã tồn tại trong hệ thống hay chưa
        Trả về : True <- Nếu tồn tại
                 False <- Nếu chưa tồn tại
    */
    public boolean checkDuplicateEmail(String email) throws SQLException{
        boolean duplicate=false;
        String sql="SELECT * FROM NguoiDung WHERE Email=? FETCH FIRST 1 ROWS ONLY";
        PreparedStatement p = con.prepareStatement(sql);
        p.setString(1, email);
        ResultSet r=p.executeQuery();
        if(r.next()){
            duplicate=true;
        }
        r.close();
        p.close();
        return duplicate;
    }
    /*
        Sau khi Hoàn tất xác minh tài khoản:
        1.Cập nhật VerifyCode= '' và Trangthai của Người dùng thành Verified
        2. Thêm mới một nhân viên vào bảng NhanVien với các thông tin:
        - Tên NV : lấy từ phần đăng ký
        - Ngày tham gia: ngày hiện tại đăng ký
        - ID_ND lấy từ Người dùng vừa tạo    
    */
    public void doneVerify(int userID,String name) throws SQLException{
        //Lấy id của Nhân viên tiếp theo
        int id=0;
        String sql_ID="SELECT MAX(ID_NV) as ID FROM NhanVien";
        PreparedStatement p_id = con.prepareStatement(sql_ID);
        ResultSet r=p_id.executeQuery();
        if(r.next()){
            id=r.getInt("ID")+1;
        }
            //Thêm NV mới
        SimpleDateFormat simpleDateFormat = new SimpleDateFormat("dd-MM-YYYY");
        String sql_KH="INSERT INTO NhanVien (ID_NV,TenNV, NgayVL,Chucvu,ID_ND) VALUES (?,?,to_date(?, 'DD-MM-YYYY'),'Nhan Vien',?)";
        PreparedStatement p2=con.prepareStatement(sql_KH);
        p2.setInt(1, id);
        p2.setString(2, name);
        p2.setString(3, simpleDateFormat.format(new Date()));
        p2.setInt(4, userID);
        p2.execute();
        
        p_id.close();
        p2.close(); 
    }
   
    //Thay đổi mật khẩu tài khoản
    public void changePassword(int userID,String newPass) throws SQLException{
        String sql="UPDATE NguoiDung SET MatKhau = ? WHERE ID_ND = ?";
        PreparedStatement p=con.prepareStatement(sql);
        p.setString(1, newPass);
        p.setInt(2, userID);
        p.execute();
        p.close();
    }
    
    public boolean isStrictValid (String input) {
        return input != null && !input.trim().isEmpty() && !input.contains(" ");
}
     public boolean isStrictValid1 (String input) {
        return input != null && !input.trim().isEmpty();
}
}
