import org.gradle.kotlin.dsl.repositories

plugins {
    id("java-gradle-plugin")
}

repositories {
    mavenCentral()
}

val gsonVersion = "2.14.0"

dependencies {
    implementation("com.google.code.gson:gson:${gsonVersion}")
}

gradlePlugin {
    plugins {
        create("ModPublisher") {
            id = "mod-publisher"
            implementationClass = "io.github.thesmoothrere.modpublisher.ModPublisherPlugin"
        }
    }
}