package siciinterest;

import static org.junit.jupiter.api.Assertions.assertEquals;
import org.junit.jupiter.api.Test;

public class InterestTest {

    Interest interest = new Interest();

    @Test
    void testSIinterest() {

        int P = 1000;
        int R = 10;
        int T = 2;

        int expectedSI = 200;
        int actualSI = (P * R * T) / 100;

        assertEquals(expectedSI, actualSI);
    }

    @Test
    void testCIinterest() {

        int P = 1000;
        int R = 10;
        int T = 2;

        double amount = P * Math.pow(1 + R / 100.0, T);
        double actualCI = amount - P;

        double expectedCI = 210.0;

        assertEquals(expectedCI, actualCI, 1.0);
    }
}