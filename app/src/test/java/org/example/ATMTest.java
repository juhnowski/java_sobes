package org.example;

import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.Test;

public class ATMTest {
    @Test void testNeChet() {
        ATM bankomat = new ATM();
        assertEquals(bankomat.charge(25),false);
    }

    @Test void testNull() {
        ATM bankomat = new ATM();
        assertEquals(bankomat.charge(0),false);
    }

    @Test void testMin() {
        ATM bankomat = new ATM();
        assertEquals(bankomat.charge(ATM.nominals[0]),true);
        assertEquals(bankomat.res[0],1);
    }

    @Test void test75() {
        ATM bankomat = new ATM();
        assertEquals(bankomat.charge(75),false);
    }
}