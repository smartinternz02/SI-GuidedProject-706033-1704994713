pipeline {
    agent any

    environment {
        KATALON_PROJECT_PATH = "${WORKSPACE}"
        TEST_SUITE_COLLECTION = 'Test Suites/TSC_CrossBrowser_TestCloud'
        EXECUTION_PROFILE = 'default'
        REPORT_DIR = "${WORKSPACE}/Reports"
    }

    stages {
        stage('Checkout Source') {
            steps {
                checkout scm
            }
        }

        stage('Execute Katalon Cross-Browser Suite') {
            steps {
                script {
                    // Requires KATALON_API_KEY credential configured in Jenkins for Katalon Runtime Engine / TestCloud
                    withCredentials([string(credentialsId: 'KATALON_API_KEY', variable: 'KRE_API_KEY')]) {
                        if (isUnix()) {
                            sh '''
                                katalonc -noSplash -runMode=console \
                                  -projectPath="${KATALON_PROJECT_PATH}/SI-GuidedProject-706033.prj" \
                                  -retry=0 -testSuiteCollectionPath="${TEST_SUITE_COLLECTION}" \
                                  -executionProfile="${EXECUTION_PROFILE}" \
                                  -apiKey="${KRE_API_KEY}" \
                                  -reportFolder="${REPORT_DIR}" \
                                  -reportFileName="CURA_Execution_Report"
                            '''
                        } else {
                            bat '''
                                katalonc -noSplash -runMode=console ^
                                  -projectPath="%KATALON_PROJECT_PATH%\\SI-GuidedProject-706033.prj" ^
                                  -retry=0 -testSuiteCollectionPath="%TEST_SUITE_COLLECTION%" ^
                                  -executionProfile="%EXECUTION_PROFILE%" ^
                                  -apiKey="%KRE_API_KEY%" ^
                                  -reportFolder="%REPORT_DIR%" ^
                                  -reportFileName="CURA_Execution_Report"
                            '''
                        }
                    }
                }
            }
        }

        stage('Publish Test Reports') {
            steps {
                junit allowEmptyResults: true, testResults: 'Reports/**/*.xml'
                archiveArtifacts artifacts: 'Reports/**/*', allowEmptyArchive: true
            }
        }
    }

    post {
        always {
            emailext(
                subject: "CURA Healthcare Automation Build #${env.BUILD_NUMBER} - ${currentBuild.currentResult}",
                body: """<p>Katalon Test Suite Collection execution completed.</p>
                         <p><b>Status:</b> ${currentBuild.currentResult}</p>
                         <p><b>Build URL:</b> <a href="${env.BUILD_URL}">${env.BUILD_URL}</a></p>
                         <p>Detailed HTML/CSV/JUnit reports are attached and archived in Jenkins.</p>""",
                mimeType: 'text/html',
                attachmentsPattern: 'Reports/**/*.html,Reports/**/*.csv',
                to: '${DEFAULT_RECIPIENTS}'
            )
        }
    }
}
