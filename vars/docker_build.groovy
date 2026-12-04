def call(String ProjectName, String ImageTag, String DockerHubUser) {
    bat """
        docker build -t ${DockerHubUser}/${ProjectName}:${ImageTag} .
    """
}

// Define function
// def call(String ProjectName, String ImageTag, String DockerHubUser){
//   sh "docker build -t ${DockerHubUser}/${ProjectName}:${ImageTag} ."
// }
