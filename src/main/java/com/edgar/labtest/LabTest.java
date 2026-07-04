package com.edgar.labtest;

import com.edgar.model.Sample;

public interface LabTest {

    String getTestCode();

    String getDisplayName();

    String analyze(Sample sample);
}