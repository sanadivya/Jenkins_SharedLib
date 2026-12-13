def call(Map config = [:]) {
    def imageName = config.imageName ?: error("Image name is required")
    def imageTag = config.imageTag ?: 'latest'
    def credentials = config.credentials ?: 'docker-hub-credentials'
    
    echo "Pushing Docker image: ${imageName}:${imageTag}"
    
    withCredentials([usernamePassword(
        credentialsId: credentials,
        usernameVariable: 'DOCKER_USERNAME',
        passwordVariable: 'DOCKER_PASSWORD'
    )]) {
        sh """
            echo "\$DOCKER_PASSWORD" | docker login -u "\$DOCKER_USERNAME" --password-stdin
            docker push ${imageName}:${imageTag}
            docker push ${imageName}:latest
        """
    }
}

// def call(String Project, String ImageTag, String DockerHubUser) {
//     withCredentials([usernamePassword(
//         credentialsId: 'docker',
//         usernameVariable: 'DH_USER',
//         passwordVariable: 'DH_TOKEN'
//     )]) {
//         writeFile file: '.docker-password', text: env.DH_TOKEN

//         try {
//             bat '''
//                 docker login -u "%DH_USER%" --password-stdin < ".docker-password"
//                 if errorlevel 1 exit /b 1
//             '''

//             bat "docker push ${DockerHubUser}/${Project}:${ImageTag}"
//         } finally {
//             bat 'if exist ".docker-password" del /q ".docker-password"'
//         }
//     }
// }
