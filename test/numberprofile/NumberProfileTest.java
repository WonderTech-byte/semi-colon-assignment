package numberprofile;


import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class NumberProfileTest {

    @Test
    public void testThatSevenIsPrimeNumber() {
        assertTrue(NumberProfile.isPrime(7));
    }

    @Test
    public void testThatNineIsNotPrimeNumber() {
        assertFalse(NumberProfile.isPrime(9));
    }

    @Test
    public void testThatEightIsEvenNumber() {
        assertTrue(NumberProfile.isEven(8));
    }

    @Test
    public void testThatSevenIsNotEvenNumber() {
        assertFalse(NumberProfile.isEven(7));
    }

    @Test
    public void testThatSixteenIsSquareNumber() {
        assertTrue(new NumberProfile().isSquare(16));
    }

    @Test
    public void testThatTenIsNotSquareNumber() {
        assertFalse(new NumberProfile().isSquare(10));
    }

    @Test
    public void testThatOneHundredAndTwentyOneIsPalindromeNumber() {
        assertTrue(NumberProfile.isPalindrome(121));
    }

    @Test
    public void testThatOneHundredAndTwentyThreeIsNotPalindromeNumber() {
        assertFalse(NumberProfile.isPalindrome(123));
    }

    @Test
    public void testThatOneHundredAndFiftyThreeIsArmstrongNumber() {
        assertTrue(NumberProfile.isArmstrong(153));
    }

    @Test
    public void testThatOneHundredIsNotArmstrongNumber() {
        assertFalse(NumberProfile.isArmstrong(100));
    }

    @Test
    public void testThat145IsStrongNumber() {
        assertTrue(NumberProfile.isStrongNumber(145));
    }

    @Test
    public void testThat123IsNotStrongNumber() {
        assertFalse(NumberProfile.isStrongNumber(123));
    }

    @Test
    public void testThat18IsNivenNumber() {
        assertTrue(NumberProfile.isNiven(18));
    }

    @Test
    public void testThat19IsNotNivenNumber() {
        assertFalse(NumberProfile.isNiven(19));
    }

    @Test
    public void testThat123IsSpyNumber() {
        assertTrue(NumberProfile.isSpyNumber(123));
    }

    @Test
    public void testThat124IsNotSpyNumber() {
        assertFalse(NumberProfile.isSpyNumber(124));
    }

    @Test
    public void testThat25IsPerfectSquare() {
        assertTrue(NumberProfile.isPerfectSquare(25));
    }

    @Test
    public void testThat26IsNotPerfectSquare() {
        assertFalse(NumberProfile.isPerfectSquare(26));
    }

    @Test
    public void testThat27IsCubeNumber() {
        assertTrue(NumberProfile.isCube(27));
    }

    @Test
    public void testThat28IsNotCubeNumber() {
        assertFalse(NumberProfile.isCube(28));
    }

    @Test
    public void testThatSixIsTriangularNumber() {
        assertTrue(NumberProfile.isTriangular(6));
    }

    @Test
    public void testThatSevenIsNotTriangularNumber() {
        assertFalse(NumberProfile.isTriangular(7));
    }

    @Test
    public void testThatEightIsFibonacciNumber() {
        assertTrue(NumberProfile.isFibonacci(8));
    }

    @Test
    public void testThatTenIsNotFibonacciNumber() {
        assertFalse(NumberProfile.isFibonacci(10));
    }

}