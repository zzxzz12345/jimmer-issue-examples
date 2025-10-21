import tech.argonariod.gradle.jimmer.JimmerLanguage

plugins {
    alias(libs.plugins.kotlin.jvm)
    alias(libs.plugins.kotlin.spring)
    alias(libs.plugins.ksp)
    alias(libs.plugins.jimmer)
    alias(libs.plugins.spring.boot)
    alias(libs.plugins.spring.dependency.management)
}

val jimmerVersion: String by project

springBoot {
    mainClass.set("todo")
}

jimmer {
    language = JimmerLanguage.KOTLIN
    ormCompileOnly = true
    dto {
        dirs = mutableListOf("src/main/kotlin")
        mutable = true
    }
    // 设定 jimmer 依赖版本，此处也可以使用 "latest.release" 或 "0.+" 等版本范围表达式
    version = jimmerVersion
}

dependencies {
    implementation(project(":model"))
    implementation(libs.jimmer.starter)
    implementation(libs.spring.boot.starter)
    implementation(libs.spring.boot.starter.web)
    implementation("com.h2database:h2:2.3.232")
}
