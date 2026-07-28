package com.example.todo.model.http

import io.swagger.v3.oas.annotations.media.Schema
import jakarta.validation.constraints.AssertTrue
import jakarta.validation.constraints.NotBlank
import java.time.LocalDateTime
import java.time.format.DateTimeFormatter

data class TodoDto (
    @field:Schema( name = "일정명",
                    example = "1",
                    required = false )
    var index: Int ?= null,

    @field:NotBlank
    var title: String ?= null,


    @field:Schema( description = "일정 설명",
                    example = "13시 스타벅스",
                    required = false )
    var description: String ?= null,
    @field:NotBlank
    // yyyy-MM-dd HH:mm:ss

    @field:Schema(
        name = "시간",
        example = "2022-01-01 12:00:00",
        required = true
    )
    @field:NotBlank
    var schedule : String ?= null,

    @field:Schema(
        name = "생성일자",
        required = false
    )
    var createAt : LocalDateTime?= null,
    @field:Schema(
        name = "수정일자",
        required = false
    )
    var updateAt : LocalDateTime?= null
){
    @AssertTrue(message = "yyyy-MM-dd HH:mm:ss 포맷이 맞지 않습니다.")
    fun validSchedule():Boolean{
        return try{
            var i = 20
            var l = 20L
            l = i as Long

            LocalDateTime.parse(schedule, DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss"))
            true
        }catch (e:Exception){
            false
        }
    }
}