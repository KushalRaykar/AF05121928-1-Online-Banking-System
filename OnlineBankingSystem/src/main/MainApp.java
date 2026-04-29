package main;

import java.util.Scanner;
import dao.UserDAO;
import service.BankService;
import model.User;

public class MainApp {
    public static void main(String[] args) throws Exception {

        Scanner sc = new Scanner(System.in);
        UserDAO userDAO = new UserDAO();
        BankService service = new BankService();

        while (true) {
        	System.out.println("\n===========================");
        	System.out.println("     ONLINE BANKING");
        	System.out.println("===========================");
        	System.out.println("1. Register");
        	System.out.println("2. Login");
        	System.out.println("3. Exit");
        	System.out.println("===========================");
        	System.out.print("Enter choice: ");
            int ch = sc.nextInt();

            if (ch == 1) {
                System.out.print("Name: ");
                String name = sc.next();
                System.out.print("Email: ");
                String email = sc.next();
                System.out.print("Password: ");
                String pass = sc.next();

                userDAO.createUser(new User(name, email, pass));
            }

            else if (ch == 2) {
                System.out.print("Email: ");
                String email = sc.next();
                System.out.print("Password: ");
                String pass = sc.next();

                User user = userDAO.login(email, pass);

                if (user != null) {
                    int id = user.getId();

                    while (true) {
                    	System.out.println("\n===== USER MENU =====");
                    	System.out.println("3. Deposit");
                    	System.out.println("4. Withdraw");
                    	System.out.println("5. Transfer");
                    	System.out.println("6. Check Balance");
                    	System.out.println("7. Transaction History");
                    	System.out.println("8. Update Account");
                    	System.out.println("9. Delete Account");
                    	System.out.println("10. Logout");
                    	System.out.print("Enter choice: ");
                        int c = sc.nextInt();

                        if (c == 3) {
                            System.out.print("Amount: ");
                            service.deposit(id, sc.nextDouble());
                        } else if (c == 4) {
                            System.out.print("Amount: ");
                            service.withdraw(id, sc.nextDouble());
                        } else if (c == 5) {
                            System.out.print("To ID: ");
                            int to = sc.nextInt();
                            System.out.print("Amount: ");
                            service.transfer(id, to, sc.nextDouble());
                        } else if (c == 6) {
                            System.out.println("Balance: " + userDAO.getBalance(id));
                        } else if (c == 7) {
                            new dao.TransactionDAO().showTransactions(id);
                        } else if (c == 8) {
                            System.out.print("New Email: ");
                            String em = sc.next();
                            System.out.print("New Password: ");
                            String pw = sc.next();
                            userDAO.updateUser(id, em, pw);
                        } else if (c == 9) {
                            userDAO.deleteUser(id);
                            break;
                        } else if (c == 10) break;
                    }
                } else {
                    System.out.println("Invalid Login!");
                }
            }

            else break;
        }
    }
}