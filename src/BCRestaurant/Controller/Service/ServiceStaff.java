/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package BCRestaurant.Controller.Service;

import BCRestaurant.Controller.Connection.DatabaseConnection;
import BCRestaurant.Model.CTHD;
import BCRestaurant.Model.MonAn;
import BCRestaurant.Model.Ban;
import BCRestaurant.Model.NhanVien;
import BCRestaurant.Model.HoaDon;
import BCRestaurant.Model.TTDatBan;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import javax.swing.ImageIcon;



/**
 *
 * @author ADMIN
 */
public class ServiceStaff {
    private final Connection con;

    //Connect tới DataBase       
    public ServiceStaff() {
        con = DatabaseConnection.getInstance().getConnection();
    }

    //Lấy thông tin nhân viên từ ID người dùng
    public NhanVien getStaff(int userID) throws SQLException {
        NhanVien data = null;
        String sql = "SELECT ID_NV, TenNV, to_char(NgayVL, 'dd-mm-yyyy') AS Ngay,Chucvu FROM NhanVien WHERE ID_ND=?";
        PreparedStatement p = con.prepareStatement(sql);
        p.setInt(1, userID);
        ResultSet r = p.executeQuery();
        while (r.next()) {
            int id_NV = r.getInt("ID_NV");
            String tenNV = r.getString("TenNV");
            String ngayVL = r.getString("Ngay");
            String chucvu = r.getString("Chucvu");
            data = new NhanVien(id_NV, tenNV, ngayVL, chucvu);
        }
        r.close();
        p.close();
        return data;
    }
    public void reNameStaff(NhanVien data) throws SQLException {
        String sql = "UPDATE NhanVien SET TenNV=? WHERE ID_NV=?";
        PreparedStatement p = con.prepareStatement(sql);
        p.setString(1, data.getTenNV());
        p.setInt(2, data.getId_NV());
        p.execute();
        p.close();
    }
    //Điều chỉnh trạng thái bàn thành Đã đặt trước sau khi nhân viên xác nhận
    public void setTableReserve(int idBan,String tenKH,String sdtKH, String Ngay, String Khunggio) throws SQLException {
        String checkSql = "SELECT COUNT(*) FROM TTDatBan WHERE ID_Ban = ? AND Ngay = TO_DATE(?, 'dd-MM-yyyy') AND Khunggio = ?";
    PreparedStatement checkStmt = con.prepareStatement(checkSql);
    checkStmt.setInt(1, idBan);
    checkStmt.setString(2, Ngay);
    checkStmt.setString(3, Khunggio);
    
    ResultSet rs = checkStmt.executeQuery();
    rs.next();
    int count = rs.getInt(1);
    rs.close();
    checkStmt.close();

    if (count > 0) {
        // Bản ghi đã tồn tại => Cập nhật
        String updateSql = "UPDATE TTDatBan SET tenKH = ?, SdtKH = ?, Trangthai = 'Da dat truoc' " +
                           "WHERE ID_Ban = ? AND Ngay = TO_DATE(?, 'dd-MM-yyyy') AND Khunggio = ?";
        PreparedStatement updateStmt = con.prepareStatement(updateSql);
        updateStmt.setString(1, tenKH);
        updateStmt.setString(2, sdtKH);
        updateStmt.setInt(3, idBan);
        updateStmt.setString(4, Ngay);
        updateStmt.setString(5, Khunggio);
        updateStmt.executeUpdate();
        updateStmt.close();
    } else {
        // Chưa có => Thêm mới
        String insertSql = "INSERT INTO TTDatBan(ID_Ban, tenKH, SdtKH, Ngay, Khunggio, Trangthai) " +
                           "VALUES (?, ?, ?, TO_DATE(?, 'dd-MM-yyyy'), ?, 'Da dat truoc')";
        PreparedStatement insertStmt = con.prepareStatement(insertSql);
        insertStmt.setInt(1, idBan);
        insertStmt.setString(2, tenKH);
        insertStmt.setString(3, sdtKH);
        insertStmt.setString(4, Ngay);
        insertStmt.setString(5, Khunggio);
        insertStmt.executeUpdate();
        insertStmt.close();
    }
    }

    //Hủy trạng thái bàn đã Đặt trước trước thành Còn trống
    public void CancelTableReserve(int idBan, String Ngay, String Khunggio) throws SQLException {
        String sql = "UPDATE TTDatBan SET Trangthai = 'Con trong' WHERE ID_Ban = ? AND Ngay = TO_DATE(?, 'dd-MM-yyyy') AND Khunggio = ?";
    PreparedStatement p = con.prepareStatement(sql);
    p.setInt(1, idBan);
    p.setString(2, Ngay);
    p.setString(3, Khunggio);
    p.executeUpdate();
    p.close();
    }
    //Tìm hóa đơn có trạng thái Chưa thanh toán  dựa vào mã hóa đơn
    public HoaDon FindHoaDonbyID_HoaDon(HoaDon hd) throws SQLException {
        HoaDon hoadon = null;
        String sql = "SELECT ID_HoaDon,tenKH,sdtKH,ID_Ban,to_char(NgayHD,'dd-mm-yyyy') AS Ngay,Tongtien FROM HoaDon "
                + "WHERE ID_HoaDon=?";
        PreparedStatement p = con.prepareStatement(sql);
        p.setInt(1, hd.getIdHoaDon());
        ResultSet r = p.executeQuery();
        while (r.next()) {
            int idHoaDon = r.getInt(1);
            String tenKH = r.getString(2);
            String sdtKH = r.getString(3);
            int idBan = r.getInt(4);
            String ngayHD = r.getString(4);
            int tongtien = r.getInt(5);

           // hoadon = new HoaDon(idHoaDon, tenKH,sdtKH, idBan, ngayHD, tongtien);
        }
        r.close();
        p.close();
        return hoadon;
    }
    public HoaDon FindHoaDon(int idban,String ngay,String khunggio) throws SQLException {
        HoaDon hoadon = null;
        String sql = "SELECT ID_HoaDon,ID_Ban,to_char(NgayHD,'dd-MM-yyyy') AS Ngay,Tongtien,tenKH,sdtKH,Khunggio FROM HoaDon "
                + "WHERE ID_Ban = ? AND NgayHD = TO_DATE(?, 'dd-MM-yyyy') AND Khunggio = ?";
        PreparedStatement p = con.prepareStatement(sql);
        p.setInt(1, idban);
        p.setString(2,ngay);
        p.setString(3,khunggio);
        ResultSet r = p.executeQuery();
        while (r.next()) {
            int idHoaDon = r.getInt(1);
            int idBan = r.getInt(2);
            String ngayHD = r.getString(3);
            int tongtien = r.getInt(4);
            String tenKH = r.getString(5);
            String sdtKH = r.getString(6);
            String Khunggio = r.getString(7);

            hoadon = new HoaDon(idHoaDon, idBan,tenKH,sdtKH,Khunggio ,ngayHD, tongtien);
        }
        r.close();
        p.close();
        return hoadon;
    }
    //Lấy toàn bộ danh sách Món ăn theo loại Món Ăn
    public ArrayList<MonAn> MenuFood(String type) throws SQLException {
        ArrayList<MonAn> list = new ArrayList<>();
        String sql = "SELECT ID_MonAn,TenMon,DonGia FROM MonAn WHERE Loai=?";
        PreparedStatement p = con.prepareStatement(sql);
        p.setString(1, type);
        ResultSet r = p.executeQuery();
        while (r.next()) {
            int id = r.getInt("ID_MonAn");
            String name = r.getString("TenMon");
            int value = r.getInt("DonGia");
            MonAn data;
            if (id < 56) {
                data = new MonAn(new ImageIcon(getClass().getResource("/Icons/Food/" + type + "/" + id + ".png")), id, name, value, type);
            } else {
                data = new MonAn(new ImageIcon(getClass().getResource("/Icons/Food/Unknown/unknown.jpg")), id, name, value, type);
            }
            list.add(data);
        }
        r.close();
        p.close();
        return list;
    }
    //Lấy danh sách Món ăn theo loại món ăn và thứ tự Tên/Giá tăng dần/Giá giảm dần đang kinh doanh
    public ArrayList<MonAn> MenuFoodOrder(String type, String orderBy) throws SQLException {
        ArrayList<MonAn> list = new ArrayList<>();

        String sql = "SELECT ID_MonAn,TenMon,DonGia FROM MonAn WHERE Loai=?";
        switch (orderBy) {
            case "Tên A->Z" -> {
                sql = "SELECT ID_MonAn,TenMon,DonGia FROM MonAn WHERE Loai=? ORDER BY TenMon";
            }
            case "Giá tăng dần" -> {
                sql = "SELECT ID_MonAn,TenMon,DonGia FROM MonAn WHERE Loai=? ORDER BY DonGia";
            }
            case "Giá giảm dần" -> {
                sql = "SELECT ID_MonAn,TenMon,DonGia FROM MonAn WHERE Loai=? ORDER BY DonGia DESC";
            }
        }
        PreparedStatement p = con.prepareStatement(sql);
        p.setString(1, type);

        ResultSet r = p.executeQuery();
        while (r.next()) {
            int id = r.getInt("ID_MonAn");
            String name = r.getString("TenMon");
            int value = r.getInt("DonGia");
            MonAn data;
            if (id < 56) {
                data = new MonAn(new ImageIcon(getClass().getResource("/Icons/Food/" + type + "/" + id + ".png")), id, name, value, type);
            } else {
                data = new MonAn(new ImageIcon(getClass().getResource("/Icons/Food/Unknown/unknown.jpg")), id, name, value, type);
            }
            list.add(data);
        }
        r.close();
        p.close();
        return list;
    }

    //Lấy toàn bộ danh sách bàn theo tầng
    public ArrayList<Ban> MenuTable(String floor, String Ngay, String Khunggio) throws SQLException {
    ArrayList<Ban> list = new ArrayList<>();
    String sql = """
        SELECT b.ID_Ban, b.TenBan, 'Con trong' AS TrangThai 
        FROM Ban b 
        WHERE b.Vitri = ? 
        AND NOT EXISTS (
            SELECT 1 FROM TTDatBan t 
            WHERE t.ID_Ban = b.ID_Ban 
            AND t.Ngay = TO_DATE(?, 'dd-MM-yyyy')
            AND t.KhungGio = ?
        )
        """;
    PreparedStatement p = con.prepareStatement(sql);
    p.setString(1, floor);
    p.setString(2, Ngay);
    p.setString(3, Khunggio);

    ResultSet r = p.executeQuery();
    while (r.next()) {
        int id = r.getInt("ID_Ban");
        String name = r.getString("TenBan");
        String status = r.getString("TrangThai");
        Ban data = new Ban(id, name, status);
        list.add(data);
    }
    r.close();
    p.close();
    return list;
}
    //Lấy danh sách bàn theo trạng thái bàn Tất cả/Còn trống

    public ArrayList<Ban> MenuTableState(String floor, String Ngay, String Khunggio, String state) throws SQLException {
    ArrayList<Ban> list = new ArrayList<>();

    String baseSql = """
        SELECT Ban.ID_Ban, Ban.TenBan, NVL(TTDatBan.Trangthai, 'Con trong') AS TrangThai 
        FROM Ban 
        LEFT JOIN TTDatBan 
        ON Ban.ID_Ban = TTDatban.ID_Ban 
        AND TTDatBan.Ngay = TO_DATE(?, 'dd-MM-yyyy') 
        AND TTDatBan.KhungGio = ?
        WHERE Ban.Vitri = ?
    """;

    switch (state) {
        case "Còn trống" -> baseSql += " AND (TtDatBan.Trangthai IS NULL OR TtDatBan.Trangthai = 'Con trong')";
        case "Đã đặt trước" -> baseSql += " AND TtDatBan.Trangthai = 'Da dat truoc'";
        // "Tất cả" thì giữ nguyên không thêm điều kiện
    }

    PreparedStatement p = con.prepareStatement(baseSql);
    p.setString(1, Ngay);       // TO_DATE sẽ ép kiểu tại SQL
    p.setString(2, Khunggio);
    p.setString(3, floor);

    ResultSet r = p.executeQuery();
    while (r.next()) {
        int id = r.getInt("ID_Ban");
        String name = r.getString("TenBan");
        String status = r.getString("TrangThai");
        Ban data = new Ban(id, name, status);
        list.add(data);
    }

    r.close();
    p.close();
    return list;
}
        
    /*
        Khi đặt bàn thì tự động thêm mới một hóa đơn với ID_Ban từ tham số 
        Tiền món ăn và Tiền giảm mặc định là 0
     */
    public void InsertHoaDon(Ban table,String ngay,String khunggio,String tenKH, String sdtKH) throws SQLException {
        //Tìm ID_HD tiếp theo
        int idHD=0;
        PreparedStatement p_ID=con.prepareStatement("SELECT MAX(ID_HoaDon) +1 FROM HoaDon");
        ResultSet r_id=p_ID.executeQuery();
        if(r_id.next()){
            idHD=r_id.getInt(1);
        }
        r_id.close();
        p_ID.close();
        //Thêm Hoá Đơn mới
        
        String sql = "INSERT INTO HoaDon(ID_HoaDon,ID_Ban,NgayHD,Tongtien,tenKH,sdtKH,Khunggio)"
                + " VALUES (?,?,to_date(?, 'dd-MM-yyyy'),0,?,?,?)";
        PreparedStatement p = con.prepareStatement(sql);
        p.setInt(1, idHD);
        p.setInt(2, table.getID());
        p.setString(3, ngay);
        p.setString(4, tenKH);
        p.setString(5, sdtKH);
        p.setString(6,khunggio);
        p.execute();
        p.close();

    }
    
    public void DeleteHoaDon(Ban table,String ngay,String khunggio) throws SQLException {
        
        String sql = "DELETE FROM HoaDon WHERE ID_BAN = ? AND NgayHD = TO_DATE(?,'dd-MM-yyyy') AND Khunggio = ? ";
        PreparedStatement p = con.prepareStatement(sql);
        p.setInt(1, table.getID());
        p.setString(2, ngay);
        p.setString(3, khunggio);
        p.execute();
        p.close();

    }
    public void DeleteCTHD(Ban table,String ngay,String khunggio) throws SQLException {
        HoaDon hd = FindHoaDon(table.getID(), ngay, khunggio);
        String sql = "DELETE FROM CTHD WHERE ID_HOADON = ? ";
        PreparedStatement p = con.prepareStatement(sql);
        p.setInt(1, hd.getIdHoaDon());
        p.execute();
        p.close();

    }
    
    //Thêm món ăn mới khách hàng vừa đặt vào CTHD
    public void InsertCTHD(int ID_HoaDon, int ID_MonAn, int soluong) throws SQLException {
        //Kiểm tra món ăn đã có trong CTHD hay chưa, nếu đã có cập nhật số lượng, nếu chưa thì thêm CTHD mới
        String sql = "SELECT 1 FROM CTHD WHERE ID_HoaDon=? AND ID_MonAn=?";
        PreparedStatement p = con.prepareStatement(sql);
        p.setInt(1, ID_HoaDon);
        p.setInt(2, ID_MonAn);
        ResultSet r = p.executeQuery();
        if (r.next()) {
            // Nếu tồn tại 
            String sql_update = "UPDATE CTHD SET SoLuong= ? WHERE ID_HoaDon=? AND ID_MonAn=?";
            PreparedStatement p1 = con.prepareStatement(sql_update);
            p1.setInt(1, soluong);
            p1.setInt(2, ID_HoaDon);
            p1.setInt(3, ID_MonAn);
            p1.execute();
            p1.close();
        } else {
            //Nếu không tồn tại
            String sql_insert = "INSERT INTO CTHD(ID_HoaDon,ID_MonAn,SoLuong) VALUES (?,?,?)";
            PreparedStatement p1 = con.prepareStatement(sql_insert);
            p1.setInt(1, ID_HoaDon);
            p1.setInt(2, ID_MonAn);
            p1.setInt(3, soluong);
            p1.execute();
            p1.close();
        }
        p.close();
        r.close();
    }

    // Lấy danh sách CTHD từ ID_HoaDon
    public ArrayList<CTHD> getCTHD(int ID_HoaDon) throws SQLException {
        ArrayList<CTHD> list = new ArrayList<>();
        String sql = "SELECT ID_HoaDon,CTHD.ID_MonAn, TenMon,SoLuong,Thanhtien FROM CTHD "
                + "JOIN MonAn ON MonAn.ID_MonAn=CTHD.ID_MonAn WHERE ID_HoaDon=? AND SoLuong > 0";
        PreparedStatement p = con.prepareStatement(sql);
        p.setInt(1, ID_HoaDon);
        ResultSet r = p.executeQuery();
        while (r.next()) {
            int ID_HD = r.getInt(1);
            int ID_MonAn = r.getInt(2);
            String tenMonAn = r.getString(3);
            int soluong = r.getInt(4);
            int thanhTien = r.getInt(5);
            CTHD data = new CTHD(ID_HD, ID_MonAn, tenMonAn, soluong, thanhTien);
            list.add(data);
        }
        r.close();
        p.close();
        return list;
    }
    
    public ArrayList<TTDatBan> MenuTTDB() throws SQLException {
        ArrayList<TTDatBan> list = new ArrayList<>();
        String sql = "SELECT ID_Ban, TenKH, SdtKH, to_char(Ngay,'dd-MM-yyyy') AS Ngay, Khunggio, TrangThai FROM TTDatBan WHERE TRANGTHAI = 'Da dat truoc' ORDER BY to_date(Ngay,'dd-MM-yyyy') ASC";
        PreparedStatement p = con.prepareStatement(sql);
        ResultSet r = p.executeQuery();
        while (r.next()) {
            int ID_Ban = r.getInt(1);
            String name = r.getString(2);
            String sdt = r.getString(3);
            String ngay = r.getString(4);
            String khunggio = r.getString(5);
            String trangthai = r.getString(6);
            TTDatBan data = new TTDatBan(ID_Ban, name,sdt, ngay, khunggio,trangthai);
            list.add(data);
        }
        r.close();
        p.close();
        return list;
    }
    public ArrayList<HoaDon> MenuHoaDon() throws SQLException {
        ArrayList<HoaDon> list = new ArrayList<>();
        String sql = "SELECT ID_HoaDon,ID_Ban,to_char(NgayHD,'dd-MM-yyyy') AS Ngay, TenKH, SdtKH, Khunggio, Tongtien FROM HoaDon WHERE Tongtien > 0 ORDER BY to_date(Ngay,'dd-MM-yyyy') ASC";
        PreparedStatement p = con.prepareStatement(sql);
        ResultSet r = p.executeQuery();
        while (r.next()) {
            int ID_hd = r.getInt(1);
            int ID_Ban = r.getInt(2);
            String ngay = r.getString(3);
            String name = r.getString(4);
            String sdt = r.getString(5);
            String khunggio = r.getString(6);
            int tongtien = r.getInt(7);
            HoaDon data = new HoaDon(ID_hd,ID_Ban,name,sdt,khunggio,ngay,tongtien);
            list.add(data);
        }
        r.close();
        p.close();
        return list;
    }
}
