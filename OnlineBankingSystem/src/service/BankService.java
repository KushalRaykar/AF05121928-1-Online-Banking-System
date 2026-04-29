package service;

import dao.UserDAO;
import dao.TransactionDAO;
import model.User;

public class BankService {

    UserDAO userDAO = new UserDAO();
    TransactionDAO txnDAO = new TransactionDAO();

    public void deposit(int userId, double amt) throws Exception {
        double bal = userDAO.getBalance(userId);
        userDAO.updateBalance(userId, bal + amt);
        txnDAO.addTransaction(userId, "DEPOSIT", amt);
    }

    public void withdraw(int userId, double amt) throws Exception {
        double bal = userDAO.getBalance(userId);

        if (bal >= amt) {
            userDAO.updateBalance(userId, bal - amt);
            txnDAO.addTransaction(userId, "WITHDRAW", amt);
        } else {
            System.out.println("Insufficient Balance!");
        }
    }

    public void transfer(int fromId, int toId, double amt) throws Exception {
        double bal = userDAO.getBalance(fromId);

        if (bal >= amt) {
            userDAO.updateBalance(fromId, bal - amt);
            double toBal = userDAO.getBalance(toId);
            userDAO.updateBalance(toId, toBal + amt);

            txnDAO.addTransaction(fromId, "TRANSFER", amt);
        } else {
            System.out.println("Insufficient Balance!");
        }
    }
}