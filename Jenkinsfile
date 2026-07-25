// Declarative Pipeline used by the Jenkins job in Experiment 2.
// Demonstrates a build -> test -> archive CI flow driven from SCM.
pipeline {
    agent any

    tools {
        // 'M3' is the Maven installation name configured in
        // Manage Jenkins > Tools (see Task 7).
        maven 'M3'
    }

    stages {
        stage('Checkout') {
            steps {
                echo 'Checking out source from GitHub...'
                checkout scm
            }
        }
        stage('Build') {
            steps {
                echo 'Compiling the application...'
                bat 'mvn -B -DskipTests clean package'
            }
        }
        stage('Test') {
            steps {
                echo 'Running automated JUnit tests...'
                bat 'mvn -B test'
            }
        }
    }

    post {
        always {
            // Publish JUnit results and archive the built jar.
            junit 'target/surefire-reports/*.xml'
            archiveArtifacts artifacts: 'target/*.jar', fingerprint: true
        }
        success {
            echo 'Pipeline succeeded - build and tests passed.'
        }
        failure {
            echo 'Pipeline failed - check the console log.'
        }
    }
}
