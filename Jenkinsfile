pipeline{
    agent any
    environment {
        USER_NAME = 'abdou-karim.diop'
         PROJECT_NAME = "alif-classes-service"
         dockerImageVersion = '1.0.0'
         repo = "${JOB_NAME}"
         DOCKER_REGISTRY_USER= 'karimux'
         DOCKER_REGISTRY_USER_PASSWORD= 'Adama7812@%!'
         TOKEN_SONAR= '562c59dcdb5867f14126cc9107ba6205ecbb8046'
        }
    tools {
        maven 'maven'
        dockerTool 'DOCKER'
    }
    stages{

            stage('SCM Checkout') {
              steps {
                 git(branch: 'develop', credentialsId: 'gitlab',  url:'${GITLAB_URL}/alif/alif-classes-service.git')
              }
         }
           stage('Check Packages'){
                steps{
                    sh script: 'mvn clean install -Dmaven.test.skip=true'
                }
            }

              stage('SonarQube analysis') {
              steps{
              withSonarQubeEnv(credentialsId: 'sonar', installationName:"SonarForgeAtos") {
                  sh "mvn sonar:sonar -Dsonar.projectKey=${env.PROJECT_NAME} -Dsonar.host.url=${SONARQUBE_URL} -Dsonar.login=${TOKEN_SONAR}"
              }
              }
              }
        stage('Upload Jar to nexus'){
            steps{
                
                nexusArtifactUploader artifacts: [
                    [
                        artifactId: 'alif-classes-service',
                        classifier: '',
                        file: 'target/alif-classes-service-0.0.1-SNAPSHOT.jar',
                        type: 'jar'
                    ]
                ],
                credentialsId: 'nexus',
                groupId: 'sn.atos.net.alif',
                nexusUrl: '${NEXUS_URL}',
                nexusVersion: 'nexus3',
                protocol: 'http',
                repository: 'alif-classes-service-snapshots',
                version: '0.0.1-SNAPSHOT'
            }
        }
           
                    stage('Build Image'){
                          steps{
                            script {
                             sh "docker build -t ${DOCKER_REGISTRY_URL}/${env.PROJECT_NAME} ."
                            }
                          }
                        }
                    stage('Connect To Registry'){
                        steps{
                            sh "docker logout"
                            sh "docker login ${DOCKER_REGISTRY_URL} --username ${env.DOCKER_REGISTRY_USER} --password ${env.DOCKER_REGISTRY_USER_PASSWORD}"
                        }
                    }
                    stage ('Push Docker Image'){
                        steps{
                            script{
                      
                          sh "docker push ${DOCKER_REGISTRY_URL}/${env.PROJECT_NAME}"
                        }
                        }
                    }


                    stage ('Delete Tempory Image'){
                        steps{
                        sh "docker rmi ${DOCKER_REGISTRY_URL}/${env.PROJECT_NAME}"
                    }
                    }

                        }
                            		 post {
   			 failure {
       			 mail to: ''+"${env.USER_NAME}"+'@atos.net,cheikh-ahmadou-bamba.diop@atos.net',
             		subject: "**Failed Pipeline**: ${currentBuild.fullDisplayName}",
             		body: "Something is wrong with ${env.BUILD_URL}"
    }
             success{
                mail to: ''+"${env.USER_NAME}"+'@atos.net,cheikh-ahmadou-bamba.diop@atos.net',
                 subject: "**Success Pipeline**:${currentBuild.fullDisplayName}",
           		    body: "Success of your build, here is the link of the build ${env.BUILD_URL}"
                        }
}
              }


