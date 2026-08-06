// Declarative CI/CD pipeline for DevOps Lab Experiment 3.
// Automates the full delivery flow end to end:
//     Checkout -> Build -> Test -> Deploy
// The same repository is used as Experiment 2; here the pipeline is
// extended with a Deploy stage to make it a complete CI/CD pipeline.
pipeline {
    agent any

    tools {
        // 'M3' is the Maven installation name configured in
        // Manage Jenkins > Tools.
        maven 'M3'
    }

    options {
        timestamps()
        // Keep the last 10 builds so the stage view stays tidy.
        buildDiscarder(logRotator(numToKeepStr: '10'))
    }

    stages {
        stage('Checkout') {
            steps {
                echo 'Stage 1/4 - Checking out source from GitHub...'
                checkout scm
            }
        }
        stage('Build') {
            steps {
                echo 'Stage 2/4 - Compiling and packaging the application...'
                bat 'mvn -B -DskipTests clean package'
            }
        }
        stage('Test') {
            steps {
                echo 'Stage 3/4 - Running automated JUnit tests...'
                bat 'mvn -B test'
            }
            post {
                always {
                    // Publish the JUnit results so the Test stage turns
                    // red the moment an assertion fails.
                    junit 'target/surefire-reports/*.xml'
                }
            }
        }
        stage('Deploy') {
            steps {
                echo 'Stage 4/4 - Deploying the built artifact...'
                // Publish the jar to a versioned release folder and run a
                // smoke test; the build number tags the release.
                bat "scripts\\deploy.bat ${env.BUILD_NUMBER}"
            }
        }
    }

    post {
        success {
            archiveArtifacts artifacts: 'target/*.jar', fingerprint: true
            echo 'CI/CD pipeline SUCCESS - built, tested and deployed.'
        }
        failure {
            echo 'CI/CD pipeline FAILED - check the stage that turned red.'
        }
    }
}
