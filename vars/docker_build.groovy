def call(String ProjectName, String ImageTag, String DockerHubUser) {
    sh """
        docker buildx build \
            --no-cache \
            --platform linux/amd64 \
            --tag ${DockerHubUser}/${ProjectName}:${ImageTag} \
            --load .
    """
}
