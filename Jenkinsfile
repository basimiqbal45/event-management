pipeline {
    agent any
    triggers { githubPush() }
    stages {
        stage('Checkout') {
            steps { checkout scm }
        }
        stage('Compile') {
            steps { sh 'javac EventManagement.java' }
        }
        stage('Run') {
            steps { sh 'java EventManagement' }
        }
    }
    post {
        success { echo 'Java program compiled and ran successfully.' }
        failure { echo 'Build failed. Check the console output.' }
    }
}
