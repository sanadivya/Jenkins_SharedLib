def call(String ProjectName, String ImageTag, String DockerHubUser) {
    sh """
        docker buildx build \
            --platform linux/amd64 \
            --tag ${DockerHubUser}/${ProjectName}:${ImageTag} \
            --load .
    """
}
