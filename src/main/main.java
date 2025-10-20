
package main;

import Authentication.Authentication;
import config.config;
import java.util.Scanner;
import order.order;
import userDashboard.userDashboard;


public class main {
    
   
    
    public static Scanner input = new Scanner(System.in);
    
    public static void main(String[] args) {
   
        
        Authentication au = new Authentication();
        
        System.out.println("WELCOME TO COFFEESHOP SYSTEM!");
        System.out.println("1. LOGIN");
        System.out.println("2. REGISTER");
        System.out.println("3. EXIT");
        System.out.print("Choose Option:");
        int option = input.nextInt();
        
        switch(option){
            
            case 1:
                au.login();
            break;
            
            case 2:
                au.register();
                break;
            
            
        }
     
        
        
        
    }
        public static void adminDashboard(){
            userDashboard user = new userDashboard();
            
            System.out.println("WELCOME TO ADMIN'S DASHBOARD!");
            System.out.println("1. ADD USER");
            System.out.println("2. VIEW USER");
            System.out.println("3. UPDATE USER"); 
            System.out.println("4. DELETE USER");
            System.out.println("5. APPROVE USER");
            System.out.println("6. BACK");
            System.out.println("Choose an option:");
            int option = input.nextInt();
                
            switch(option){
                
                case 1:
                    user.addUser();
                    break;
                case 2:
                    user.viewUser();
                    break;
                 case 3:
                    user.viewUser();
                    user.updateUser();
                    break;
                  case 4:
                    user.viewUser();
                    user.deleteUser();
                    break;
                     case 5:
                    user.viewUser();
                    user.approveUser();
                    break;
                     case 6:
                    main(null);
                    break;
        
        }
        
        }
        public static void cashierDashboard(){
            
            order or = new order();
            
            System.out.println("WELCOME TO CASHIER'S DASHBOARD!");
              System.out.println("1. Add Order");
              System.out.println("2. View Order");
              System.out.println("3. Update Order");
              System.out.println("4. Delete Order");
              System.out.println("5.Back");
              System.out.println("Choose option:");
              int option = input.nextInt();
              
              switch(option){
                  
                  case 1:
                      or.addOrder();
                      break;
                  case 2:
                      or.viewOrder();
                      break;
                  case 3:
                      or.viewOrder();
                      or.updateOrder();
                      break;
                  case 4:
                      or.viewOrder();
                      or.deleteOrder();
                      break;
                  case 5:
                  main(null);
                      break;
              
              
              

            
            
              }
       
          
            
        }
      
}
