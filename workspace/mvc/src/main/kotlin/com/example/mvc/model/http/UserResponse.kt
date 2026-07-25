package com.example.mvc.model.http

import com.fasterxml.jackson.annotation.JsonProperty
import tools.jackson.databind.PropertyNamingStrategies
import tools.jackson.databind.annotation.JsonNaming

data class UserResponse (
    var result: Result? = null,
    var description: String? = null,
    @JsonProperty(value = "user")
    var userRequests: MutableList<UserRequest> ?= null
)

@JsonNaming(PropertyNamingStrategies.SnakeCaseStrategy::class)
data class Result(
    var resultCode: String? = null,
    var resultMessage: String? = null,
)

