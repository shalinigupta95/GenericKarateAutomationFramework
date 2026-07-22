package com.generic.framework.reporting.manager;

import com.generic.framework.reporting.constants.ReportConstants;

import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.stream.Stream;

public final class KarateReportManager {

    private KarateReportManager() {
    }

    public static String locateKarateReport() {

        Path target =
                Paths.get("target");

        if (!Files.exists(target)) {

            return null;
        }

        try (Stream<Path> paths =
                     Files.walk(target)) {

            return paths
                    .filter(Files::isRegularFile)
                    .filter(path ->
                            path.getFileName()
                                    .toString()
                                    .equalsIgnoreCase(
                                            ReportConstants
                                                    .KARATE_REPORT))
                    .map(Path::toString)
                    .findFirst()
                    .orElse(null);

        } catch (Exception e) {

            return null;
        }
    }
}