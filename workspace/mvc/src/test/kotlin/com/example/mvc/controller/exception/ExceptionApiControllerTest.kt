package com.example.mvc.controller.exception

import com.example.mvc.model.http.UserRequest
import org.junit.jupiter.api.Test
import org.springframework.beans.factory.annotation.Autowired
import org.springframework.boot.webmvc.test.autoconfigure.AutoConfigureWebMvc
import org.springframework.boot.webmvc.test.autoconfigure.WebMvcTest
import org.springframework.test.web.servlet.MockMvc
import org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*
import org.springframework.test.web.servlet.result.MockMvcResultHandlers.print
import org.springframework.test.web.servlet.result.MockMvcResultMatchers
import org.springframework.test.web.servlet.result.MockMvcResultMatchers.*
import org.springframework.util.LinkedMultiValueMap
import tools.jackson.module.kotlin.jacksonObjectMapper

@WebMvcTest
@AutoConfigureWebMvc
class ExceptionApiControllerTest {
    @Autowired
    lateinit var mockMvc: MockMvc

    @Test
    fun helloTest(){
        mockMvc.perform(
            get("/api/exception/hello")
        ).andExpect(
            status().isOk
            //status().isBadRequest
            // status().`is`(400)
        ).andExpect(
            content().string("hello")
        ).andDo(
            print()
        )
    }

    @Test
    fun queryParamTest(){
        val queryParams = LinkedMultiValueMap<String, String>()
        queryParams.add("name", "khb")
        queryParams.add("age", "20")
        mockMvc.perform(
            get("/api/exception")
                .queryParams(queryParams)
        ).andExpect(
            status().isOk
        ).andExpect(
            content().string("khb 20")
        ).andDo(
            print()
        )
    }

    @Test
    fun getFailQueryParamTest(){
        val queryParams = LinkedMultiValueMap<String, String>()
        queryParams.add("name", "khb")
        queryParams.add("age", "5")
        mockMvc.perform(
            get("/api/exception")
                .queryParams(queryParams)
        ).andExpect(
            status().isBadRequest
        ).andExpect(
            content().contentType("application/json")
        ).andExpect(
            jsonPath("\$.result_code").value("FAIL")
        ).andExpect(
            jsonPath("\$.errors[0].field").value("age")
        ).andExpect(
            jsonPath("\$.errors[0].value").value(5)
        ).andDo(
            print()
        )
    }

    @Test
    fun postTest(){

        val userRequest = UserRequest().apply{
            this.name = "khb"
            this.age = 20
            this.phoneNumber = "010-1111-2222"
            this.address = "seoul"
            this.email = "test01@test.com"
            this.createdAt = "2022-01-01 12:00:00"
        }

        val json = jacksonObjectMapper().writeValueAsString(userRequest)
        println(json)
        mockMvc.perform(

            post("/api/exception")
                .content(json)
                .contentType("application/json")
                .accept("application/json")
        ).andExpect(
            status().isOk
        ).andExpect(
            jsonPath("\$.name").value("khb")
        ).andExpect(
            jsonPath("\$.age").value(20)
        ).andExpect(
                jsonPath("\$.email").value("test01@test.com")
        ).andDo(
            print()
        )
    }
    @Test
    fun postFailTest(){

        val userRequest = UserRequest().apply{
            this.name = "khb"
            this.age = -1
            this.phoneNumber = "010-1111-2222"
            this.address = "seoul"
            this.email = "test01@test.com"
            this.createdAt = "2022-01-01 12:00:00"
        }

        val json = jacksonObjectMapper().writeValueAsString(userRequest)
        println(json)
        mockMvc.perform(
            post("/api/exception")
                .content(json)
                .contentType("application/json")
                .accept("application/json")
        ).andExpect(
            status().isBadRequest
        ).andDo(
            print()
        )
    }
}

