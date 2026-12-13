def call() {
    dependencyCheck(
        additionalArguments: '--scan ./ --format XML --out reports',
        odcInstallation: 'OWASP'
    )

    dependencyCheckPublisher(
        pattern: '**/dependency-check-report.xml'
    )
}

// def call() {
//     withCredentials([string(
//         credentialsId: 'nvd-api-key',
//         variable: 'NVD_API_KEY'
//     )]) {
//         dependencyCheck(
//             additionalArguments: "--scan . --format XML --out . --nvdApiKey ${NVD_API_KEY}",
//             odcInstallation: 'OWASP'
//         )
//     }

//     dependencyCheckPublisher(
//         pattern: '**/dependency-check-report.xml'
//     )
// }
