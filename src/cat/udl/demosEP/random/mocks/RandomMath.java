package cat.udl.demosEP.random.mocks;

import cat.udl.demosEP.random.RandomIntf;

import java.util.Random;

public class RandomMath implements RandomIntf {
    private final Random rand;

    public RandomMath() {
        rand = new Random();
    }

    public double nextPINFECT() {
        return rand.nextDouble();
    }
}
