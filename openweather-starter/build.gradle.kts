plugins {
    id("java")
    id("maven-publish")
}

group = "com.greatstep"
version = "1.0"

repositories {
    mavenCentral()
}

dependencies {
    // Spring
    implementation("org.springframework.boot:spring-boot-starter:3.5.7")

    // Guava
    implementation("com.google.guava:guava:33.5.0-jre")

    // Jackson
    implementation("com.fasterxml.jackson.core:jackson-databind:2.20.1")
    implementation("com.fasterxml.jackson.core:jackson-core:2.20.1")

    // TEST DEPENDENCIES - ДОБАВЬТЕ ЭТО
    testImplementation("org.junit.jupiter:junit-jupiter-api:5.10.0")
    testRuntimeOnly("org.junit.jupiter:junit-jupiter-engine:5.10.0")
    testImplementation("org.mockito:mockito-core:5.5.0")
    testImplementation("org.mockito:mockito-junit-jupiter:5.5.0")
    testImplementation("org.springframework.boot:spring-boot-starter-test:3.5.7")
}

tasks.test {
    useJUnitPlatform()
}
/**
 * Task for creating a JAR file containing the source code.
 * This JAR is useful for developers who want to examine the source code.
 */
val sourcesJar by tasks.registering(Jar::class) {
    archiveClassifier.set("sources")
    from(sourceSets.main.get().allSource)
}

/**
 * Task for creating a JAR file containing the JavaDoc documentation.
 * Provides API documentation for library users.
 */
val javadocJar by tasks.registering(Jar::class) {
    archiveClassifier.set("javadoc")
    from(tasks.javadoc)
    dependsOn(tasks.javadoc)
}

/**
 * Publishing configuration for Maven repository deployment.
 * Configures the artifacts to be published and the target repository.
 */
publishing {
    publications {
        create<MavenPublication>("mavenJava") {
            from(components["java"])
            artifact(sourcesJar.get())
            artifact(javadocJar.get())
        }
    }
    repositories {
        mavenLocal()
    }
}