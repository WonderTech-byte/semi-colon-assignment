package holidaytask.aircondition;

import static org.junit.jupiter.api.Assertions.assertEquals;
import org.junit.jupiter.api.Test;

class BaseConverterTest {

 
    @Test
    public void testValidConversions() {
        assertEquals("10", BaseConverter.convertToBase("A", 11, 10));
        assertEquals("31", BaseConverter.convertToBase("1F", 16, 10));
        assertEquals("10101010", BaseConverter.convertToBase("AA", 16, 2));
        assertEquals("-31", BaseConverter.convertToBase("-1F", 16, 10));
        assertEquals("10", BaseConverter.convertToBase("1010", 2, 10));
    }

   
    @Test
    public void testInvalidSourceBaseZero() {
        assertEquals(
            "0 is not a valid base",
            BaseConverter.convertToBase("10", 0, 10)
        );
    }

    @Test
    public void testInvalidSourceBaseOne() {
        assertEquals(
            "1 is not a valid base",
            BaseConverter.convertToBase("10", 1, 10)
        );
    }

   

    @Test
    public void testInvalidTargetBaseZero() {
        assertEquals(
            "0 is not a valid base",
            BaseConverter.convertToBase("10", 10, 0)
        );
    }

    @Test
    public void testInvalidTargetBaseOne() {
        assertEquals(
            "1 is not a valid base",
            BaseConverter.convertToBase("10", 10, 1)
        );
    }


    @Test
    public void testDigitGreaterThanBase() {
        assertEquals(
            "2 is not a base 2 number",
            BaseConverter.convertToBase("2", 2, 10)
        );
    }

    @Test
    public void testLetterInvalidForBase() {
        assertEquals(
            "G is not a base 16 number",
            BaseConverter.convertToBase("G", 16, 10)
        );
    }

    @Test
    public void testMixedInvalidNumber() {
        assertEquals(
            "1G is not a base 16 number",
            BaseConverter.convertToBase("1G", 16, 10)
        );
    }

   

    @Test
    public void testLowercaseInput() {
        assertEquals(
            "31",
            BaseConverter.convertToBase("1f", 16, 10)
        );
    }
 
   
    @Test
    public void testDigitToValue() {
        assertEquals(0, BaseConverter.digitToValue('0'));
        assertEquals(9, BaseConverter.digitToValue('9'));
        assertEquals(10, BaseConverter.digitToValue('A'));
        assertEquals(15, BaseConverter.digitToValue('F'));
    }

    @Test
    public void testValueToDigit() {
        assertEquals('A', BaseConverter.valueToDigit(10));
        assertEquals('F', BaseConverter.valueToDigit(15));
    }

    @Test
    public void testSplitToValues() {
        int[] result = BaseConverter.splitToValues("1F");
        assertEquals(1, result[0]);
        assertEquals(15, result[1]);
    }

    @Test
    public void testReverseNumber() {
        assertEquals("321", BaseConverter.reverseNumber("123"));
    }
}

