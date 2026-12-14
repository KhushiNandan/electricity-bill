
pipeline {

    agent any

    tools {
        jdk 'JDK 25'
        maven 'maven3'
    }

    environment {
        DOCKER_REPO = 'khushinandan/jenkins-ele'
    }

    stages {

        stage('SCM Synchronization') {
            steps {
                echo 'Fetching source code from GitHub'
                checkout scm
            }
        }

        stage('Static Verification') {
            steps {
                echo 'Validating Maven project'
                bat 'mvn validate'
            }
        }

        stage('Compilation & Automated Testing') {
            steps {
                echo 'Compiling and executing JUnit tests'
                bat 'mvn clean package'
            }
            post {
                always {
                    junit '**/target/surefire-reports/*.xml'
                }
            }
        }

        stage('SonarQube Analysis') {
            steps {
                echo 'Starting SonarQube analysis'
                withSonarQubeEnv('SonarQube-Local') {
                    bat '''
                    mvn org.sonarsource.scanner.maven:sonar-maven-plugin:5.2.0.4988:sonar ^
                    -Dsonar.projectKey=jenkins-bill ^
                    -Dsonar.projectName=jenkins-bill
                    '''
                }
            }
        }

        stage('Docker Build') {
            steps {
                echo 'Building Electricity Bill Docker image'
                bat 'docker build -t %DOCKER_REPO%:latest .'
            }
        }

    }

    post {
        success {
            echo 'Build, testing, SonarQube and Docker completed!'
        }
        failure {
            echo 'Pipeline failed. Check Console Output.'
        }
    }
}
