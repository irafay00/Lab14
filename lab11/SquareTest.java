package lab11;

import static org.junit.Assert.*; 
import org.junit.Test; 

public class SquareTest {   // class must be public
    @Test
    public void testSquare() {   // method must be public
        JUnitTesting obj = new JUnitTesting();
        int output = obj.square(5);
        assertEquals(25, output);
    }
}
