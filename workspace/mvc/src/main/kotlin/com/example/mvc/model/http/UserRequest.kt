package com.example.mvc.model.http

import com.fasterxml.jackson.annotation.JsonProperty
import tools.jackson.databind.PropertyNamingStrategies
import tools.jackson.databind.annotation.JsonNaming

// @JsonNaming(PropertyNamingStrategies.SnakeCaseStrategy::class)
data class UserRequest (
    var name: String? = null,
    var age: Int? = null,
    var address: String? = null,
    var email: String? = null,
    var phoneNumber: String? = null
)