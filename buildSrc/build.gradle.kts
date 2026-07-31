plugins {
    id("java-gradle-plugin")
}

repositories {
    mavenCentral()
}

java {
    toolchain {
        languageVersion.set(JavaLanguageVersion.of(25))
    }
}


val gsonVersion = "2.14.0"
val okHtppVersion = "5.4.0"

dependencies {
    implementation("com.google.code.gson:gson:$gsonVersion")
    implementation("com.squareup.okhttp3:okhttp:$okHtppVersion")
}

gradlePlugin {
    plugins {
        create("ModPublisher") {
            id = "mod-publisher"
            implementationClass = "io.github.thesmoothrere.modpublisher.ModPublisherPlugin"
        }
    }
}
