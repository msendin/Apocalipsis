package cat.udl.demosEP.random.mocks;

import cat.udl.demosEP.random.RandomIntf;

public class RandomNotCoincPBurnNotCoincPGROWDouble implements RandomIntf {
    @Override
    public double nextPBURN() {
        return 0.00007;
    }

    @Override
    public double nextPGROWTH() {
        return 0.02;
    }
}
