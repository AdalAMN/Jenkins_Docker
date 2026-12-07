pipeline {
    agent any

    stages {
        stage('Checkout') {
            steps {
                checkout scm
            }
        }

        stage('Verificar Docker') {
            steps {
                bat 'docker --version'
                bat 'docker compose version'
            }
        }

        stage('Build (container)') {
            steps {
                bat 'docker compose -f docker-compose.build.yml up --abort-on-container-exit --exit-code-from build'
            }
            post {
                always {
                    bat 'docker compose -f docker-compose.build.yml down'
                }
            }
        }

        stage('Test (container)') {
            steps {
                bat 'docker compose -f docker-compose.test.yml up --abort-on-container-exit --exit-code-from test'
            }
            post {
                always {
                    bat 'docker compose -f docker-compose.test.yml down'
                }
            }
        }
    }

    post {
        success { echo 'Pipeline concluido com SUCESSO.' }
        failure { echo 'Pipeline FALHOU.' }
    }
}