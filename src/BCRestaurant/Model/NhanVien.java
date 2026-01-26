/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package BCRestaurant.Model;

/**
 *
 * @author ADMIN
 */
public class NhanVien {
    private int id_NV;
    private String tenNV;
    private String ngayVL;
    private String chucvu;
    
    public NhanVien() {
    }

    public NhanVien(int id_NV, String tenNV, String ngayVL, String chucvu) {
        this.id_NV = id_NV;
        this.tenNV = tenNV;
        this.ngayVL = ngayVL;
        this.chucvu = chucvu;
    }

    public int getId_NV() {
        return id_NV;
    }

    public String getTenNV() {
        return tenNV;
    }

    public String getNgayVL() {
        return ngayVL;
    }

    public String getChucvu() {
        return chucvu;
    }

    public void setId_NV(int id_NV) {
        this.id_NV = id_NV;
    }

    public void setTenNV(String tenNV) {
        this.tenNV = tenNV;
    }

    public void setNgayVL(String ngayVL) {
        this.ngayVL = ngayVL;
    }

    public void setChucvu(String chucvu) {
        this.chucvu = chucvu;
    }
    
}
