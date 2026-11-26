plugins {
    `java-library`
    `maven-publish`
    id("com.google.protobuf") version "0.9.6"
}

group = "com.leavemanagement"
version = "0.1.0"

java { toolchain { languageVersion.set(JavaLanguageVersion.of(17)) } }

repositories { mavenCentral() }

// 1.85.1 is needed: older protoc-gen-grpc-java builds are Intel-only and won't run on Apple Silicon without Rosetta
val grpcVersion = "1.85.1"
val protobufVersion = "4.36.2"

dependencies {
    api("io.grpc:grpc-protobuf:$grpcVersion")
    api("io.grpc:grpc-stub:$grpcVersion")
    api("com.google.protobuf:protobuf-java:$protobufVersion")
    compileOnly("javax.annotation:javax.annotation-api:1.3.2") // used by the generated code
}

protobuf {
    protoc { artifact = "com.google.protobuf:protoc:$protobufVersion" }
    plugins { create("grpc") { artifact = "io.grpc:protoc-gen-grpc-java:$grpcVersion" } }
    generateProtoTasks { all().forEach { it.plugins { create("grpc") } } }
}

publishing {
    publications { create<MavenPublication>("maven") { from(components["java"]) } }
}
