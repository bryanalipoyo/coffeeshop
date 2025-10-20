
package order;

import config.config;
import java.util.Scanner;
import static main.main.input;


public class order {

    public void addOrder(){
        Scanner input = new Scanner(System.in);
        String coffee = null, sizes = null;
        
        
        System.out.println("Enter Customer Name:");
        String name = input.nextLine();
        input.nextLine();
         
        
        
        System.out.println("---COFFEE TYPE---");
        System.out.println("1. Hot");
        System.out.println("2. Cold");
        System.out.println("Enter Coffee Type:");
        String type = input.nextLine();
            
            switch (type){
                case "1":
                    coffee = "Hot";
                    break;
                case "2":
                    coffee = "Cold";
                    break;
            }
        
        System.out.println("---COFFEE SIZE---");
        System.out.println("1.Small");
        System.out.println("2.Medium");
        System.out.println("3.Large");
        System.out.println("Enter Coffee Size:");
        String size = input.nextLine();
        
         switch (size){
                case "1":
                    sizes = "small";
                    break;
                case "2":
                    sizes = "medium";
                    break;
                case "3":
                    sizes = "Large";
                    break;
            }
           
   
           
           config con = new config();
           
           String sql = "INSERT INTO tbl_coffeesystem(cname, coffeetype, coffeesize)VALUES(?,?,?)";
           con.addRecord(sql, name, coffee, sizes);
           
        
        
    
    
    }
    public void viewOrder(){
         
        String votersQuery = "SELECT * FROM tbl_coffeesystem";
        String[] votersHeaders = {"ID", "NAME", "TYPE", "SIZE"};
        String[] votersColumns = {"cid", "cname", "coffeetype", "coffeesize"};
        config con = new config();
        con.viewRecords(votersQuery, votersHeaders, votersColumns);
        
        
        
        
        
    }
    public void updateOrder(){
        String coffee = null, sizes = null;
        System.out.println("Enter id to Update:");
        int id = input.nextInt();
        
        
           
        System.out.println("Enter New Customer Name:");
           String name = input.nextLine();
           
           
        System.out.println("---COFFEE TYPE---");
        System.out.println("1. Hot");
        System.out.println("2. Cold");
        System.out.println("Enter Coffee Type:");
        String type = input.nextLine();
            
            switch (type){
                case "1":
                    coffee = "Hot";
                    break;
                case "2":
                    coffee = "Cold";
                    break;
            }   
            
        System.out.println("---COFFEE SIZE---");
        System.out.println("1.Small");
        System.out.println("2.Medium");
        System.out.println("3.Large");
        System.out.println("Enter Coffee Size:");
        String size = input.nextLine();
 
        
           
            switch (size){
                case "1":
                    sizes = "small";
                    break;
                case "2":
                    sizes = "Medium";
                    break;
                 case "3":
                    sizes = "Large";
                    break;
            }   
        
            config con = new config();
            String sqlUpdate = "UPDATE tbl_coffeesystem SET cname = ?, coffeetype = ?, coffeesize = ? WHERE cid = ?";
            con.updateRecord(sqlUpdate ,name ,coffee ,sizes ,id);
            
            
        
        
       
        
    }
    public void deleteOrder(){
        System.out.println("Enter id to Delete");
        int id = input.nextInt();
        
        config con = new config();
           String sqlDelete = "DELETE FROM tbl_coffeesystem WHERE cid = ?";
           con.deleteRecord(sqlDelete, id);
        
        
    }

  
}
