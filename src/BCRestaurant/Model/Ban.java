/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package BCRestaurant.Model;





/**
 *
 * @author ADMIN
 */
public class Ban {

    public Ban() {
    }

    public Ban(int ID, String name, String status) {
        this.ID = ID;
        this.name = name;
        this.status = status;
    }

    public int getID() {
        return ID;
    }

    public void setID(int ID) {
        this.ID = ID;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }
    
    
    private int ID;
    private String name;
    private String status;
    
}
