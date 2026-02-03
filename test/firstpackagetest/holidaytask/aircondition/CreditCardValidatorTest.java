package firstpackagetest.holidaytask.aircondition;

import holidaytask.aircondition.CreditCardValidator;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;


class CreditCardValidatorTest{
    
    CreditCardValidator cardValidator = new CreditCardValidator();
    long creditCardDetails = 3456728192846L;

    @Test
    public void testLengthOfArray(){
       assertEquals(cardValidator.lengthOf(creditCardDetails),13);
    }    
   

    @Test
    public void convertToArray(){
       long[] covertedArray = cardValidator.convertToArray(creditCardDetails);
       long[] expectedArray = {3,4,5,6,7,2,8,1,9,2,8,4,6};
        assertArrayEquals(covertedArray, expectedArray);
    
    }
    
        
}
