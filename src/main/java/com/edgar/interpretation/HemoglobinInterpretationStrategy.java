package com.edgar.interpretation;

import com.edgar.model.ResultStatus;

public class HemoglobinInterpretationStrategy implements ResultInterpretationStrategy {

    @Override
    public ResultStatus interpret(double value) {
        if (value >= 12.0 && value <= 17.5) {
            return ResultStatus.NORMAL;
        }

        if (value >= 9.0) {
            return ResultStatus.WARNING;
        }

        return ResultStatus.CRITICAL;
    }

    @Override
    public String explain(double value, String unit) {
        ResultStatus status = interpret(value);

        return switch (status) {
            case NORMAL -> "Hemoglobin is within the expected range.";
            case WARNING -> "Hemoglobin is outside the expected range and should be reviewed.";
            case CRITICAL -> "Hemoglobin is critically low and requires urgent review.";
        };
    }
}