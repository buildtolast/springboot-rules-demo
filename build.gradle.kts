plugins {
    java
    id("org.springframework.boot") version "3.5.16"
    id("io.spring.dependency-management") version "1.1.7"
}

group = "com.codrite"
version = "0.0.1-SNAPSHOT"

java {
    toolchain {
        languageVersion = JavaLanguageVersion.of(21)
    }
}

repositories {
    mavenCentral()
}

// Patch-level overrides of versions managed by Spring Boot 3.5.16, to pick up
// security fixes (reported by osv-scanner in .github/workflows/audit.yml).
// Remove each one once Spring Boot manages that version or newer.
extra["tomcat.version"] = "10.1.63"
extra["jackson-bom.version"] = "2.21.10"
extra["netty.version"] = "4.1.137.Final"
extra["log4j2.version"] = "2.25.6"

dependencies {
    implementation("org.springframework.boot:spring-boot-starter")
    implementation("org.springframework.boot:spring-boot-starter-actuator")
    implementation("org.springframework.boot:spring-boot-starter-web")

    // Rule store (Mongo + Redis, per HANDOFF.md)
    implementation("org.springframework.boot:spring-boot-starter-data-mongodb")
    implementation("org.springframework.boot:spring-boot-starter-data-mongodb-reactive")
    implementation("org.springframework.boot:spring-boot-starter-data-redis")

    // Kafka Streams + spring-kafka
    implementation("org.springframework.kafka:spring-kafka")
    implementation("org.apache.kafka:kafka-streams")

    // JSON
    implementation("com.fasterxml.jackson.core:jackson-databind")
    implementation("com.fasterxml.jackson.datatype:jackson-datatype-jsr310")

    // Lombok
    compileOnly("org.projectlombok:lombok")
    annotationProcessor("org.projectlombok:lombok")
    testCompileOnly("org.projectlombok:lombok")
    testAnnotationProcessor("org.projectlombok:lombok")

    testImplementation("org.springframework.boot:spring-boot-starter-test")
    testImplementation("io.projectreactor:reactor-test")
    testImplementation("org.springframework.kafka:spring-kafka-test")

    constraints {
        // Transitive via kafka-clients; versions pulled in have security advisories.
        implementation("org.xerial.snappy:snappy-java:1.1.10.12")
        implementation("at.yawk.lz4:lz4-java:1.11.4")
    }
}

tasks.withType<Test> {
    useJUnitPlatform()
}
