package missopetasktest;

import missopetasks.daytwo.BaseConverter;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.Assertions;


class TestBaseConverter{

   
    @Test
    public void testConversionToBinary(){
        Assertions.assertEquals("0",BaseConverter.binaryOf(0));
    }

    @Test
    public void testConversionToBinaryWhenDecimalIsTen(){
        Assertions.assertEquals("1100100", BaseConverter.binaryOf(-100));
    }

    @Test
    public void testConversionToBinaryWhenDecimalIsEleven(){
        Assertions.assertEquals("1011",BaseConverter.binaryOf(11));
    }
    

    @Test
    public void testConversionToDecimalWhenDecimalHasDigitsLessThanTwo(){
        Assertions.assertEquals("11",BaseConverter.toDecimal("1011"));
    }

     @Test
    public void testConversionToDecimalWithOneThousamd(){
        Assertions.assertEquals("8",BaseConverter.toDecimal("1000"));
    }

    @Test
    public void testConversionToDecimalWhenDecimalHasDigitsGreaterThanTwo(){
        Assertions.assertEquals("invalid binary input",BaseConverter.toDecimal("101133"));
    }

    @Test
    public void testConversionToDecimalWhenDecimalHasDigitsEqualToTwo(){
        Assertions.assertEquals("invalid binary input",BaseConverter.toDecimal("10112"));
    }
    
    @Test
    public void testConversionToDecimalWithWrongInput(){
        Assertions.assertEquals("invalid binary input",BaseConverter.toDecimal("sam"));
    }

    @Test
    public void testConversionToDecimalWithInputLessThanZero(){
        Assertions.assertEquals("invalid binary input",BaseConverter.toDecimal("-1000"));
    }
}
