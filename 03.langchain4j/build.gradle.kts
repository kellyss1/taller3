plugins {
    id("java")
}

group = "com.programacion.distribuida"
version = "unspecified"

repositories {
    mavenCentral()
}

val lanchain4jVersion = "1.23.0"

dependencies {
    implementation("dev.langchain4j:langchain4j:$lanchain4jVersion")
    implementation("dev.langchain4j:langchain4j-embeddings:$lanchain4jVersion-beta33")
    implementation("dev.langchain4j:langchain4j-open-ai:${lanchain4jVersion}")
    implementation("ch.qos.logback:logback-classic:1.6.7")
}