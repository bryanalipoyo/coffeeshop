
package Authentication;

import config.config;
import main.main;

public class Authentication {
    
    public void register(){
        
        config con = new config();
        
        System.out.println("Add user name:");
        String name = main.input.next();

        System.out.println("Enter user Email:");
        String email = main.input.next();
        
        while(true){
            String qry = "SELECT * FROM tbl_user WHERE c_name = ?";
            java.util.List<java.util.Map<String, Object>> result = con.fetchRecords(qry, name);

            if (result.isEmpty()) {
                break;
            } else {
                System.out.print("Email already exists, Enter other Email: ");
                name = main.input.next();
            }
        }

        System.out.println("Enter Password:");
        String pass = main.input.next();

        System.out.println("Choose Role(1. Admin, 2. Cashier):");
        int chooseRole = main.input.nextInt();
         while(true){
            String qry = "SELECT * FROM tbl_user WHERE c_email = ?";
            java.util.List<java.util.Map<String, Object>> result = con.fetchRecords(qry, email);

            if (result.isEmpty()) {
                break;
            } else {
                System.out.print("Email already exists, Enter other Email: ");
                email = main.input.next();
            }
        }

        String role = "";
        
        if(chooseRole==1){
            role = "Admin";
        }else{
            role = "Cashier";
        }
        
        String hash = con.hashPassword(pass);
        
        String sql = "INSERT INTO tbl_user (c_name, c_email, c_pass, c_role, c_status)VALUES(?, ?, ?, ?, ?)";
        con.addRecord(sql, name, email, hash, role, "Pending");
        
        
        
    }
    public void login(){
        
        System.out.print("Enter Email:");
        String email = main.input.next();
        
        
        System.out.print("Enter Password:");
        String pass = main.input.next();

        config con = new config();
        String role = con.login(email, pass);
        
        
        
        if (role != null){
            if (role.equalsIgnoreCase("Admin")){
                main.adminDashboard();
            }else{
                main.cashierDashboard();
            }
            
            
        }
        
        
    }
    
    
}
