pipeline {
    agent any

    // Names must match Manage Jenkins -> Tools
    tools {
        maven 'M3'
        jdk 'jdk21'
    }

    environment {
        DB_URL      = 'jdbc:postgresql://localhost:5432/zipnestDB'
        DB_USER     = 'postgres'
        DB_PASSWORD = credentials('zipnest-db-password')
    }

    stages {
        stage('Build') {
            steps {
				bat 'whoami'
                bat 'podman info'
                bat 'mvn -B clean package -DskipTests'
            }
        }
        stage('Unit Test') {
            steps {
                bat 'mvn -B test'
            }
            post {
                always {
                    junit 'target/surefire-reports/*.xml'
                }
            }
        }
        stage('Test') {
            steps {
                bat 'java -cp target\\zipnest.jar com.tcs.zipnest.test.CrudTest'
            }
        }
    }

    post {
        success {
            archiveArtifacts artifacts: 'target/zipnest.jar'
        }
    }
}