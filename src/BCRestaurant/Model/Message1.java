/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package BCRestaurant.Model;

/**
 *
 * @author ADMIN
 */
public class Message1 {
    boolean success; 
    String message; 

    public Message1(boolean success, String message) {
        this.success = success;
        this.message = message;
    }

    public Message1() {
    }

    public boolean isSuccess() {
        return success;
    }

    public String getMessage() {
        return message;
    }

    public void setSuccess(boolean success) {
        this.success = success;
    }

    public void setMessage(String message) {
        this.message = message;
    }
    
}
