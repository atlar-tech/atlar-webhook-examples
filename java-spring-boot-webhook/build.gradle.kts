plugins {
	java
	id("org.springframework.boot") version "4.2.0"
	id("io.spring.dependency-management") version "1.1.7"
	id("com.diffplug.spotless") version "8.12.0"
}

group = "com.example"
version = "0.0.1-SNAPSHOT"
java.sourceCompatibility = JavaVersion.VERSION_25

repositories {
	mavenCentral()
}

dependencies {
	implementation("org.springframework.boot:spring-boot-starter-web")
    implementation("commons-codec:commons-codec:1.23.0")
}

spotless {
  java {
    importOrder()
    removeUnusedImports()
    cleanthat().version("2.26") // has its own section below
    googleJavaFormat("2.0.0") // has its own section below
    formatAnnotations()  // fixes formatting of type annotations, see below
  }
}
