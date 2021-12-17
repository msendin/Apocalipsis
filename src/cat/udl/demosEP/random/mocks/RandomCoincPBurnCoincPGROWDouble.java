package cat.udl.demosEP.random.mocks;

import cat.udl.demosEP.random.RandomIntf;

import static cat.udl.demosEP.utils.Constants.PBURN;
import static cat.udl.demosEP.utils.Constants.PGROWTH;

public class RandomCoincPBurnCoincPGROWDouble implements RandomIntf {
    @Override
    public double nextPBURN() {
        return PBURN;
    }

    @Override
    public double nextPGROWTH() {
        return PGROWTH;
    }
}
