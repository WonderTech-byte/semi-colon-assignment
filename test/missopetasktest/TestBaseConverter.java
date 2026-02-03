package missopetasktest;

import missopetasks.BaseConverter;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.Assertions;


class TestBaseConverterTwo{

   
    

     @Test
    public void testConversionToDecimalWithOneThousand(){
        Assertions.assertEquals("1", BaseConverter.toDecimal("2"));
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
