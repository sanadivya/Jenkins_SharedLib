def call(String Project, String ImageTag, String dockerhubuser) {
    withCredentials([usernamePassword(
        credentialsId: 'docker',
        passwordVariable: 'dockerhubpass',
        usernameVariable: 'dockerhubuser'
    )]) {
        bat '''
            echo %dockerhubpass% | docker login -u %dockerhubuser% --password-stdin
        '''
        bat """
            docker push %dockerhubuser%/${Project}:${ImageTag}
        """
    }
}

// def call(String Project, String ImageTag, String dockerhubuser){
//   withCredentials([usernamePassword(credentialsId: 'docker', passwordVariable: 'dockerhubpass', usernameVariable: 'dockerhubuser')]) {
//       sh "docker login -u ${dockerhubuser} -p ${dockerhubpass}"
//   }
//   sh "docker push ${dockerhubuser}/${Project}:${ImageTag}"
// }
