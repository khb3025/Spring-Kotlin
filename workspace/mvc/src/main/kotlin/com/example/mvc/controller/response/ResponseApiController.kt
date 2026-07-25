package com.example.mvc.controller.response

import com.example.mvc.model.http.UserRequest
import org.springframework.http.HttpStatus
import org.springframework.http.ResponseEntity
import org.springframework.web.bind.annotation.DeleteMapping
import org.springframework.web.bind.annotation.GetMapping
import org.springframework.web.bind.annotation.PathVariable
import org.springframework.web.bind.annotation.PostMapping
import org.springframework.web.bind.annotation.PutMapping
import org.springframework.web.bind.annotation.RequestBody
import org.springframework.web.bind.annotation.RequestMapping
import org.springframework.web.bind.annotation.RequestParam
import org.springframework.web.bind.annotation.RestController

@RestController
@RequestMapping("/api/response")
class ResponseApiController {
    // 1. get 4xx [400 : 비정상적 Param 전달 / 404 : Not Found]
    // http://localhost:8080/api/response/get-mapping?age=10 (GET Request Param을 안줬을 때 예제)
    @GetMapping("/get-mapping")
    fun getMapping(@RequestParam age: Int):String{ // Default -> age가 반드시 존재
        return "OK"
    }

    @GetMapping("/get-mapping2")
    fun getMapping2(@RequestParam age: Int?):String{ // @RequestParam(required = false) age:Int [동일]
        println(age)
        return "OK"
    }

    @GetMapping("/get-mapping3")
    fun getMapping3(@RequestParam age: Int?): ResponseEntity<String>{ // @RequestParam(required = false) age:Int [동일]
        /*
        // 1. age == null -> 400 Error
        // if(age == null) return ResponseEntity.badRequest().body("fail")  -> String 형태
        if(age == null) return ResponseEntity.status(400).body("age 값이 누락되었습니다.") // ResponseEntity<String>
        // 2. age < 20 -> 400 Error
        if(age < 20) return ResponseEntity.status(400).body("age 값이 20보다 커야합니다.")
        */

        age?.let{
            // age not null
            if(it < 20) return ResponseEntity.status(400).body("age 값이 20보다 커야합니다.")

        }?: kotlin.run{
            // age is null
            return ResponseEntity.status(400).body("age 값이 누락되었습니다.")
        }
        return ResponseEntity.ok("OK")
    }
    // 2. post 200
    @PostMapping("")
    fun postMapping(@RequestBody userRequest: UserRequest?):ResponseEntity<Any>{
        return ResponseEntity.status(200).body(userRequest)
    }

    // 3. put 201
    @PutMapping("")
    fun putMapping(@RequestBody userRequest: UserRequest?):ResponseEntity<UserRequest>{
        // 1. 기존 데이터가 없어서 새로 생성했다.
        return ResponseEntity.status(HttpStatus.CREATED).body(userRequest)
    }
    // 4. delete 500
    @DeleteMapping("/{id}")
    fun deleteMapping(@PathVariable id: Int):ResponseEntity<Any>{
        return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(null)
    }
}