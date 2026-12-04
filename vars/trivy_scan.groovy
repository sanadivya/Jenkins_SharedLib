def call() {
    bat '''
        docker run --rm ^
        -v "%WORKSPACE%:/work" ^
        aquasec/trivy:latest ^
        fs --scanners vuln,misconfig,secret ^
        --exit-code 0 ^
        /work
    '''
}

// def call(){
//   sh "trivy fs ."
// }
