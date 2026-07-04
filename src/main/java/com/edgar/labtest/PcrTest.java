package com.edgar.labtest;

import com.edgar.model.Sample;

public class PcrTest implements LabTest {

    @Override
    public String getTestCode() {
        return "PCR";
    }

    @Override
    public String getDisplayName() {
        return "PCR Test";
    }

    @Override
    public String analyze(Sample sample) {
        return "PCR analysis completed for sample " + sample.getBarcode();
    }
}