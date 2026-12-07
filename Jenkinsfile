
pipeline {
    agent any

    tools {
        jdk 'JDK17'
        maven 'Maven3'
    }

    environment {
        IMAGE_NAME = 'devops-platform'
        CONTAINER_NAME = 'devops-platform'
        APP_PORT = '8081'
    }

    stages {

        stage('Checkout') {
            steps {
                echo 'Checking out source code'
                checkout scm
            }
        }

        stage('Build') {
            steps {
                dir('application') {
                    sh 'mvn clean package -DskipTests'
                }
            }
        }

        stage('Test') {
            steps {
                dir('application') {
                    sh 'mvn test'
                }
            }
        }

        stage('Docker Build') {
            steps {
                sh 'docker build -t ${IMAGE_NAME}:latest application/'
            }
        }

        stage('Deploy') {
            steps {
                sh '''
                    docker rm -f ${CONTAINER_NAME} || true

                    docker run -d \
                        --name ${CONTAINER_NAME} \
                        -p ${APP_PORT}:8080 \
                        ${IMAGE_NAME}:latest
                '''
            }
        }

        
stage('Verify Deployment') {
    steps {
        sh '''
            echo "Waiting for application to become healthy..."

            for i in $(seq 1 30); do
                if curl -fsS http://localhost:${APP_PORT}/actuator/health; then
                    echo "Application is healthy!"
                    exit 0
                fi

                echo "Attempt $i: Application not ready. Retrying..."
                sleep 2
            done

            echo "Application health check failed!"
            docker logs ${CONTAINER_NAME}
            exit 1
        '''
    }
}

    }

    post {
        success {
            echo 'CI/CD Pipeline completed successfully!'
        }

        failure {
            echo 'CI/CD Pipeline failed. Check console output.'
        }
    }
}

