package com.edgar.interpretation;

import com.edgar.model.ResultStatus;

public class DefaultNumericInterpretationStrategy implements ResultInterpretationStrategy {

    @Override
    public ResultStatus interpret(double value) {
        return ResultStatus.NORMAL;
    }

    @Override
    public String explain(double value, String unit) {
        return "No specific interpretation rule configured.";
    }
}