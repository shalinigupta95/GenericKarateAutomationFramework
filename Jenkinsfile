pipeline {

    agent any

    stages {

        stage('Checkout') {

            steps {

                script {

                    try {

                        echo '======================================================'
                        echo 'CHECKOUT STARTED'
                        echo '======================================================'

                        echo "Job Name       : ${env.JOB_NAME}"
                        echo "Build Number   : ${env.BUILD_NUMBER}"
                        echo "Build URL      : ${env.BUILD_URL}"
                        echo "Workspace      : ${env.WORKSPACE}"

                        checkout scm

                        echo 'Checkout completed successfully'

                        bat '''
                            echo ===== JAVA VERSION =====
                            java -version

                            echo ===== MAVEN VERSION =====
                            mvn -version

                            echo ===== CURRENT DIRECTORY =====
                            cd

                            echo ===== PROJECT CONTENT =====
                            dir /b
                        '''

                        echo 'CHECKOUT COMPLETED'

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

                    try {

                        echo '======================================================'
                        echo 'KARATE TEST EXECUTION STARTED'
                        echo '======================================================'

                        bat '''

                            echo ===== EXECUTING MAVEN TESTS =====

                            mvn clean test

                            echo ===== MAVEN TEST EXECUTION COMPLETED =====

                        '''

                        echo 'KARATE TEST EXECUTION COMPLETED'

                    } catch (Exception e) {

                        echo '======================================================'
                        echo 'KARATE TEST EXECUTION FAILED'
                        echo '======================================================'

                        echo "Exception Type    : ${e.getClass().getName()}"
                        echo "Exception Message : ${e.getMessage()}"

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

                            if (fileExists(
                                'reports/dashboard/index.html'
                            )) {

                                echo 'SUCCESS: Dashboard report exists'

                                env.REPORTS_AVAILABLE = 'true'

                            } else {

                                echo 'WARNING: Dashboard report does not exist'

                                env.REPORTS_AVAILABLE = 'false'
                            }

                        } else {

                            echo 'ERROR: reports directory does not exist'

                            env.REPORTS_AVAILABLE = 'false'
                        }

                    } catch (Exception e) {

                        echo '======================================================'
                        echo 'REPORT VALIDATION EXCEPTION'
                        echo '======================================================'

                        echo "Exception Type    : ${e.getClass().getName()}"
                        echo "Exception Message : ${e.getMessage()}"

                        env.REPORTS_AVAILABLE = 'false'

                        echo 'The pipeline will continue so that an email can still be sent.'

                    }

                    echo "REPORTS_AVAILABLE = ${env.REPORTS_AVAILABLE}"

                    echo 'REPORT VALIDATION COMPLETED'
                }
            }
        }


        stage('Publish Dashboard') {

            steps {

                script {

                    try {

                        echo '======================================================'
                        echo 'DASHBOARD PUBLISHING STARTED'
                        echo '======================================================'

                        if (
                            env.REPORTS_AVAILABLE == 'true'
                            &&
                            fileExists(
                                'reports/dashboard/index.html'
                            )
                        ) {

                            echo 'Publishing dashboard...'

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

                            echo 'WARNING: Dashboard not available'
                            echo 'Dashboard publishing skipped'

                        }

                    } catch (Exception e) {

                        echo '======================================================'
                        echo 'DASHBOARD PUBLISHING FAILED'
                        echo '======================================================'

                        echo "Exception Type    : ${e.getClass().getName()}"
                        echo "Exception Message : ${e.getMessage()}"

                        echo 'Dashboard publishing failed.'
                        echo 'Pipeline will continue to email diagnostics.'
                    }
                }
            }
        }


        stage('Archive Reports') {

            steps {

                script {

                    try {

                        echo '======================================================'
                        echo 'REPORT ARCHIVING STARTED'
                        echo '======================================================'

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

                            echo 'Report archiving completed'

                        } else {

                            echo 'WARNING: No reports available'
                            echo 'Report archiving skipped'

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

                echo "Current Build Result : ${currentBuild.currentResult}"
                echo "Job Name             : ${env.JOB_NAME}"
                echo "Build Number         : ${env.BUILD_NUMBER}"
                echo "Build URL            : ${env.BUILD_URL}"
                echo "Workspace            : ${env.WORKSPACE}"
                echo "Reports Available    : ${env.REPORTS_AVAILABLE}"

                def recipient =
                    'shalinig@softclouds.com'

                def buildResult =
                    currentBuild.currentResult

                def reportsAvailable =
                    env.REPORTS_AVAILABLE == 'true'

                def emailSubject

                def emailBody

                def attachmentPattern

                if (
                    buildResult == 'SUCCESS'
                    &&
                    reportsAvailable
                ) {

                    emailSubject =
                        "SUCCESS - Karate Automation - ${env.JOB_NAME} #${env.BUILD_NUMBER}"

                    emailBody = """

<html>

<body>

<h2>Karate Automation Execution Successful</h2>

<p>
The Karate automation execution completed successfully.
</p>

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
    <td><b>Reports</b></td>
    <td>AVAILABLE</td>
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

<p>
Reports are attached to this email.
</p>

</body>

</html>

"""

                    attachmentPattern =
                        'reports/**/*.html,reports/**/*.json,logs/**/*.log'

                } else {

                    emailSubject =
                        "ERROR - Karate Automation - ${env.JOB_NAME} #${env.BUILD_NUMBER}"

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
    <td><b>Reports Available</b></td>
    <td>${reportsAvailable}</td>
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

<h3>Problem Detected</h3>

<p>
The Jenkins build did not complete with a valid report execution.
</p>

<p>
Possible reasons:
</p>

<ul>

<li>Karate tests failed</li>

<li>Report generation failed</li>

<li>Reports directory was not created</li>

<li>Dashboard report was not generated</li>

<li>Report publishing failed</li>

<li>Build pipeline stage failed</li>

</ul>

<p>
This email was intentionally sent without report attachments for diagnostic purposes.
</p>

</body>

</html>

"""

                    attachmentPattern =
                        ''

                }


                echo '======================================================'
                echo 'EMAIL DETAILS'
                echo '======================================================'

                echo "Recipient          : ${recipient}"
                echo "Subject            : ${emailSubject}"
                echo "Build Result       : ${buildResult}"
                echo "Reports Available  : ${reportsAvailable}"
                echo "Attachment Pattern : ${attachmentPattern}"

                echo '======================================================'
                echo 'STARTING EMAILEXT'
                echo '======================================================'


                try {

                    if (
                        attachmentPattern
                        &&
                        attachmentPattern.trim()
                    ) {

                        echo 'Sending email WITH attachments'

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

                    } else {

                        echo 'Sending email WITHOUT attachments'

                        emailext(

                            to:
                                recipient,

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

                    echo 'If the email is not received, check:'

                    echo '1. Jenkins console for SMTP errors'
                    echo '2. Outlook Junk Email'
                    echo '3. Outlook quarantine'
                    echo '4. Microsoft 365 mail-flow rules'
                    echo '5. SMTP authentication configuration'


                } catch (Exception e) {

                    echo '======================================================'
                    echo 'EMAIL SENDING EXCEPTION'
                    echo '======================================================'

                    echo "Exception Type    : ${e.getClass().getName()}"
                    echo "Exception Message : ${e.getMessage()}"

                    echo 'Full Exception Stack Trace:'

                    e.printStackTrace()

                    echo '======================================================'

                    echo 'IMPORTANT: The email step failed.'
                    echo 'The original build result will be preserved.'

                }


                echo '======================================================'
                echo 'EMAIL PROCESSING COMPLETED'
                echo '======================================================'
            }
        }
    }
}