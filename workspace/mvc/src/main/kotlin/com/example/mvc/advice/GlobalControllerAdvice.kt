package com.example.mvc.advice

import com.example.mvc.controller.put.PutApiController
import com.example.mvc.exception.ExceptionApiController
import org.springframework.http.HttpStatus
import org.springframework.http.ResponseEntity
import org.springframework.web.bind.annotation.ExceptionHandler
import org.springframework.web.bind.annotation.RestControllerAdvice

// @RestControllerAdvice(basePackageClasses = [PutApiController::class])
 @RestControllerAdvice
class GlobalControllerAdvice {
    @ExceptionHandler(value = [RuntimeException::class])
    fun handleException(e: RuntimeException): String {
        return "Server Error"
    }
    @ExceptionHandler(value = [IndexOutOfBoundsException::class])
    fun indexOutOfBoundsException(e: IndexOutOfBoundsException): ResponseEntity<String>{
        return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body("Index Error")
    }
}