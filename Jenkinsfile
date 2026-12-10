pipeline {
    agent any

    parameters {
        choice(
            name: 'SUITE_TAG',
            choices: ['ALL', '@smoke', '@checkout', '@productDetails'],
            description: 'Select Cucumber tag suite to run'
        )
        booleanParam(
            name: 'HEADLESS',
            defaultValue: true,
            description: 'Run Chromium headlessly inside Docker Selenium Grid'
        )
    }

    environment {
        PATH = "/opt/homebrew/bin:/usr/local/bin:/Applications/Docker.app/Contents/Resources/bin:${env.HOME}/.docker/bin:${env.PATH}"
        GRID_URL = 'http://localhost:4444'
    }

    stages {
        stage('Checkout') {
            steps {
                checkout scm
            }
        }

        stage('Start Selenium Grid') {
            steps {
                sh 'docker compose up -d'
                sh '''
                    echo "Waiting for Selenium Grid to become ready..."
                    for i in $(seq 1 30); do
                        if curl -sf "${GRID_URL}/status" | grep -Eq '"ready":[[:space:]]*true'; then
                            echo "Selenium Grid is ready."
                            exit 0
                        fi
                        sleep 2
                    done
                    echo "Selenium Grid did not become ready in time."
                    exit 1
                '''
            }
        }

        stage('Run BDD Tests') {
            steps {
                script {
                    def tagFilter = params.SUITE_TAG == 'ALL'
                        ? ''
                        : "-Dcucumber.filter.tags=${params.SUITE_TAG}"

                    sh """
                        mvn clean test \
                            -DgridUrl=${GRID_URL} \
                            -Dheadless=${params.HEADLESS} \
                            ${tagFilter}
                    """
                }
            }
        }
    }

    post {
        always {
            sh 'mvn allure:report || true'
            archiveArtifacts(
                artifacts: 'target/allure-results/**, target/site/allure-maven-plugin/**, target/cucumber-report.html, target/cucumber.json, target/logs/framework.log',
                allowEmptyArchive: true
            )
            sh 'docker compose down || true'
        }
    }
}
