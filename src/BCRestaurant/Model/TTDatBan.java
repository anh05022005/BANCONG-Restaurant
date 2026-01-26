/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package BCRestaurant.Model;

/**
 *
 * @author ADMIN
 */
public class TTDatBan {
    private int ID;
    private String TenKH;
    private String SdtKH;
    private String Ngay;
    private String Khunggio;
    private String Trangthai;

    public TTDatBan() {
    }

    public TTDatBan(int ID, String TenKH, String SdtKH, String Ngay, String Khunggio, String Trangthai) {
        this.ID = ID;
        this.TenKH = TenKH;
        this.SdtKH = SdtKH;
        this.Ngay = Ngay;
        this.Khunggio = Khunggio;
        this.Trangthai = Trangthai;
    }

    public int getID() {
        return ID;
    }

    public void setID(int ID) {
        this.ID = ID;
    }

    public String getTenKH() {
        return TenKH;
    }

    public void setTenKH(String TenKH) {
        this.TenKH = TenKH;
    }

    public String getSdtKH() {
        return SdtKH;
    }

    public void setSdtKH(String SdtKH) {
        this.SdtKH = SdtKH;
    }

    public String getNgay() {
        return Ngay;
    }

    public void setNgay(String Ngay) {
        this.Ngay = Ngay;
    }

    public String getKhunggio() {
        return Khunggio;
    }

    public void setKhunggio(String Khunggio) {
        this.Khunggio = Khunggio;
    }

    public String getTrangthai() {
        return Trangthai;
    }

    public void setTrangthai(String Trangthai) {
        this.Trangthai = Trangthai;
    }

    
}
