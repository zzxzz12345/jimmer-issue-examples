package com.test

import com.test.model.dto.TestModel
import org.babyfish.jimmer.sql.kt.KSqlClient
import org.springframework.web.bind.annotation.GetMapping
import org.springframework.web.bind.annotation.RequestBody
import org.springframework.web.bind.annotation.RequestMapping
import org.springframework.web.bind.annotation.RestController

@RestController
@RequestMapping("api/test1")
class TestController(private val client: KSqlClient) {

    @GetMapping
    fun test(@RequestBody model: TestModel): TestModel {
        TODO()
    }
}