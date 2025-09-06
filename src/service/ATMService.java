package service;

import dao.AccountDAO;
import model.Account;

public class ATMService {
    private AccountDAO dao = new AccountDAO();

    public Account authenticate(String accNum, String pin) {
        return dao.findAccount(accNum, pin);
    }

    public double checkBalance(Account acc) {
        return acc.getBalance();
    }

    public boolean deposit(Account acc, double amount) {
        if (amount <= 0) return false;
        acc.setBalance(acc.getBalance() + amount);
        dao.updateAccount(acc);
        return true;
    }

    public boolean withdraw(Account acc, double amount) {
        if (amount <= 0 || amount > acc.getBalance()) return false;
        acc.setBalance(acc.getBalance() - amount);
        dao.updateAccount(acc);
        return true;
    }

    public boolean changePin(Account acc, String newPin) {
        if (newPin.length() != 4 || !newPin.matches("\\d{4}")) return false;
        acc.setPin(newPin);
        dao.updateAccount(acc);
        return true;
    }
}
