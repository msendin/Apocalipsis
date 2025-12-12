package cat.udl.demosEP.random.mocks;

import cat.udl.demosEP.random.RandomIntf;

import static cat.udl.demosEP.utils.Constants.PINFECT;

public class RandomCoincPINFECTDouble implements RandomIntf {
    @Override
    public double nextPINFECT() {
        return PINFECT;
    }
}
