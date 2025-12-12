package cat.udl.demosEP.random.mocks;

import cat.udl.demosEP.random.RandomIntf;

public class RandomNotCoincPINFECTDouble implements RandomIntf {
    @Override
    public double nextPINFECT() {
        return 0.0007;
    }
}
