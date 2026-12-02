pipeline {
    agent any

    tools {
        maven 'Maven-3'
        jdk 'JDK-21'
    }

    stages {
        stage('Checkout SCM') {
            steps {
                checkout scm
            }
        }

        stage('Build') {
            steps {
                sh 'mvn -B clean compile'
            }
        }

        stage('Test') {
            steps {
                sh 'mvn -B test'
            }
            post {
                always {
                    junit 'target/surefire-reports/*.xml'
                }
            }
        }

        stage('Deliver') {
            steps {
                sh 'mvn -B package -DskipTests'
                sh '''
                    JAR_FILE=$(ls target/*.jar | grep -v "original-" | head -n 1)
                    java -cp "$JAR_FILE" edu.usbi.Main | tee resultados-7a.txt
                '''
                archiveArtifacts artifacts: 'target/*.jar, resultados-7a.txt', fingerprint: true
            }
        }
    }
}
