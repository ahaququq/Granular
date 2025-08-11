plugins {
	kotlin("jvm") version "2.2.0"
}

group = "io.github.ahaququq"
version = "1.0-SNAPSHOT"

repositories {
	mavenCentral()
}

dependencies {
	testImplementation(kotlin("test"))
	implementation("com.xenomachina:kotlin-argparser:${properties["kotlin_argparser_version"]}")
}

tasks.test {
	useJUnitPlatform()
}
kotlin {
	jvmToolchain(23)
}