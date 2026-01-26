/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package BCRestaurant.Model;

import javax.swing.Icon;

/**
 *
 * @author ADMIN
 */
public class MonAn {
    
    private Icon icon;  //Hình ảnh
    private int id;
    private String title; //Tên món ăn 
    private int value; //Đơn giá
    String type;       //Loại món ăn

    public MonAn() {
    }

    public MonAn(Icon icon, int id, String title, int value, String type) {
        this.icon = icon;
        this.id = id;
        this.title = title;
        this.value = value;
        this.type = type;
    }

    public Icon getIcon() {
        return icon;
    }

    public int getId() {
        return id;
    }

    public String getTitle() {
        return title;
    }

    public int getValue() {
        return value;
    }

    public String getType() {
        return type;
    }

    public void setIcon(Icon icon) {
        this.icon = icon;
    }

    public void setId(int id) {
        this.id = id;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public void setValue(int value) {
        this.value = value;
    }

    public void setType(String type) {
        this.type = type;
    }
    
    
}
