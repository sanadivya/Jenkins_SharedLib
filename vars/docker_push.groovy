def call(String Project, String ImageTag, String dockerhubuser){
  withCredentials([usernamePassword(credentialsId: 'docker', passwordVariable: 'dockerhubpass', usernameVariable: 'dockerhubuser')]) {
      sh "docker login -u ${dockerhubuser} -p ${dockerhubpass}"
  }
  sh "docker push ${dockerhubuser}/${Project}:${ImageTag}"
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
