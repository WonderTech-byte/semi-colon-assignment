package bankapp;

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.BeforeEach;

import static org.junit.Assert.*;

class BankTest {

    Bank bank;
    @BeforeEach
    void setUp() {
        bank = new Bank("SammyPay");
        bank.createAccount("samuel", "09072175891", "1234");
    }

    @Test
    void test_get_name_gives_correct_bank_name() {
        Assertions.assertEquals("SammyPay", bank.getBankName());
    }


    @Test
    void test_that_all_account_are_unique(){
        assertThrows(
                IllegalArgumentException.class,
                ()->bank.createAccount("samuel", "09072175891", "1234")
        );
    }

    @Test
    void test_transfer_initiation_amongst_two_accounts(){
        bank.createAccount("Ayobami", "09072715891", "1234");
        Account senderAccount = bank.getAccountByPhoneNumber("09072175891");
        Account recieverAccount = bank.getAccountByPhoneNumber("09072715891");
        assertEquals(0, senderAccount.getBalance("1234"));
        assertEquals(0, recieverAccount.getBalance("1234"));
        senderAccount.depositFund(5000);
        bank.initiateTransfer("9072175891","9072715891", "1234", 2000);
        assertEquals(3000, senderAccount.getBalance("1234"));
        assertEquals(2000, recieverAccount.getBalance("1234"));
    }


    @Test
    void test_that_transfer_with_insufficient_fund_throws_exception(){
        bank.createAccount("Ayobami", "09072715891", "1234");
        assertThrows(
                IllegalArgumentException.class,
                ()->bank.initiateTransfer("9072175891",
                        "9072715891", "1234", 2000)
        );
    }

    @Test
    void transfer_to_unexisting_account_throws_exception(){
        assertThrows(
                IllegalArgumentException.class,
                ()->bank.initiateTransfer("9072175891",
                        "9072715891", "1234", 2000)
        );
    }

    @Test
    void test_transfer_with_wrong_pin_throws_exception(){
        bank.getAccountByPhoneNumber("09072175891").depositFund(5000);
        bank.createAccount("Ayobami", "09072715891", "1234");
        assertThrows(
                IllegalArgumentException.class,
                ()->bank.initiateTransfer("9072175891",
                        "9072715891", "4321", 2000)
        );
    }





}