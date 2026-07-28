package com.example.todo.model.http

import tools.jackson.databind.EnumNamingStrategies
import tools.jackson.databind.PropertyNamingStrategies
import tools.jackson.databind.annotation.JsonNaming
import java.time.LocalDateTime
@JsonNaming(PropertyNamingStrategies.SnakeCaseStrategy::class)
data class ErrorResponse (

    var resultCode: String?=null,
    var httpStatus: Int?=null,
    var httpMethod: String?=null,
    var message: String?=null,
    var path: String?=null,
    var timestamp: LocalDateTime?=null,
    var errors: MutableList<Error>?=null
)

data class Error(
    var field: String?=null,
    var message: String?=null,
    var value: String?=null
)