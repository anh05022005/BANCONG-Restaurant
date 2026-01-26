/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package BCRestaurant.Model;

/**
 *
 * @author ADMIN
 */
public class CTHD {

    public int getID_HD() {
        return ID_HD;
    }

    public int getID_MonAn() {
        return ID_MonAn;
    }

    public String getTenMonAn() {
        return tenMonAn;
    }

    public int getSoluong() {
        return soluong;
    }

    public int getThanhTien() {
        return thanhTien;
    }

    public CTHD() {
    }
    

    public CTHD(int ID_HD, int ID_MonAn, String tenMonAn, int soluong, int thanhTien) {
        this.ID_HD = ID_HD;
        this.ID_MonAn = ID_MonAn;
        this.tenMonAn = tenMonAn;
        this.soluong = soluong;
        this.thanhTien = thanhTien;
    }

    public void setID_HD(int ID_HD) {
        this.ID_HD = ID_HD;
    }

    public void setID_MonAn(int ID_MonAn) {
        this.ID_MonAn = ID_MonAn;
    }

    public void setTenMonAn(String tenMonAn) {
        this.tenMonAn = tenMonAn;
    }

    public void setSoluong(int soluong) {
        this.soluong = soluong;
    }

    public void setThanhTien(int thanhTien) {
        this.thanhTien = thanhTien;
    }
    
    
    private int ID_HD;
    private int ID_MonAn;
    private String tenMonAn;
    private int soluong;
    private int thanhTien;
}
