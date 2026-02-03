package accountapp;

public class Account {

    private final int PIN;
    private double balance;

    public Account(int pin) {
        this.PIN = pin;

    }

    private boolean pinIsValid(int pin) {
        return PIN == pin;
    }

    public void depositFund(int amount){
       if(amount > 0){balance +=amount;}
    }

    public void withdrawFund(int amount, int pin){
        if(amount < balance && amount >0 && pinIsValid(pin)){
            this.balance -= amount;
        }
    }

    public double getBalance(int pin){
        if(pinIsValid(pin)) {
            return balance;
        }
        return 0;
    }
}



