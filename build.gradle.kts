plugins {
    id("java")
}
group = "org.example"
version = "1.0-SNAPSHOT"

repositories {
    mavenCentral()
}

java {
    toolchain {
        languageVersion.set(JavaLanguageVersion.of(17))
    }
}

repositories {
    mavenCentral()
}

dependencies {
    // ---------- API TESTING ----------
    testImplementation(platform("org.junit:junit-bom:5.10.0"))
    testImplementation("org.junit.jupiter:junit-jupiter")
    testRuntimeOnly("org.junit.platform:junit-platform-launcher")
    testImplementation("org.testng:testng:7.11.0")
    implementation("tools.jackson.core:jackson-databind:3.0.3")
    testImplementation("org.slf4j:slf4j-simple:2.0.17")
    implementation("io.github.cdimascio:dotenv-java:3.2.0")
    implementation("com.google.code.gson:gson:2.13.2")
    implementation("io.rest-assured:rest-assured:5.5.2")

    //testImplementation("org.testng:testng:7.11.0")
    testImplementation("org.testng:testng:7.10.2")
    implementation("org.seleniumhq.selenium:selenium-java:4.35.0")
    implementation("io.github.bonigarcia:webdrivermanager:6.3.2")
    testImplementation("org.assertj:assertj-core:3.27.3")
    implementation("org.apache.poi:poi:5.4.1")
    implementation("com.aventstack:extentreports:5.1.2")
    implementation("org.apache.poi:poi-ooxml:5.4.1")
    implementation("org.apache.logging.log4j:log4j-api:2.25.1")
}

tasks.test {
    useTestNG {
        val suite: String = if (project.hasProperty("suite")) {
            project.property("suite") as String
        } else {
            "smoke.xml"
        }
        println("Run test suite: $suite")
        suiteXmlFiles = listOf(file("src/test/resources/suites/$suite"))
        if (project.hasProperty("env")) {
            systemProperty("env", project.property("env") as String)
        }
    }
    maxParallelForks = Runtime.getRuntime().availableProcessors().coerceAtMost(1)
    testLogging {
        events("passed", "skipped", "failed", "standardOut", "standardError")
        showExceptions = true
        showCauses = true
        showStackTraces = true
        exceptionFormat = org.gradle.api.tasks.testing.logging.TestExceptionFormat.FULL
    }

    testLogging {
        events("passed", "failed", "skipped");
        showStandardStreams = true;
    }
}

// ===============================
// UI TEST
// ===============================
tasks.register<Test>("uiTest") {
    group = "verification"
    description = "Run UI Test"

    useTestNG {
        suites("src/test/resources/suites/ui.xml")
    }
}

// ===============================
// API TEST
// ===============================
tasks.register<Test>("apiTest") {
    group = "verification"
    description = "Run API Test"

    useTestNG {
        suites("src/test/resources/suites/api.xml")
    }
}

// ===============================
// REGRESSION TEST
// ===============================
tasks.register<Test>("regressionTest") {
    group = "verification"
    description = "Run Regression Test"

    useTestNG {
        suites("src/test/resources/suites/regression.xml")
    }
}