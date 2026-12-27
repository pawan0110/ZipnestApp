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
        stage('SonarQube Scan') {
            steps {
                withSonarQubeEnv('sonarqube') {
                    bat 'mvn -B org.sonarsource.scanner.maven:sonar-maven-plugin:sonar -Dsonar.projectKey=zipnest'
                }
            }
        }
        stage('Quality Gate') {
            steps {
                timeout(time: 5, unit: 'MINUTES') {
                    waitForQualityGate abortPipeline: true
                }
            }
        }
        stage('Test') {
            steps {
                bat 'java -cp target\\zipnest.jar com.tcs.zipnest.test.CrudTest'
            }
        }
        stage('Image Build') {
            steps {
                bat 'podman build -t zipnest:%BUILD_NUMBER% .'
            }
        }
        stage('Image Push') {
            steps {
                bat 'podman push --tls-verify=false zipnest:%BUILD_NUMBER% localhost:5000/zipnest:%BUILD_NUMBER%'
            }
        }
        stage('Deploy to Dev') {
            steps {
                bat 'podman run --rm --tls-verify=false -e DB_PASSWORD -e DB_URL=jdbc:postgresql://host.containers.internal:5432/zipnestDB localhost:5000/zipnest:%BUILD_NUMBER%'
            }
        }
         stage('Approval') {
            steps {
                timeout(time: 10, unit: 'MINUTES') {
                    input message: "Promote zipnest:${env.BUILD_NUMBER}?", ok: 'Approve'
                }
            }
        }
        stage('Promote') {
            steps {
                bat 'podman tag localhost:5000/zipnest:%BUILD_NUMBER% localhost:5000/zipnest:qa'
                bat 'podman push --tls-verify=false localhost:5000/zipnest:qa'
            }
        }
    }

    post {
        success {
            archiveArtifacts artifacts: 'target/zipnest.jar'
        }
    }
}