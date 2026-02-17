package bankapp;


import org.junit.jupiter.api.BeforeEach;

import org.junit.jupiter.api.Test;

import java.util.concurrent.atomic.AtomicReference;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

public class AccountTest {

    Account customersAccount;

    @BeforeEach
    public void createAccount(){
        customersAccount = new Account("samuel","09072175891","1234");
    }

    @Test
    public void testAccountWithDepositOf_5k(){
        assertEquals(0, customersAccount.getBalance("1234"));
        customersAccount.depositFund(1000);
        assertEquals(1000, customersAccount.getBalance("1234"));
    }

    @Test
    public void test_DepositOfNegative_5000k_throws_exception(){
        assertEquals(0, customersAccount.getBalance("1234"));
       assertThrows(IllegalArgumentException.class, () -> customersAccount.depositFund(-5000));

    }

    @Test
    public void testWithdrawalOf2K(){
        assertEquals(0, customersAccount.getBalance("1234"));
        customersAccount.depositFund(4000);
        customersAccount.withdrawFund(2000, "1234");
        assertEquals(2000,customersAccount.getBalance("1234"));
    }

    @Test
    public void testWithdrawalOf_5K_whenBalanceIs_2K_throws_exception(){
        assertEquals(0, customersAccount.getBalance("1234"));
        customersAccount.depositFund(2000);
        assertThrows(IllegalArgumentException.class, () -> customersAccount.withdrawFund(4000, "1234"));

    }

    @Test
    public void testWithdrawalOfNegative_5K_whenBalanceIs_2K_throws_exception(){
        assertEquals(0, customersAccount.getBalance("1234"));
        customersAccount.depositFund(2000);
        assertThrows(IllegalArgumentException.class, () -> customersAccount.withdrawFund(-5000, "1234"));

    }

    @Test
    public void testWithdrawal_with_wrong_pin_throws_exception(){
        assertEquals(0, customersAccount.getBalance("1234"));
        customersAccount.depositFund(2000);
        assertThrows(IllegalArgumentException.class,
                () -> customersAccount.withdrawFund(4000, "1234"));

    }

    @Test
    public void test_check_balance_with_the_wrong_pin_returns_zero(){
        assertEquals(0, customersAccount.getBalance("1234"));
        customersAccount.depositFund(2000);
        assertThrows(IllegalArgumentException.class,
                ()-> customersAccount.getBalance("4321"));
    }

    @Test
    public void test_transfer_if_account_creation_allocate_valid_account_number(){
        Account pensionAccount = new  Account("Emmanuel", "08170927817", "1234");
        assertEquals(0, customersAccount.getBalance("1234"));
        customersAccount.depositFund(2000);
        assertEquals("9072175891", customersAccount.getAccountNumber());
    }

    @Test
    public void test_wrong_phone_number_during_account_creation_throws_exception(){
        assertThrows(
                IllegalArgumentException.class,
                ()-> new Account("SAMUEL", "0912387267", "1234")
        );
        assertThrows(
                IllegalArgumentException.class,
                ()-> new Account("SAMUEL", "0918ku87267", "1234")
        );
        assertThrows(
                IllegalArgumentException.class,
                ()-> new Account("SAMUEL", "09982387267", "1234")
        );
    }

    @Test
    public void test_wrong_pin_format_during_account_creation_throws_exception(){
        assertThrows(
                IllegalArgumentException.class,
                ()-> new Account("SAMUEL", "09123872967", "12346")
        );
        assertThrows(
                IllegalArgumentException.class,
                ()-> new Account("SAMUEL", "09123872967", "123u")
        );
        assertThrows(
                IllegalArgumentException.class,
                ()-> new Account("SAMUEL", "09123872967", "abdS")
        );
    }

    @Test
    public void test_name_format_during_account_creation_throws_exception(){
        assertThrows(
                IllegalArgumentException.class,
                ()-> new Account("SAMUEL34", "09198728918", "1234")
        );
        assertThrows(
                IllegalArgumentException.class,
                ()-> new Account("SA", "09198728918", "1234")
        );
    }



}
