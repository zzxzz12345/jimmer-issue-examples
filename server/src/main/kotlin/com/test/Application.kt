package com.test

import org.babyfish.jimmer.client.EnableImplicitApi
import org.springframework.boot.autoconfigure.AutoConfiguration
import org.springframework.boot.autoconfigure.SpringBootApplication
import org.springframework.boot.context.properties.ConfigurationPropertiesScan
import org.springframework.boot.context.properties.EnableConfigurationProperties
import org.springframework.boot.runApplication


@SpringBootApplication(scanBasePackages = ["com.test"])
@AutoConfiguration
@EnableImplicitApi
@EnableConfigurationProperties
@ConfigurationPropertiesScan("com.test")
class Application


fun main(args: Array<String>) {
    runApplication<Application>(*args)
}