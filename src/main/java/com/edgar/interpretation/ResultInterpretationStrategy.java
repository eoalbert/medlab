package com.edgar.interpretation;

import com.edgar.model.ResultStatus;

public interface ResultInterpretationStrategy {

    ResultStatus interpret(double value);

    String explain(double value, String unit);
}