package com.generic.framework.reporting.manager;

import com.generic.framework.reporting.context.ExecutionModel;
import com.generic.framework.reporting.utilities.ReportUtils;

public final class DashboardManager {

    private DashboardManager() {
    }

    public static void generate() {

        ExecutionModel model =
                ReportManager
                        .getExecutionModel();

        String dashboard =
                ReportUtils.generateDashboard(
                        model);

        ReportManager
                .getContext()
                .setDashboardPath(
                        dashboard);
    }
}