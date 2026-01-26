/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package BCRestaurant.Model;

/**
 *
 * @author ADMIN
 */
public class HoaDon {

    private int idHoaDon;
    private int idBan;
    private String tenKH;
    private String sdtKH;
    private String khunggio;
    private String ngayHD;
    private int tongtien;

    public HoaDon() {
    }

    public HoaDon(int idHoaDon, int idBan, String tenKH, String sdtKH, String khunggio, String ngayHD, int tongtien) {
        this.idHoaDon = idHoaDon;
        this.idBan = idBan;
        this.tenKH = tenKH;
        this.sdtKH = sdtKH;
        this.khunggio = khunggio;
        this.ngayHD = ngayHD;
        this.tongtien = tongtien;
    }

    public int getIdHoaDon() {
        return idHoaDon;
    }

    public void setIdHoaDon(int idHoaDon) {
        this.idHoaDon = idHoaDon;
    }

    public int getIdBan() {
        return idBan;
    }

    public void setIdBan(int idBan) {
        this.idBan = idBan;
    }

    public String getTenKH() {
        return tenKH;
    }

    public void setTenKH(String tenKH) {
        this.tenKH = tenKH;
    }

    public String getSdtKH() {
        return sdtKH;
    }

    public void setSdtKH(String sdtKH) {
        this.sdtKH = sdtKH;
    }

    public String getKhunggio() {
        return khunggio;
    }

    public void setKhunggio(String khunggio) {
        this.khunggio = khunggio;
    }

    public String getNgayHD() {
        return ngayHD;
    }

    public void setNgayHD(String ngayHD) {
        this.ngayHD = ngayHD;
    }

    public int getTongtien() {
        return tongtien;
    }

    public void setTongtien(int tongtien) {
        this.tongtien = tongtien;
    }

    
    
    }

    
  
