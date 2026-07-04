package com.edgar.service;

import com.edgar.interpretation.ResultInterpretationStrategy;
import com.edgar.model.ResultStatus;
import com.edgar.model.Sample;
import com.edgar.model.TestResult;

public class ResultService {

    private final ResultInterpretationStrategy interpretationStrategy;

    public ResultService(ResultInterpretationStrategy interpretationStrategy) {
        if (interpretationStrategy == null) {
            throw new IllegalArgumentException("Interpretation strategy must not be null");
        }

        this.interpretationStrategy = interpretationStrategy;
    }

    public TestResult createResult(int resultId,
                                   Sample sample,
                                   String testCode,
                                   double value,
                                   String unit) {

        ResultStatus status = interpretationStrategy.interpret(value);
        String interpretation = interpretationStrategy.explain(value, unit);

        return TestResult.builder()
                .resultId(resultId)
                .sample(sample)
                .testCode(testCode)
                .value(value)
                .unit(unit)
                .status(status)
                .interpretation(interpretation)
                .build();
    }
}