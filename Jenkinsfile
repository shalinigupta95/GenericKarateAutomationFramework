pipeline {

    agent any

    stages {

        stage('Checkout') {

            steps {

                script {

                    echo '======================================================'
                    echo 'CHECKOUT STARTED'
                    echo '======================================================'

                    echo "Job Name     : ${env.JOB_NAME}"
                    echo "Build Number : ${env.BUILD_NUMBER}"
                    echo "Build URL    : ${env.BUILD_URL}"
                    echo "Workspace    : ${env.WORKSPACE}"

                    try {

                        checkout scm

                        echo 'Checkout completed successfully'

                    } catch (Exception e) {

                        echo '======================================================'
                        echo 'CHECKOUT FAILED'
                        echo '======================================================'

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

                    echo '======================================================'
                    echo 'KARATE TEST EXECUTION STARTED'
                    echo '======================================================'

                    env.TEST_EXECUTION_RESULT =
                        'NOT_EXECUTED'

                    env.TEST_EXECUTION_MESSAGE =
                        'Test execution has not started.'

                    try {

                        bat '''

                            echo ===== JAVA VERSION =====

                            java -version


                            echo ===== MAVEN VERSION =====

                            mvn -version


                            echo ===== EXECUTING MAVEN TESTS =====

                            mvn clean test


                            echo ===== MAVEN TEST EXECUTION COMPLETED =====

                        '''

                        env.TEST_EXECUTION_RESULT =
                            'SUCCESS'

                        env.TEST_EXECUTION_MESSAGE =
                            'Karate test execution completed successfully.'

                        echo 'Karate test execution completed successfully.'

                    } catch (Exception e) {

                        env.TEST_EXECUTION_RESULT =
                            'FAILED'

                        env.TEST_EXECUTION_MESSAGE =
                            "Karate/Maven test execution failed. ${e.getMessage()}"

                        echo '======================================================'
                        echo 'KARATE TEST EXECUTION FAILED'
                        echo '======================================================'

                        echo "Exception Type    : ${e.getClass().getName()}"
                        echo "Exception Message : ${e.getMessage()}"

                        echo "TEST_EXECUTION_RESULT  : ${env.TEST_EXECUTION_RESULT}"
                        echo "TEST_EXECUTION_MESSAGE : ${env.TEST_EXECUTION_MESSAGE}"

                        throw e
                    }
                }
            }
        }


        stage('Check Reports') {

            steps {

                script {

                    echo '======================================================'
                    echo 'REPORT VALIDATION STARTED'
                    echo '======================================================'

                    env.REPORTS_AVAILABLE =
                        'false'

                    try {

                        if (fileExists('reports')) {

                            echo 'SUCCESS: reports directory exists'

                            bat '''

                                echo ===== REPORT DIRECTORY CONTENT =====

                                dir /s /b reports


                                echo ===== REPORT FILE SIZES =====

                                for /r reports %%F in (*) do (

                                    echo File: %%F
                                    echo Size: %%~zF bytes

                                )

                            '''

                            if (

                                fileExists(
                                    'reports/dashboard/index.html'
                                )

                            ) {

                                echo 'SUCCESS: Dashboard report exists'

                                env.REPORTS_AVAILABLE =
                                    'true'

                            } else {

                                echo 'WARNING: Dashboard report does not exist'

                            }

                        } else {

                            echo 'ERROR: reports directory does not exist'

                        }

                    } catch (Exception e) {

                        echo '======================================================'
                        echo 'REPORT VALIDATION EXCEPTION'
                        echo '======================================================'

                        echo "Exception Type    : ${e.getClass().getName()}"
                        echo "Exception Message : ${e.getMessage()}"

                        env.REPORTS_AVAILABLE =
                            'false'

                        echo 'Pipeline will continue so that diagnostic email can be sent.'
                    }

                    echo "REPORTS_AVAILABLE = ${env.REPORTS_AVAILABLE}"

                    echo 'REPORT VALIDATION COMPLETED'
                }
            }
        }


        stage('Publish Dashboard') {

            steps {

                script {

                    echo '======================================================'
                    echo 'DASHBOARD PUBLISHING STARTED'
                    echo '======================================================'

                    try {

                        if (

                            env.REPORTS_AVAILABLE == 'true'
                            &&
                            fileExists(
                                'reports/dashboard/index.html'
                            )

                        ) {

                            publishHTML(

                                target: [

                                    allowMissing:
                                        false,

                                    alwaysLinkToLastBuild:
                                        true,

                                    keepAll:
                                        true,

                                    reportDir:
                                        'reports/dashboard',

                                    reportFiles:
                                        'index.html',

                                    reportName:
                                        'Karate Automation Dashboard'
                                ]
                            )

                            echo 'Dashboard published successfully'

                        } else {

                            echo 'Dashboard not available.'
                            echo 'Dashboard publishing skipped.'
                        }

                    } catch (Exception e) {

                        echo '======================================================'
                        echo 'DASHBOARD PUBLISHING FAILED'
                        echo '======================================================'

                        echo "Exception Type    : ${e.getClass().getName()}"
                        echo "Exception Message : ${e.getMessage()}"

                        echo 'Pipeline will continue to email diagnostics.'
                    }
                }
            }
        }


        stage('Archive Reports') {

            steps {

                script {

                    echo '======================================================'
                    echo 'REPORT ARCHIVING STARTED'
                    echo '======================================================'

                    try {

                        if (

                            env.REPORTS_AVAILABLE == 'true'

                        ) {

                            archiveArtifacts(

                                artifacts:
                                    'reports/**/*.html, reports/**/*.json, logs/**/*.log',

                                allowEmptyArchive:
                                    true,

                                fingerprint:
                                    true
                            )

                            echo 'Reports archived successfully'

                        } else {

                            echo 'Reports unavailable.'
                            echo 'Report archiving skipped.'
                        }

                    } catch (Exception e) {

                        echo '======================================================'
                        echo 'REPORT ARCHIVING FAILED'
                        echo '======================================================'

                        echo "Exception Type    : ${e.getClass().getName()}"
                        echo "Exception Message : ${e.getMessage()}"

                        echo 'Pipeline will continue to email diagnostics.'
                    }
                }
            }
        }
    }


    post {

        always {

            script {

                echo '======================================================'
                echo 'EMAIL PROCESSING STARTED'
                echo '======================================================'


                def recipient =
                    'guptashalini95@gmail.com'


                def sender =
                    'shalinig@softclouds.com'


                def buildResult =
                    currentBuild.currentResult
                    ?: 'UNKNOWN'


                def testResult =
                    env.TEST_EXECUTION_RESULT
                    ?: 'UNKNOWN'


                def testMessage =
                    env.TEST_EXECUTION_MESSAGE
                    ?: 'No test execution message was captured.'


                def reportsAvailable =
                    env.REPORTS_AVAILABLE == 'true'


                def emailSubject


                def emailBody


                def attachmentPattern


                if (

                    buildResult == 'SUCCESS'
                    &&
                    testResult == 'SUCCESS'
                    &&
                    reportsAvailable

                ) {

                    emailSubject =
                        "SUCCESS - Karate Automation - " +
                        "${env.JOB_NAME} #${env.BUILD_NUMBER}"


                    attachmentPattern =
                        'reports/**/*.html,reports/**/*.json,logs/**/*.log'


                    emailBody = """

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
    <td><b>Build Status</b></td>
    <td>${buildResult}</td>
</tr>

<tr>
    <td><b>Test Execution Result</b></td>
    <td>${testResult}</td>
</tr>

<tr>
    <td><b>Reports Available</b></td>
    <td>${reportsAvailable}</td>
</tr>

<tr>
    <td><b>Sender</b></td>
    <td>${sender}</td>
</tr>

<tr>
    <td><b>Recipient</b></td>
    <td>${recipient}</td>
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

<h3>Execution Summary</h3>

<p>
${testMessage}
</p>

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

<p>
Reports and logs are attached to this email.
</p>

</body>

</html>

"""

                } else {


                    emailSubject =
                        "ERROR - Karate Automation - " +
                        "${env.JOB_NAME} #${env.BUILD_NUMBER}"


                    attachmentPattern =
                        ''


                    emailBody = """

<html>

<body>

<h2>Karate Automation Execution Problem</h2>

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
    <td><b>Build Status</b></td>
    <td>${buildResult}</td>
</tr>

<tr>
    <td><b>Test Execution Result</b></td>
    <td>${testResult}</td>
</tr>

<tr>
    <td><b>Reports Available</b></td>
    <td>${reportsAvailable}</td>
</tr>

<tr>
    <td><b>Sender</b></td>
    <td>${sender}</td>
</tr>

<tr>
    <td><b>Recipient</b></td>
    <td>${recipient}</td>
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

<h3>Execution Message</h3>

<p>
${testMessage}
</p>

<h3>Possible Cause</h3>

<ul>

<li>Karate test execution failed</li>

<li>Maven build failed</li>

<li>Reports were not generated</li>

<li>Dashboard was not generated</li>

<li>Jenkins pipeline stage failed</li>

</ul>

<p>
This email was sent without report attachments for diagnostic purposes.
</p>

</body>

</html>

"""
                }


                echo '======================================================'
                echo 'EMAIL CONFIGURATION'
                echo '======================================================'

                echo "SMTP Server       : smtp.office365.com"
                echo "SMTP Port         : 587"
                echo "SMTP TLS          : Enabled"
                echo "SMTP SSL          : Disabled"

                echo "Sender            : ${sender}"
                echo "Recipient         : ${recipient}"

                echo "Subject           : ${emailSubject}"
                echo "Build Result      : ${buildResult}"
                echo "Test Result       : ${testResult}"
                echo "Reports Available : ${reportsAvailable}"

                echo "Attachment Pattern: ${attachmentPattern}"

                echo '======================================================'
                echo 'STARTING EMAILEXT'
                echo '======================================================'


                try {

                    if (

                        attachmentPattern
                        &&
                        attachmentPattern.trim()

                    ) {

                        echo 'Sending email WITH attachments.'

                        emailext(

                            to:
                                recipient,

                            from:
                                sender,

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

                    } else {

                        echo 'Sending email WITHOUT attachments.'

                        emailext(

                            to:
                                recipient,

                            from:
                                sender,

                            subject:
                                emailSubject,

                            mimeType:
                                'text/html',

                            body:
                                emailBody,

                            attachLog:
                                false
                        )
                    }


                    echo '======================================================'
                    echo 'EMAILEXT COMPLETED WITHOUT PIPELINE EXCEPTION'
                    echo '======================================================'

                    echo 'Jenkins emailext step returned successfully.'

                    echo 'The email was submitted to the configured SMTP server.'

                    echo 'Check the recipient mailbox, Junk Email, quarantine, and mail-flow rules.'

                } catch (Exception e) {

                    echo '======================================================'
                    echo 'EMAIL SENDING FAILED'
                    echo '======================================================'

                    echo "Exception Type    : ${e.getClass().getName()}"
                    echo "Exception Message : ${e.getMessage()}"

                    echo 'Full Exception Stack Trace:'

                    e.printStackTrace()

                    echo '======================================================'

                    echo 'The email failure was captured.'
                    echo 'The original build result will be preserved.'
                }


                echo '======================================================'
                echo 'EMAIL PROCESSING COMPLETED'
                echo '======================================================'
            }
        }
    }
}