package bankapp;

import java.util.ArrayList;
import java.util.List;

public class Bank {

    private final String name;
    List<Account> accounts = new ArrayList<>();


    public Bank(String name) {
        this.name = name;
    }

    public String getBankName() {
        return this.name;
    }

    public void createAccount(String name, String phoneNumber, String pin) {
        validateAccountCreation(phoneNumber);
        Account account = new Account(name, phoneNumber, pin);
        accounts.add(account);
    }

    public Account getAccountByPhoneNumber(String phoneNumber){
        for(Account account : accounts) {
            if(account.getPhoneNumber().equals(phoneNumber)) return account;
        }throw new IllegalArgumentException("Account Not Found");
    }

    public void initiateTransfer(String sendersAccount, String recipientAccount, String senderPin, int amount) {
            getAccountByCustomerAccountNumber(sendersAccount).withdrawFund(amount, senderPin);
            getAccountByCustomerAccountNumber(recipientAccount).depositFund(amount);
    }

    private void validateAccountCreation(String phoneNumber) {
        for(Account account : accounts) {
            if(account.getPhoneNumber().equals(phoneNumber)) throw new IllegalArgumentException("Account Already Exist");
        }
    }

    private Account getAccountByCustomerAccountNumber(String accountNumber) {
        for(Account account : accounts) {
            if(account.getAccountNumber().equals(accountNumber)) return account;
        }throw new IllegalArgumentException("Account Not Found");
    }
}
