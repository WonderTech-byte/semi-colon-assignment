package eob;

import org.junit.Test;

import static org.junit.jupiter.api.Assertions.*;

public class FunctionTaskTest {

    @Test
    public void test_get_smallest_method(){
        int[] number = {2, 4,6};

        assertEquals(2, FunctionTask.smallest(number));

    }

    @Test
    public void test_hcf(){
        int[] number = {2,4,6};

        assertEquals(2, FunctionTask.HCF(number));
    }
}