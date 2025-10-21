package com.test.dist

//import model.dto.TestModel
import com.test.model.dto.TestModel
import org.springframework.web.bind.annotation.GetMapping
import org.springframework.web.bind.annotation.RequestBody
import org.springframework.web.bind.annotation.RequestMapping
import org.springframework.web.bind.annotation.RestController

@RestController
@RequestMapping("api/test2")
class TestDistController() {

    @GetMapping("test2")
    fun test(@RequestBody model: TestModel): TestModel {
        TODO()
    }
}