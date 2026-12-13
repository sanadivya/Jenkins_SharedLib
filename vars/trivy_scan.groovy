def call(){
  sh "/opt/homebrew/bin/trivy fs ."
}

// def call() {
//     bat '''
//         docker run --rm ^
//         -v "%WORKSPACE%:/work" ^
//         aquasec/trivy:latest ^
//         fs --scanners vuln,misconfig,secret ^
//         --exit-code 0 ^
//         /work
//     '''
// }
