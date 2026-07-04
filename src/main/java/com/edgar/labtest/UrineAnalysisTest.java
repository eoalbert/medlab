package com.edgar.labtest;

import com.edgar.model.Sample;

public class UrineAnalysisTest implements LabTest {

    @Override
    public String getTestCode() {
        return "URINE-ANALYSIS";
    }

    @Override
    public String getDisplayName() {
        return "Urine Analysis Test";
    }

    @Override
    public String analyze(Sample sample) {
        return "Urine analysis completed for sample " + sample.getBarcode();
    }
}