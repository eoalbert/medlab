package com.edgar.interpretation;

import com.edgar.model.ResultStatus;

public class CrpInterpretationStrategy implements ResultInterpretationStrategy {

    @Override
    public ResultStatus interpret(double value) {
        if (value < 5.0) {
            return ResultStatus.NORMAL;
        }

        if (value < 100.0) {
            return ResultStatus.WARNING;
        }

        return ResultStatus.CRITICAL;
    }

    @Override
    public String explain(double value, String unit) {
        ResultStatus status = interpret(value);

        return switch (status) {
            case NORMAL -> "CRP is within the normal range.";
            case WARNING -> "CRP is elevated and may indicate inflammation.";
            case CRITICAL -> "CRP is critically elevated and requires urgent review.";
        };
    }
}