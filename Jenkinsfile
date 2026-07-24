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

                        echo 'CHECKOUT FAILED'
                        echo "Exception Type    : ${e.getClass().getName()}"
                        echo "Exception Message : ${e.getMessage()}"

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

                        echo 'KARATE TEST EXECUTION FAILED'
                        echo "Exception Type    : ${e.getClass().getName()}"
                        echo "Exception Message : ${e.getMessage()}"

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

                        if (!fileExists('reports')) {

                            error(
                                'REPORT VALIDATION FAILED: reports directory does not exist.'
                            )
                        }

                        echo 'reports directory exists.'

                        bat '''
                            echo ===== REPORT FILES =====

                            dir /s /b reports

                            echo ===== FILE SIZES =====

                            for /r reports %%F in (*) do (
                                echo %%~zF bytes - %%F
                            )

                            echo ===== LOG FILES =====

                            if exist logs (
                                dir /s /b logs
                            ) else (
                                echo WARNING: logs directory does not exist
                            )
                        '''

                        def htmlExists =
                            fileExists('reports/dashboard/index.html')

                        if (!htmlExists) {

                            error(
                                'REPORT VALIDATION FAILED: reports/dashboard/index.html does not exist.'
                            )
                        }

                        echo 'Dashboard file exists.'

                        def extentExists =
                            fileExists('reports/extent/extent-report.html')

                        if (extentExists) {

                            echo 'Extent report exists.'

                        } else {

                            echo 'WARNING: Extent report does not exist.'
                        }

                        def historyExists =
                            fileExists('reports/history')

                        if (historyExists) {

                            echo 'History directory exists.'

                        } else {

                            echo 'WARNING: History directory does not exist.'
                        }

                        bat '''

                            echo ===== VALIDATING EMPTY FILES =====

                            for /r reports %%F in (*) do (

                                if %%~zF EQU 0 (

                                    echo ERROR: EMPTY REPORT FILE FOUND: %%F

                                    exit /b 1
                                )
                            )

                            echo No empty report files found.

                        '''

                        echo '======================================================'
                        echo 'REPORT VALIDATION SUCCESSFUL'
                        echo '======================================================'

                    } catch (Exception e) {

                        echo '======================================================'
                        echo 'REPORT VALIDATION FAILED'
                        echo '======================================================'

                        echo "Exception Type    : ${e.getClass().getName()}"
                        echo "Exception Message : ${e.getMessage()}"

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

                        if (!fileExists(
                            'reports/dashboard/index.html'
                        )) {

                            error(
                                'DASHBOARD VALIDATION FAILED: index.html does not exist.'
                            )
                        }

                        bat '''

                            echo ===== DASHBOARD FILE =====

                            dir reports\\dashboard

                            echo ===== DASHBOARD FILE SIZE =====

                            for %%F in (
                                reports\\dashboard\\index.html
                            ) do (

                                echo %%~zF bytes

                                if %%~zF EQU 0 (

                                    echo ERROR: Dashboard file is empty

                                    exit /b 1
                                )
                            )

                        '''

                        publishHTML(

                            target: [

                                allowMissing: false,

                                alwaysLinkToLastBuild: true,

                                keepAll: true,

                                reportDir:
                                    'reports/dashboard',

                                reportFiles:
                                    'index.html',

                                reportName:
                                    'Karate Automation Dashboard'
                            ]
                        )

                        echo 'Dashboard publishing completed.'

                        echo '======================================================'
                        echo 'STAGE: PUBLISH DASHBOARD COMPLETED'
                        echo '======================================================'

                    } catch (Exception e) {

                        echo 'DASHBOARD PUBLISHING FAILED'

                        echo "Exception Type    : ${e.getClass().getName()}"
                        echo "Exception Message : ${e.getMessage()}"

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

                        bat '''

                            echo ===== FILES TO BE ARCHIVED =====

                            dir /s /b reports

                            if exist logs (

                                dir /s /b logs

                            ) else (

                                echo WARNING: logs directory does not exist
                            )

                        '''

                        archiveArtifacts(

                            artifacts:
                                'reports/**/*.html, reports/**/*.json, logs/**/*.log',

                            allowEmptyArchive: false,

                            fingerprint: true
                        )

                        echo 'Report archiving completed.'

                        echo '======================================================'
                        echo 'STAGE: ARCHIVING REPORTS COMPLETED'
                        echo '======================================================'

                    } catch (Exception e) {

                        echo 'REPORT ARCHIVING FAILED'

                        echo "Exception Type    : ${e.getClass().getName()}"
                        echo "Exception Message : ${e.getMessage()}"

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

                        echo '===== REPORT FILES ====='

                        bat '''

                            if exist reports (

                                dir /s /b reports

                            ) else (

                                echo ERROR: reports directory does not exist

                                exit /b 1
                            )

                        '''

                        echo 'Email diagnostics completed.'

                        echo '======================================================'
                        echo 'STAGE: EMAIL DIAGNOSTICS COMPLETED'
                        echo '======================================================'

                    } catch (Exception e) {

                        echo 'EMAIL DIAGNOSTICS FAILED'

                        echo "Exception Type    : ${e.getClass().getName()}"
                        echo "Exception Message : ${e.getMessage()}"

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

                echo "To          : ${recipient}"
                echo "Subject     : ${emailSubject}"
                echo "Attachments : ${attachmentPattern}"

                echo '======================================================'
                echo 'STARTING EMAILEXT'
                echo '======================================================'

                try {

                    emailext(

                        to:
                            recipient,

                        subject:
                            emailSubject,

                        mimeType:
                            'text/html',

                        body:
                            emailBody,

                        attachmentsPattern:
                            attachmentPattern,

                        attachLog:
                            false
                    )

                    echo '======================================================'
                    echo 'EMAILEXT COMPLETED WITHOUT PIPELINE EXCEPTION'
                    echo '======================================================'

                } catch (Exception e) {

                    echo '======================================================'
                    echo 'EMAIL SENDING FAILED'
                    echo '======================================================'

                    echo "Exception Type    : ${e.getClass().getName()}"
                    echo "Exception Message : ${e.getMessage()}"

                    echo 'Full Exception:'
                    echo e.printStackTrace()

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

                echo 'Karate test execution or report generation failed.'

                echo 'Success email will not be sent.'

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