package com.example.mvc.controller.delete

import jakarta.validation.constraints.Min
import jakarta.validation.constraints.NotNull
import jakarta.validation.constraints.Size
import org.springframework.validation.annotation.Validated
import org.springframework.web.bind.annotation.DeleteMapping
import org.springframework.web.bind.annotation.PathVariable
import org.springframework.web.bind.annotation.RequestMapping
import org.springframework.web.bind.annotation.RequestParam
import org.springframework.web.bind.annotation.RestController

@RestController
@RequestMapping("/api")
@Validated
class DeleteApiController {
    // 1. Request Parameter
    @DeleteMapping("/delete-mapping")
    fun deleteMapping(
        @RequestParam(value = "name") _name:String,
        @RequestParam(value = "age") _age:Int
    ):String{
        println("${_name} , ${_age}")
        return _name + " " + _age
    }

    // 2. path Variable
    @DeleteMapping("/delete-mapping/name/{name}/{age}")
    fun deleteMappingPath(@PathVariable(value = "name") _name:String,
                                @PathVariable(name = "age") _age:Int):String{
        println(_name)
        println(_age)
        return _name + " " + _age
    }

    // 3. Validation Parameter
    @DeleteMapping("/delete-mapping/validation")
    fun deleteValidationMapping(
        @NotNull(message = "age 값이 누락되었습니다.")
        @Min(20, message = "age는 20보다 커야 합니다.")
        @RequestParam(value = "age")
        _age:Int,
        @RequestParam(value = "name")
        _name:String
    ):String{
        println("${_name} , ${_age}")
        return _name + " " + _age
    }

    // 4. Validation Path Parameter
    // 2. path Variable
    @DeleteMapping("/delete-mapping/path-validation/name/{name}/{age}")
    fun deleteMappingValidationPath(
                        @NotNull(message = "name 값이 누락되었습니다.")
                        @Size(min = 2, max = 5, message = "name은 2자 이상 5자 이하여야 합니다.")
                        @PathVariable(value = "name") _name:String,
                        @NotNull(message = "age 값이 누락되었습니다.")
                        @Min(20, message = "age는 20보다 커야 합니다.")
                        @PathVariable(name = "age") _age:Int):String{
        println(_name)
        println(_age)
        return _name + " " + _age
    }
}