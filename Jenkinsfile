pipeline {
    agent any
    tools {
        jdk 'JDK-17'
    }
    stages {
        stage('Checkout') {
            steps {
                checkout scm
            }
        }
        stage('Gradle build') {
            steps {
                sh 'chmod +x ./gradlew && ./gradlew clean build --no-daemon'
            }
        }
    }
    post {
        always {
            junit testResults: '**/build/test-results/test/*.xml', allowEmptyResults: true
        }
    }
}
