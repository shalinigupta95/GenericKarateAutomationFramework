pipeline {

    agent any

    stages {

        stage('Checkout') {

            steps {

                checkout scm
            }
        }

        stage('Execute Karate Tests') {

            steps {

                bat 'mvn clean test'
            }
        }

        stage('Publish Dashboard') {

            steps {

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
            }
        }

        stage('Archive Reports') {

            steps {

                archiveArtifacts(
                    artifacts: '''
                        reports/**/*.html,
                        reports/**/*.json,
                        logs/**/*.log
                    ''',
                    allowEmptyArchive: false,
                    fingerprint: true
                )
            }
        }
    }

    post {

        success {

            emailext(

                to: 'YOUR_OUTLOOK_EMAIL@company.com',

                subject:
                    "SUCCESS - Karate Automation - ${env.JOB_NAME} #${env.BUILD_NUMBER}",

                mimeType: 'text/html',

                body: """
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
""",

                attachmentsPattern:
                    'reports/**/*.html,reports/**/*.json,logs/**/*.log',

                attachLog: false
            )
        }
    }
}