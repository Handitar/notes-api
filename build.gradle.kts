plugins {
	id("org.springframework.boot") version "3.5.14"
	id("io.spring.dependency-management") version "1.1.7"
	java
}

group = "com.example"
version = "0.0.1-SNAPSHOT"

java {
	toolchain {
		languageVersion = JavaLanguageVersion.of(17)
	}
}

repositories {
	mavenCentral()
}

dependencies {
	implementation("org.springframework.boot:spring-boot-starter-web")         // Spring MVC
	implementation("org.springframework.boot:spring-boot-starter-data-jpa")    // Spring Data JPA
	implementation("org.springframework.boot:spring-boot-starter-validation")  // Jakarta Validation
	implementation("org.flywaydb:flyway-core")                                 // Flyway

	runtimeOnly("com.h2database:h2")                                           // H2 (in-memory)

	testImplementation("org.springframework.boot:spring-boot-starter-test")
}

tasks.withType<Test> {
	useJUnitPlatform()
}