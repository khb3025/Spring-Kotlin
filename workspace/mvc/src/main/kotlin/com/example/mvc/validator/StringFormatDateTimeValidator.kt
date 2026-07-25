package com.example.mvc.validator

import com.example.mvc.annotation.StringFormatDateTime
import jakarta.validation.ConstraintValidator
import jakarta.validation.ConstraintValidatorContext
import java.time.LocalDateTime
import java.time.format.DateTimeFormatter


class StringFormatDateTimeValidator : ConstraintValidator<StringFormatDateTime, String> {

    private var pattern: String? = null

    override fun initialize(constraintAnnotation: StringFormatDateTime) {
        pattern = constraintAnnotation.pattern
    }
    override fun isValid(
        value: String?,
        context: ConstraintValidatorContext?
    ): Boolean {
        return try{
            LocalDateTime.parse(value, DateTimeFormatter.ofPattern(this.pattern))
            true
        }catch (e: Exception){
            false
        }
    }


}
