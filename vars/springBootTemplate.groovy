def call(Map config = [:]) {

    def imageName = config.imageName
    def imageTag  = config.imageTag ?: "latest"
    def port      = config.port ?: 8081
    def repoUrl   = config.repoUrl

    pipeline {

        agent any

        tools {
            maven 'mvn'
            jdk 'JDK-17'
        }

        stages {

            stage('Clone') {
                steps {
                    git url: repoUrl, branch: 'main'
                }
            }

            stage('Change Config') {
                steps {
                    sh "echo server.port=${port} >> src/main/resources/application.properties"
                }
            }

            stage('Compile') {
                steps {
                    sh 'mvn clean compile'
                }
            }

            stage('Test') {
                steps {
                    sh 'mvn test'
                }
            }

            stage('Package') {
                steps {
                    sh 'mvn package -DskipTests'
                }
            }

            stage('Docker Build') {
                steps {
                    sh "docker build -t ${imageName}:${imageTag} ."
                }
            }

            stage('Docker Push') {
                steps {
                    withCredentials([usernamePassword(
                        credentialsId: 'dockerhub-creds',
                        usernameVariable: 'USER',
                        passwordVariable: 'PASS'
                    )]) {
                        sh """
                            echo $PASS | docker login -u $USER --password-stdin
                            docker push ${imageName}:${imageTag}
                        """
                    }
                }
            }

            stage('Deploy') {
                steps {
                   script {
                     def containerName = imageName.replaceAll("/", "-")

                    sh """
                        docker stop ${containerName} || true
                        docker rm ${containerName} || true
                        docker run -d -p ${port}:${port} --name ${containerName} ${imageName}:${imageTag}
                    """
                   }
                }
            }
        }
    }
}