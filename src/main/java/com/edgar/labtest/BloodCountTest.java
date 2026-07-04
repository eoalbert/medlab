package com.edgar.labtest;

import com.edgar.model.Sample;

public class BloodCountTest implements LabTest {

    @Override
    public String getTestCode() {
        return "BLOOD-COUNT";
    }

    @Override
    public String getDisplayName() {
        return "Blood Count Test";
    }

    @Override
    public String analyze(Sample sample) {
        return "Blood count analysis completed for sample " + sample.getBarcode();
    }
}