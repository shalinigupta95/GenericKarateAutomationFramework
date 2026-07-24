pipeline {

    agent any

    stages {

        stage('Checkout') {

            steps {

                script {

                    try {

                        echo '======================================================'
                        echo 'STAGE: CHECKOUT STARTED'
                        echo '======================================================'

                        echo "Job Name       : ${env.JOB_NAME}"
                        echo "Build Number   : ${env.BUILD_NUMBER}"
                        echo "Build URL      : ${env.BUILD_URL}"
                        echo "Workspace      : ${env.WORKSPACE}"

                        checkout scm

                        echo 'Git checkout completed successfully'

                        bat '''
                            echo ===== CURRENT DIRECTORY =====
                            cd

                            echo ===== PROJECT FILES =====
                            dir /b

                            echo ===== GIT STATUS =====
                            git status
                        '''

                        echo '======================================================'
                        echo 'STAGE: CHECKOUT COMPLETED'
                        echo '======================================================'

                    } catch (Exception e) {

                        echo '======================================================'
                        echo 'CHECKOUT FAILED'
                        echo '======================================================'

                        echo "Exception Type    : ${e.getClass().getName()}"
                        echo "Exception Message : ${e.getMessage()}"
                        echo "Full Exception    : ${e}"

                        echo '======================================================'

                        throw e
                    }
                }
            }
        }


        stage('Execute Karate Tests') {

            steps {

                script {

                    try {

                        echo '======================================================'
                        echo 'STAGE: KARATE TEST EXECUTION STARTED'
                        echo '======================================================'

                        echo 'Executing Maven command: mvn clean test'

                        bat '''
                            echo ===== JAVA VERSION =====
                            java -version

                            echo ===== JAVA_HOME =====
                            echo %JAVA_HOME%

                            echo ===== MAVEN VERSION =====
                            mvn -version

                            echo ===== TEST EXECUTION STARTED =====

                            mvn clean test

                            echo ===== TEST EXECUTION COMPLETED =====
                        '''

                        echo '======================================================'
                        echo 'STAGE: KARATE TEST EXECUTION COMPLETED'
                        echo '======================================================'

                    } catch (Exception e) {

                        echo '======================================================'
                        echo 'KARATE TEST EXECUTION FAILED'
                        echo '======================================================'

                        echo "Exception Type    : ${e.getClass().getName()}"
                        echo "Exception Message : ${e.getMessage()}"
                        echo "Full Exception    : ${e}"

                        echo '======================================================'

                        throw e
                    }
                }
            }
        }


        stage('Verify Generated Reports') {

            steps {

                script {

                    try {

                        echo '======================================================'
                        echo 'STAGE: VERIFYING GENERATED REPORTS'
                        echo '======================================================'

                        echo '===== REPORTS DIRECTORY ====='

                        bat '''
                            if exist reports (
                                echo reports directory EXISTS
                                dir /s /b reports
                            ) else (
                                echo ERROR: reports directory DOES NOT EXIST
                            )

                            echo ===== LOGS DIRECTORY =====

                            if exist logs (
                                echo logs directory EXISTS
                                dir /s /b logs
                            ) else (
                                echo WARNING: logs directory DOES NOT EXIST
                            )
                        '''

                        def reportsDirectory =
                            fileExists('reports')

                        if (!reportsDirectory) {

                            error(
                                'REPORT VALIDATION FAILED: reports directory does not exist.'
                            )
                        }

                        def htmlFiles =
                            findFiles(
                                glob: 'reports/**/*.html'
                            )

                        def jsonFiles =
                            findFiles(
                                glob: 'reports/**/*.json'
                            )

                        def logFiles =
                            findFiles(
                                glob: 'logs/**/*.log'
                            )

                        echo "HTML files found : ${htmlFiles.size()}"
                        echo "JSON files found : ${jsonFiles.size()}"
                        echo "LOG files found  : ${logFiles.size()}"

                        def allReportFiles =
                            htmlFiles + jsonFiles

                        if (allReportFiles.isEmpty()) {

                            error(
                                'REPORT VALIDATION FAILED: No HTML or JSON report files were generated.'
                            )
                        }

                        echo '===== VALIDATING REPORT FILE CONTENT ====='

                        allReportFiles.each { file ->

                            echo "Validating file: ${file.path}"
                            echo "File size      : ${file.length} bytes"

                            if (file.length == 0) {

                                error(
                                    "REPORT VALIDATION FAILED: File is empty - ${file.path}"
                                )
                            }
                        }

                        if (htmlFiles.isEmpty()) {

                            error(
                                'REPORT VALIDATION FAILED: No HTML reports were generated.'
                            )
                        }

                        echo '===== HTML REPORT FILES ====='

                        htmlFiles.each { file ->

                            echo "HTML: ${file.path} | Size: ${file.length} bytes"
                        }

                        echo '===== JSON REPORT FILES ====='

                        jsonFiles.each { file ->

                            echo "JSON: ${file.path} | Size: ${file.length} bytes"
                        }

                        echo '===== LOG FILES ====='

                        if (logFiles.isEmpty()) {

                            echo 'WARNING: No log files found.'

                        } else {

                            logFiles.each { file ->

                                echo "LOG: ${file.path} | Size: ${file.length} bytes"
                            }
                        }

                        echo '======================================================'
                        echo 'REPORT VALIDATION SUCCESSFUL'
                        echo '======================================================'

                    } catch (Exception e) {

                        echo '======================================================'
                        echo 'REPORT VALIDATION FAILED'
                        echo '======================================================'

                        echo "Exception Type    : ${e.getClass().getName()}"
                        echo "Exception Message : ${e.getMessage()}"
                        echo "Full Exception    : ${e}"

                        echo 'Reports cannot be published or emailed because report validation failed.'

                        echo '======================================================'

                        throw e
                    }
                }
            }
        }


        stage('Publish Dashboard') {

            steps {

                script {

                    try {

                        echo '======================================================'
                        echo 'STAGE: PUBLISH DASHBOARD STARTED'
                        echo '======================================================'

                        def dashboardFile =
                            'reports/dashboard/index.html'

                        if (!fileExists(dashboardFile)) {

                            error(
                                "DASHBOARD VALIDATION FAILED: ${dashboardFile} does not exist."
                            )
                        }

                        def dashboardFiles =
                            findFiles(
                                glob: dashboardFile
                            )

                        if (dashboardFiles.isEmpty()) {

                            error(
                                "DASHBOARD VALIDATION FAILED: ${dashboardFile} could not be found."
                            )
                        }

                        if (dashboardFiles[0].length == 0) {

                            error(
                                "DASHBOARD VALIDATION FAILED: ${dashboardFile} is empty."
                            )
                        }

                        echo "Dashboard file found: ${dashboardFile}"
                        echo "Dashboard size      : ${dashboardFiles[0].length} bytes"

                        publishHTML(
                            target: [
                                allowMissing: false,
                                alwaysLinkToLastBuild: true,
                                keepAll: true,
                                reportDir: 'reports/dashboard',
                                reportFiles: 'index.html',
                                reportName: 'Karate Automation Dashboard'
                            ]
                        )

                        echo 'Dashboard publishing completed'

                        echo '======================================================'
                        echo 'STAGE: PUBLISH DASHBOARD COMPLETED'
                        echo '======================================================'

                    } catch (Exception e) {

                        echo '======================================================'
                        echo 'DASHBOARD PUBLISHING FAILED'
                        echo '======================================================'

                        echo "Exception Type    : ${e.getClass().getName()}"
                        echo "Exception Message : ${e.getMessage()}"
                        echo "Full Exception    : ${e}"

                        echo '======================================================'

                        throw e
                    }
                }
            }
        }


        stage('Archive Reports') {

            steps {

                script {

                    try {

                        echo '======================================================'
                        echo 'STAGE: ARCHIVING REPORTS STARTED'
                        echo '======================================================'

                        def archiveFiles =
                            findFiles(
                                glob: 'reports/**/*.html'
                            ) +
                            findFiles(
                                glob: 'reports/**/*.json'
                            ) +
                            findFiles(
                                glob: 'logs/**/*.log'
                            )

                        if (archiveFiles.isEmpty()) {

                            error(
                                'ARCHIVE VALIDATION FAILED: No files available for archiving.'
                            )
                        }

                        echo "Files available for archive: ${archiveFiles.size()}"

                        archiveFiles.each { file ->

                            echo "Archive file: ${file.path}"
                        }

                        archiveArtifacts(

                            artifacts: '''
                                reports/**/*.html,
                                reports/**/*.json,
                                logs/**/*.log
                            ''',

                            allowEmptyArchive: false,

                            fingerprint: true
                        )

                        echo 'Report archiving completed'

                        echo '======================================================'
                        echo 'STAGE: ARCHIVING REPORTS COMPLETED'
                        echo '======================================================'

                    } catch (Exception e) {

                        echo '======================================================'
                        echo 'REPORT ARCHIVING FAILED'
                        echo '======================================================'

                        echo "Exception Type    : ${e.getClass().getName()}"
                        echo "Exception Message : ${e.getMessage()}"
                        echo "Full Exception    : ${e}"

                        echo '======================================================'

                        throw e
                    }
                }
            }
        }


        stage('Email Diagnostics') {

            steps {

                script {

                    try {

                        echo '======================================================'
                        echo 'STAGE: EMAIL DIAGNOSTICS STARTED'
                        echo '======================================================'

                        echo "Job Name       : ${env.JOB_NAME}"
                        echo "Build Number   : ${env.BUILD_NUMBER}"
                        echo "Build Result   : ${currentBuild.currentResult}"
                        echo "Build URL      : ${env.BUILD_URL}"
                        echo "Workspace      : ${env.WORKSPACE}"

                        echo 'Email recipient: shalinig@softclouds.com'

                        echo 'SMTP server is configured in Jenkins global configuration.'

                        echo 'This Jenkinsfile does not contain SMTP credentials.'

                        def attachmentFiles =

                            findFiles(
                                glob: 'reports/**/*.html'
                            ) +

                            findFiles(
                                glob: 'reports/**/*.json'
                            ) +

                            findFiles(
                                glob: 'logs/**/*.log'
                            )

                        echo "Total attachment files found: ${attachmentFiles.size()}"

                        if (attachmentFiles.isEmpty()) {

                            error(
                                'EMAIL VALIDATION FAILED: No attachment files found.'
                            )
                        }

                        attachmentFiles.each { file ->

                            echo 'Attachment:'
                            echo "  Path: ${file.path}"
                            echo "  Size: ${file.length} bytes"

                            if (file.length == 0) {

                                error(
                                    "EMAIL VALIDATION FAILED: Empty attachment file - ${file.path}"
                                )
                            }
                        }

                        echo 'Email diagnostics completed'

                        echo '======================================================'
                        echo 'STAGE: EMAIL DIAGNOSTICS COMPLETED'
                        echo '======================================================'

                    } catch (Exception e) {

                        echo '======================================================'
                        echo 'EMAIL DIAGNOSTICS FAILED'
                        echo '======================================================'

                        echo "Exception Type    : ${e.getClass().getName()}"
                        echo "Exception Message : ${e.getMessage()}"
                        echo "Full Exception    : ${e}"

                        echo '======================================================'

                        throw e
                    }
                }
            }
        }
    }


    post {


        success {

            script {

                echo '======================================================'
                echo 'POST ACTION: SUCCESS BLOCK ENTERED'
                echo '======================================================'

                echo "Build Result : ${currentBuild.currentResult}"
                echo "Job Name     : ${env.JOB_NAME}"
                echo "Build Number : ${env.BUILD_NUMBER}"
                echo "Build URL    : ${env.BUILD_URL}"

                def recipient =
                    'shalinig@softclouds.com'

                def emailSubject =
                    "SUCCESS - Karate Automation - ${env.JOB_NAME} #${env.BUILD_NUMBER}"

                def attachmentPattern =
                    'reports/**/*.html,reports/**/*.json,logs/**/*.log'

                def emailBody = """

<html>

<body>

<h2>Karate Automation Execution Successful</h2>

<table border="1"
       cellpadding="8"
       cellspacing="0">

<tr>
    <td><b>Job Name</b></td>
    <td>${env.JOB_NAME}</td>
</tr>

<tr>
    <td><b>Build Number</b></td>
    <td>${env.BUILD_NUMBER}</td>
</tr>

<tr>
    <td><b>Status</b></td>
    <td>SUCCESS</td>
</tr>

<tr>
    <td><b>Build URL</b></td>
    <td>
        <a href="${env.BUILD_URL}">
            Open Jenkins Build
        </a>
    </td>
</tr>

</table>

<br/>

<h3>Reports</h3>

<ul>

<li>
    <a href="${env.BUILD_URL}artifact/reports/dashboard/index.html">
        Open Dashboard
    </a>
</li>

<li>
    <a href="${env.BUILD_URL}artifact/reports/extent/extent-report.html">
        Open Extent Report
    </a>
</li>

</ul>

<br/>

<p>
Detailed reports, execution history and logs are attached to this email.
</p>

</body>

</html>

"""

                echo '======================================================'
                echo 'EMAIL DETAILS'
                echo '======================================================'

                echo "To                : ${recipient}"
                echo "Subject           : ${emailSubject}"
                echo "Mime Type         : text/html"
                echo "Attachments       : ${attachmentPattern}"
                echo "Attach Build Log  : false"

                echo '======================================================'
                echo 'STARTING EMAILEXT'
                echo '======================================================'

                try {

                    emailext(

                        to: recipient,

                        subject: emailSubject,

                        mimeType: 'text/html',

                        body: emailBody,

                        attachmentsPattern: attachmentPattern,

                        attachLog: false
                    )

                    echo '======================================================'
                    echo 'EMAILEXT STEP COMPLETED WITHOUT PIPELINE EXCEPTION'
                    echo '======================================================'

                } catch (Exception e) {

                    echo '======================================================'
                    echo 'EMAIL SENDING FAILED'
                    echo '======================================================'

                    echo "Exception Type    : ${e.getClass().getName()}"
                    echo "Exception Message : ${e.getMessage()}"
                    echo "Full Exception    : ${e}"

                    echo '======================================================'

                    throw e
                }
            }
        }


        failure {

            script {

                echo '======================================================'
                echo 'POST ACTION: FAILURE BLOCK ENTERED'
                echo '======================================================'

                echo "Job Name     : ${env.JOB_NAME}"
                echo "Build Number : ${env.BUILD_NUMBER}"
                echo "Build URL    : ${env.BUILD_URL}"
                echo "Build Result : ${currentBuild.currentResult}"

                echo 'Karate build or report generation failed.'

                echo 'No success email will be sent.'

                echo '======================================================'
            }
        }


        always {

            echo '======================================================'
            echo 'POST ACTION: ALWAYS BLOCK EXECUTED'
            echo '======================================================'

            echo "Final Build Result: ${currentBuild.currentResult}"

            echo '======================================================'
        }
    }
}