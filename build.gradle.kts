plugins {
    id("java")
    id("org.springframework.boot") version "3.4.2"
    id("io.spring.dependency-management") version "1.1.7"
}

group = "be.kdg.evalebike"
version = "1.0-SNAPSHOT" //rename it

repositories {
    mavenCentral()
}

// Added as some of us were having the following error:
//C:\KdG2\prog3\evalebike\src\main\java\be\kdg\evalebike\security\UserDetailsServiceImp.java:24: error: patterns in switch statements are a preview feature and are disabled by default.
//case Technician t -> role = Role.TECHNICIAN;
//^
//(use --enable-preview to enable patterns in switch statements)

java {
    toolchain.languageVersion.set(JavaLanguageVersion.of(21))
}

tasks.withType<JavaCompile>().configureEach {
    options.compilerArgs.add("--enable-preview")
}

tasks.withType<JavaExec>().configureEach {
    jvmArgs = listOf("--enable-preview")
}

tasks.withType<Test>().configureEach {
    jvmArgs = listOf("--enable-preview")
}

dependencies {
    implementation("org.springframework.boot:spring-boot-starter-data-jpa")
    implementation("org.springframework.boot:spring-boot-starter-thymeleaf")
    implementation("org.springframework.boot:spring-boot-starter-web")
    implementation("org.springframework.boot:spring-boot-starter-security")
    developmentOnly("org.springframework.boot:spring-boot-devtools")
    runtimeOnly("org.postgresql:postgresql")
    runtimeOnly("org.webjars:bootstrap:5.3.3")
    testImplementation("org.springframework.boot:spring-boot-starter-test")
    testRuntimeOnly("org.junit.platform:junit-platform-launcher")
    implementation("org.springframework.boot:spring-boot-starter-validation")
    implementation ("org.apache.commons:commons-csv:1.9.0")
    implementation ("com.google.zxing:core:3.5.2")
    implementation ("com.google.zxing:javase:3.5.2")
    implementation("org.mapstruct:mapstruct:1.6.3")
    annotationProcessor("org.mapstruct:mapstruct-processor:1.6.3")
    implementation("org.springframework.security:spring-security-test")
}

tasks.withType<Test> {
    useJUnitPlatform()
    reports {
        junitXml.required.set(true)
        html.required.set(true)
    }
}