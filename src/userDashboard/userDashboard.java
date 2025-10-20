
package userDashboard;

import config.config;
import main.main;

public class userDashboard {



    public void addUser(){

        System.out.println("Add User Name:");
        String name = main.input.next();

        System.out.println("Enter user email");
        String email = main.input.next();

        System.out.println("Enter Password");
        String pass = main.input.next();

        System.out.println("Choose role (1. Admin 2. Cashier):");
        int chooseRole = main.input.nextInt();

        String role = "";
        if(chooseRole == 1){
            role = "Admin";
        }else {
            role = "Cashier";
        }

        config con = new config();
        String sql = "INSERT INTO tbl_user(c_name, c_email, c_pass, c_role, c_status)VALUES (?, ?, ?, ?, ?)";
        con.addRecord(sql, name, email, pass, role, "Pending");

    }
    public void viewUser(){

        config con = new config();
        String spaQuery = "SELECT * FROM tbl_user";
        String[] spaHeaders = {"ID","NAME", "EMAIL", "PASSWORD", "ROLE", "STATUS"};
        String[] spaColums = {"c_id", "c_name", "c_email", "c_pass", "c_role", "c_status" };
        
        con.viewRecords(spaQuery, spaHeaders, spaColums);

    }
    public void updateUser(){
        
        System.out.println("Enter ID to Update:");
        int uid = main.input.nextInt();
        
        System.out.println("Add user Name:");
        String name = main.input.nextLine();
        
        System.out.println("Add user Email:");
        String email = main.input.nextLine();
        
        System.out.println("Add Password:");
        String pass = main.input.nextLine();
        
        config con = new config();
        String sqlUpdate = "UPDATE tbl_user SET c_name = ?, c_email, c_pass = ? WHERE c_id = ?";
        con.updateRecord(sqlUpdate, name, email, pass, uid);
        
        
        
    }
    public void deleteUser(){
        System.out.println("Enter id to delete:");
        int did = main.input.nextInt();
        
         config con = new config();
         String sqlDelete = "DELETE FROM tbl_user WHERE c_id = ?";
         con.deleteRecord(sqlDelete, did);
        
    }
    public void approveUser(){
        System.out.println("Enter id to Approve:");
        int id = main.input.nextInt();
        
         config con = new config();
         String sqlUpdate = "UPDATE tbl_user SET c_status = ? WHERE c_id = ?";
         con.updateRecord(sqlUpdate, "Approve", id);
    }

}
