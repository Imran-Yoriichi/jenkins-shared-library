def call(Map config) {
    stage('Push to Docker Hub') {
        withCredentials([usernamePassword(
            credentialsId: 'dockerhub-creds',
            usernameVariable: 'DOCKER_USER',
            passwordVariable: 'DOCKER_PASS'
        )]) {
            bat "docker login -u %DOCKER_USER% -p %DOCKER_PASS%"
            bat "docker push ${config.imageName}:${config.imageTag}"
            bat "docker push ${config.imageName}:latest"
        }
    }
}
