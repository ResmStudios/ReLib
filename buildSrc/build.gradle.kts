import org.gradle.kotlin.dsl.repositories

plugins {
    id("java-gradle-plugin")
}

repositories {
    mavenCentral()
}

val gsonVersion = "2.14.0"
val lombokVersion = "1.18.46"

dependencies {
    implementation("com.google.code.gson:gson:${gsonVersion}")

    compileOnly("org.projectlombok:lombok:${lombokVersion}")
    annotationProcessor("org.projectlombok:lombok:${lombokVersion}")

    testCompileOnly("org.projectlombok:lombok:${lombokVersion}")
    testAnnotationProcessor("org.projectlombok:lombok:${lombokVersion}")
}

gradlePlugin {
    plugins {
        create("ModPublisher") {
            id = "mod-publisher"
            implementationClass = "io.github.thesmoothrere.modpublisher.ModPublisherPlugin"
        }
    }
}