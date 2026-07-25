package com.example.mvc.controller.put

import com.example.mvc.model.http.Result
import com.example.mvc.model.http.UserRequest
import com.example.mvc.model.http.UserResponse
import jakarta.validation.Valid
import org.springframework.http.ResponseEntity
import org.springframework.validation.BindingResult
import org.springframework.validation.FieldError
import org.springframework.validation.annotation.Validated
import org.springframework.web.bind.annotation.PutMapping
import org.springframework.web.bind.annotation.RequestBody
import org.springframework.web.bind.annotation.RequestMapping
import org.springframework.web.bind.annotation.RequestMethod
import org.springframework.web.bind.annotation.RestController

@RestController
@RequestMapping("/api")
class PutApiController {

    @PutMapping("/put-mapping")
    fun putMapping():String{
        return "put-mapping"
    }

    @RequestMapping(method = [RequestMethod.PUT],path=["/request-mapping"])
    fun requestMapping():String{
        return "request-mapping - put method"
    }

    @PutMapping("/put-mapping/object")
    fun putMappingObject(@Valid @RequestBody userRequest: UserRequest,
                               bindingResult: BindingResult ): Any {

        if(bindingResult.hasErrors()){
            val msg = StringBuilder()
            bindingResult.fieldErrors.forEach {
                val field = it.field
                val message = it.defaultMessage
                msg.append(field + " : " + message + "\n")
            }
            return ResponseEntity.badRequest().body(msg.toString())
        }

        // 0. Response
        return UserResponse().apply{
            // 1. result
            this.result = Result().apply{
                this.resultCode = "OK"
                this.resultMessage = "성공"
            }
        }.apply{
            // 2. description
            this.description = "~~~~"
        }.apply{
            // 3. user mutableList
            val userList = mutableListOf<UserRequest>()
            userList.add(userRequest)
            userList.add(UserRequest().apply {
                this.name = "abc"
                this.age = 10
                this.email = "test01@test.com"
                this.address = "중구"
                this.phoneNumber = "010-1111-2222"
            })
            userList.add(UserRequest().apply {
                this.name = "def"
                this.age = 20
                this.email = "test02@test.com"
                this.address = "서초구"
                this.phoneNumber = "010-2222-3333"
            })
            userList.add(UserRequest().apply {
                this.name = "ghi"
                this.age = 30
                this.email = "test03@test.com"
                this.address = "중랑구"
                this.phoneNumber = "010-3333-4444"
            })
            this.userRequests = userList
        }
    }
    /*
    {
        "result" : {
            "result_code" : "OK",
            "result_message" : "성공"
        },
        "description" : "~~~~",
        "user" :[
            {
                "name":"abc",
                "age": 10,
                "email": "test01@test.com",
                "address" : "중구",
                "phoneNumber": "010-1111-2222"
            },
            {
                "name":"def",
                "age" : 20,
                "email" : "test02@test.com",
                "address" : "서초구",
                "phoneNumber" : "010-2222-3333"
            },
            {1
                "name":"ghi",
                "age" : 30,
                "email" : "test03@test.com",
                "phoneNumber" : "010-3333-4444"
            },
        ]
    }
     */
}
