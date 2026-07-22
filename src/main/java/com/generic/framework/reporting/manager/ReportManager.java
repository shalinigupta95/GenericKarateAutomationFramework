package com.generic.framework.reporting.manager;

import com.generic.framework.reporting.context.ExecutionModel;
import com.generic.framework.reporting.context.ReportContext;

public final class ReportManager {

    private ReportManager() {
    }

    public static ReportContext getContext() {

        return ReportContext.getInstance();
    }

    public static ExecutionModel getExecutionModel() {

        return getContext()
                .getExecutionModel();
    }

    public static void initialize() {

        if (getExecutionModel() == null) {

            throw new IllegalStateException(
                    "ReportContext is not initialized");
        }
    }

    public static void complete() {

        getContext().complete();
    }
}