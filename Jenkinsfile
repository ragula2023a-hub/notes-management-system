pipeline {
    agent any

    tools {
        jdk 'jdk17'
        maven 'maven3'
    }

    stages {
        stage('Checkout') {
            steps {
                checkout scm
            }
        }

        stage('Build and Test') {
            steps {
                bat 'mvn clean test package'
            }
        }

        stage('Build Docker Image') {
            steps {
                bat 'docker build -t notes-management-system:latest .'
            }
        }

        stage('Run Docker Container') {
            steps {
                bat 'docker stop notes-management-container || exit 0'
                bat 'docker rm notes-management-container || exit 0'
                bat 'docker run -d -p 8083:8080 --name notes-management-container notes-management-system:latest'
            }
        }
    }
}
