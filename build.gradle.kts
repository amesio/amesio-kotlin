plugins {
    kotlin("jvm") version "2.4.21"
    kotlin("plugin.serialization") version "2.4.21"
    `maven-publish`
    signing
}

group = "com.amesio"
version = "1.0.8"

repositories {
    mavenCentral()
}

dependencies {
    implementation("org.jetbrains.kotlinx:kotlinx-serialization-json:1.13.0")
}

kotlin {
    jvmToolchain(21)
}

// Maven Central wants sources and javadoc beside the jar.
java {
    withSourcesJar()
    withJavadocJar()
}

publishing {
    publications {
        create<MavenPublication>("maven") {
            artifactId = "amesio-kotlin"
            from(components["java"])

            pom {
                name.set("Amesio Kotlin SDK")
                description.set("Kotlin SDK for the Amesio public API")
                url.set("https://amesio.com/business/docs/sdks/kotlin")

                licenses {
                    license {
                        name.set("Apache-2.0")
                        url.set("https://www.apache.org/licenses/LICENSE-2.0")
                    }
                }

                developers {
                    developer {
                        name.set("Amesio")
                        email.set("support+open-source@amesio.com")
                        organization.set("Amesio")
                        organizationUrl.set("https://amesio.com")
                    }
                }

                scm {
                    url.set("https://github.com/amesio/amesio-kotlin")
                    connection.set("scm:git:https://github.com/amesio/amesio-kotlin.git")
                    developerConnection.set("scm:git:ssh://git@github.com/amesio/amesio-kotlin.git")
                }

                issueManagement {
                    system.set("GitHub")
                    url.set("https://github.com/amesio/amesio-kotlin/issues")
                }
            }
        }
    }

    // A Maven layout on disk, with checksums, that Dockerfile.publish zips and
    // uploads to the Central Portal as one deployment bundle.
    repositories {
        maven {
            name = "staging"
            url = uri(layout.buildDirectory.dir("staging-deploy"))
        }
    }
}

// Signed only when a key is given (Dockerfile.publish), so a local build or
// the validate stage needs none.
signing {
    val signingKey = System.getenv("GPG_SIGNING_KEY")
    val signingPassphrase = System.getenv("GPG_PASSPHRASE")

    isRequired = !signingKey.isNullOrBlank()

    if (!signingKey.isNullOrBlank()) {
        useInMemoryPgpKeys(signingKey, signingPassphrase)
        sign(publishing.publications["maven"])
    }
}
