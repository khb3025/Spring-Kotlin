package com.example.mvc.model.http

import com.example.mvc.annotation.StringFormatDateTime
import jakarta.validation.constraints.AssertTrue
import jakarta.validation.constraints.Email
import jakarta.validation.constraints.NotBlank
import jakarta.validation.constraints.NotEmpty
import jakarta.validation.constraints.Pattern
import jakarta.validation.constraints.PositiveOrZero
import jakarta.validation.constraints.Size
import org.springframework.format.annotation.DateTimeFormat
import java.time.LocalDateTime
import java.time.format.DateTimeFormatter

// @JsonNaming(PropertyNamingStrategies.SnakeCaseStrategy::class)
data class UserRequest (
    @field:NotEmpty
    @field:Size(min = 2, max = 5, message = "name은 2자 이상 5자 이하여야 합니다.")
    var name: String? = null,
    @field:PositiveOrZero
    var age: Int? = null,
    @field:Email
    var email: String? = null,
    @field:NotBlank
    var address: String? = null,
    @field:Pattern(regexp = "^\\d{2,3}-\\d{3,4}-\\d{4}$")
    var phoneNumber: String? = null,
    @field:StringFormatDateTime(pattern = "yyyy-MM-dd HH:mm:ss")
    var createdAt: String? = null // yyyy-MM-dd HH:mm:ss

    //@field:Pattern(regexp = "^\\d{4}-\\d{2}-\\d{2}T\\d{2}:\\d{2}:\\d{2}$", message="생성일자의 패턴은 yyyy-MM-dd HH:mm:ss 여야 합니다.")
    //var createdAt: LocalDateTime? = null
)
/*
{
    @AssertTrue(message = "생성일자의 패턴은 yyyy-MM-dd HH:mm:ss 여야 합니다.")
    private fun isValidCreateAt(): Boolean {
        return try{
            LocalDateTime.parse(this.createdAt, DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss"))
            true
        }catch(e:Exception){
            false
        }
    }
}
*/