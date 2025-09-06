package dao;

import model.Account;

import java.io.*;
import java.util.*;

public class AccountDAO {
    private final String FILE_PATH = "data/accounts.txt";

    public AccountDAO() {
        File file = new File(FILE_PATH);
        if (!file.exists()) {
            try {
                file.getParentFile().mkdirs();
                file.createNewFile();
            } catch (IOException e) {
                System.out.println("Error creating accounts file.");
            }
        }
    }

    public List<Account> getAllAccounts() {
        List<Account> accounts = new ArrayList<>();
        try (BufferedReader br = new BufferedReader(new FileReader(FILE_PATH))) {
            String line;
            while ((line = br.readLine()) != null) {
                accounts.add(Account.fromString(line));
            }
        } catch (IOException e) {
            System.out.println("Error reading accounts file.");
        }
        return accounts;
    }

    public void saveAllAccounts(List<Account> accounts) {
        try (BufferedWriter bw = new BufferedWriter(new FileWriter(FILE_PATH))) {
            for (Account acc : accounts) {
                bw.write(acc.toString());
                bw.newLine();
            }
        } catch (IOException e) {
            System.out.println("Error saving accounts.");
        }
    }

    public Account findAccount(String accNum, String pin) {
        for (Account acc : getAllAccounts()) {
            if (acc.getAccountNumber().equals(accNum) && acc.getPin().equals(pin)) {
                return acc;
            }
        }
        return null;
    }

    public void updateAccount(Account updatedAcc) {
        List<Account> accounts = getAllAccounts();
        for (int i = 0; i < accounts.size(); i++) {
            if (accounts.get(i).getAccountNumber().equals(updatedAcc.getAccountNumber())) {
                accounts.set(i, updatedAcc);
                break;
            }
        }
        saveAllAccounts(accounts);
    }
}
