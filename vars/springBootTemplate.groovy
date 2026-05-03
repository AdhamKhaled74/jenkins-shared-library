def call( Map config =[:]){

    // PARAMETERS (DYNAMIC)
    def imageName = config.imageName
    def imageTag  = config.imageTag ?: "latest"
    def port       = config.port ?: 8081
    def repoUrl    = config.repoUrl

    pipeline{
        agent any

        // TOOLS
        tools {
            maven 'mvn'
            jdk 'JDK-17'
        }

        // ENVIRONMENT
        environment {
            IMAGE_NAME = imageName
            IMAGE_TAG  = imageTag
            APP_PORT   = port
        }    

        stages {

            // 1_CLONE
            stage('Clone'){
                steps{
                    git branch: 'main', url: repoUrl
                }
            }

            // 2_CHANGE CONFIG
            stage('Change Config'){
                steps{
                    sh ' echo server.port = ${port} >> src/main/resources/application.properties'
                }
            }

            // 3_COMPILE
            stage('Compile'){
                steps{
                    sh ' mvn clean compile '
                }
            }


            // 4_TEST
            stage('Test'){
                steps{
                    sh ' mvn test '
                }
            }


            // 5_PACKAGE
            stage('Package'){
                steps{
                    sh ' mvn package -DskipTests '
                }
            }


            // 6_DOCKER BUILD
            stage('Docker Build'){
                steps{
                    sh ' docker build -t ${imageName}:${imageTag} . '
                }
            }


            // 7_DOCKER PUSH
            stage('Docker Push'){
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

            // 8_DEPLOY
            stage('Deploy'){
                steps {
                    sh """
                        docker stop ${imageName} || true
                        docker rm ${imageName} || true
                        docker run -d -p ${port}:${port} --name ${imageName} ${imageName}:${imageTag}
                    """
                }
            }
        }    
    }    
}