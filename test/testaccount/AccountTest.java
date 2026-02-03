package testaccount;
import accountapp.Account;


import org.junit.jupiter.api.BeforeEach;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.assertEquals;

public class AccountTest {

    Account customersAccount;

    @BeforeEach
    public void createAccount(){
        customersAccount = new Account(1234);
    }

    @Test
    public void testAccountWithDepositOf_5k(){
        assertEquals(0, customersAccount.getBalance(1234));
        customersAccount.depositFund(1000);
        assertEquals(1000, customersAccount.getBalance(1234));
    }

    @Test
    public void testWithDepositOfNegative_5000k(){
        assertEquals(0, customersAccount.getBalance(1234));
        customersAccount.depositFund(-5000);
        assertEquals(0, customersAccount.getBalance(1234));
    }

    @Test
    public void testWithdrawalOf2K(){
        assertEquals(0, customersAccount.getBalance(1234));
        customersAccount.depositFund(4000);
        customersAccount.withdrawFund(2000, 1234);
        assertEquals(2000,customersAccount.getBalance(1234));
    }

    @Test
    public void testWithdrawalOf_5K_whenBalanceIs_2K(){
        assertEquals(0, customersAccount.getBalance(1234));
        customersAccount.depositFund(2000);
        customersAccount.withdrawFund(5000, 1234);
        assertEquals(2000,customersAccount.getBalance(1234));
    }

    @Test
    public void testWithdrawalOfNegative_2K_whenBalanceIs_2K(){
        assertEquals(0, customersAccount.getBalance(1234));
        customersAccount.depositFund(2000);
        customersAccount.withdrawFund(-2000,1234);
        assertEquals(2000,customersAccount.getBalance(1234));
    }

    @Test
    public void testWithdrawal_with_wrong_pin(){
        assertEquals(0, customersAccount.getBalance(1234));
        customersAccount.depositFund(2000);
        customersAccount.withdrawFund(1000, 4321);
        assertEquals(2000,customersAccount.getBalance(1234));
    }

    @Test
    public void test_check_balance_with_the_wrong_pin_returns_zero(){
        assertEquals(0, customersAccount.getBalance(1234));
        customersAccount.depositFund(2000);
        assertEquals(0,customersAccount.getBalance(4321));
    }


}
