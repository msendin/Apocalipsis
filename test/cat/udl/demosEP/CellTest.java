package cat.udl.demosEP;

import cat.udl.demosEP.random.*;
import cat.udl.demosEP.random.mocks.RandomCoincPINFECTDouble;
import cat.udl.demosEP.random.mocks.RandomMath;
import cat.udl.demosEP.random.mocks.RandomNotCoincPINFECTDouble;
import cat.udl.demosEP.utils.State;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;

class CellTest {
    private Cell c;
    private RandomIntf random;

    @BeforeEach
    void setUp() {
        c = new Cell();
    }

    /////////////   AFEGIR PROVES AMB hasInfectedNeighbour A TRUE !!!      ///////////////

    @Test
    void stepCoincPINFECTTest() {
        random = new RandomCoincPINFECTDouble();
        c.setRandom(random);
        c.step(false);
        assertEquals(State.INFECTED,c.getState());
        c.step(false);
        assertEquals(State.INFECTED,c.getState());
        c.step(false);
        assertEquals(State.RECOVERED,c.getState());
    }

    @Test
    void stepCoincPINFECTNeighbInfectedTest() {
        random = new RandomMath();
        c.setRandom(random);
        c.step(true);
        assertEquals(State.INFECTED,c.getState());
        c.step(false);
        assertEquals(State.INFECTED,c.getState());
        c.step(false);
        assertEquals(State.RECOVERED,c.getState());
    }



    @Test
    void stepNotCoincPINFECTTest() {
        random = new RandomNotCoincPINFECTDouble();
        c.setRandom(random);
        c.step(false);
        assertEquals(State.SUSCEPTIBLE,c.getState());
        c.step(false);
        assertEquals(State.SUSCEPTIBLE,c.getState());
        c.step(false);
        assertEquals(State.SUSCEPTIBLE,c.getState());
        c.step(false);
        assertEquals(State.SUSCEPTIBLE,c.getState());
        c.step(false);
        assertEquals(State.SUSCEPTIBLE,c.getState());
    }
}
