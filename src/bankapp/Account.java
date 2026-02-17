package bankapp;

import java.util.regex.Pattern;

public class Account {

    private String name;
    private final String PIN;
    private int balance;
    private String phoneNumber;
    private String accountNumber;


    public Account(String name,  String phoneNumber, String pin) {
        validatePhoneNumber(phoneNumber);
        validatePin(pin);
        validateName(name);
        this.PIN = pin;
        this.name = name;
        this.phoneNumber = phoneNumber;
        this.accountNumber = getAccountNumber();
    }

    public String getName() {
        return this.name;
    }

    public String getPhoneNumber() {
        return this.phoneNumber;
    }

    public String getAccountNumber() {
        return this.phoneNumber.substring(1);
    }
    private void checkPin(String pin) {
        if(!PIN.equals(pin)) throw new  IllegalArgumentException("Pin Not Valid");
    }

    public void depositFund(int amount){
       if(amount > 0){
           this.balance +=amount;
            return;
       }throw new IllegalArgumentException("Amount must be greater than 0");

    }

    public void withdrawFund(int amount, String pin){
        checkPin(pin);
        if(amount < this.balance && amount >0 ){
            this.balance -= amount;
            return;
        }throw new IllegalArgumentException("Fund amount invalid");
    }

    public int getBalance(String pin){
        checkPin(pin);
         return this.balance;
    }

    private void validatePhoneNumber(String phoneNumber) {
        phoneNumber = phoneNumber.trim();
        if(!Pattern.matches("^(090|091|080|081|070|071)\\d{8}$", phoneNumber))throw new IllegalArgumentException("Invalid phone number");
    }

    private void validatePin(String pin) {
        if(!Pattern.matches("\\d{4}", pin)) throw new IllegalArgumentException("Invalid pin number");
    }

    private void validateName(String name){
        if(!Pattern.matches(".[a-z-A-Z]{3,20}",  name)) throw new IllegalArgumentException("Invalid name");
    }
}



