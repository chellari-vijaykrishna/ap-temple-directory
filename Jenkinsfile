pipeline {
    agent any

    tools {
        maven 'maven'
    }

    parameters {
        choice(
            name: 'BRANCH_NAME',
            choices: ['main', 'dev', 'uat'],
            description: 'Select Git branch'
        )
    }

    stages {

        stage('Check Out') {
            steps {
                git branch: "${params.BRANCH_NAME}",
                    url: 'https://github.com/chellari-vijaykrishna/ap-temple-directory.git'
            }
        }

        stage('Compile') {
            steps {
                sh 'mvn compile'
            }
        }

        stage('Test') {
            steps {
                sh 'mvn test'
            }
        }

        stage('Build') {
            steps {
                sh 'mvn clean package'
            }
        }

        stage('Sonar') {
            steps {
                sh 'mvn sonar:sonar'
            }
        }

        stage('Nexus') {
            steps {
                sh 'mvn deploy'
            }
        }

        stage('Deploy') {
            steps {
                    sh '''
                        curl --fail --show-error \
  --user "vijay:password" \
  --upload-file target/ap-temple-directory.war \
  "http://18.61.173.49:8080/manager/text/deploy?path=/ap-temple-directory&update=true"
                    '''
                }
            }
    }
}
