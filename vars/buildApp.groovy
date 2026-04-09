def call(Map config) {
    stage('Build') {
        echo "Building app: ${config.appName}"
        echo "Image: ${config.imageName}:${config.imageTag}"
        bat "docker build -t ${config.imageName}:${config.imageTag} ."
    }
}
