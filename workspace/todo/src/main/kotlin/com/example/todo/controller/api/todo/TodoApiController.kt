package com.example.todo.controller.api.todo

import com.example.todo.model.http.TodoDto
import com.example.todo.service.TodoService
import io.swagger.v3.oas.annotations.Operation
import io.swagger.v3.oas.annotations.responses.ApiResponse
import io.swagger.v3.oas.annotations.tags.Tag
import jakarta.validation.Valid
import org.springframework.http.HttpHeaders
import org.springframework.http.HttpStatus
import org.springframework.http.ResponseEntity
import org.springframework.web.bind.annotation.DeleteMapping
import org.springframework.web.bind.annotation.GetMapping
import org.springframework.web.bind.annotation.PathVariable
import org.springframework.web.bind.annotation.PostMapping
import org.springframework.web.bind.annotation.PutMapping
import org.springframework.web.bind.annotation.RequestBody
import org.springframework.web.bind.annotation.RequestMapping
import org.springframework.web.bind.annotation.RequestParam
import org.springframework.web.bind.annotation.RestController
import org.springframework.web.servlet.function.EntityResponse

@Tag(name = "일정관리")
@RestController
@RequestMapping("/api/todo")
class TodoApiController (
    val todoService : TodoService
){
    // R
    @GetMapping("")
    @Operation(summary = "일정 조회",description = "일정 확인 GET API")
    fun read(@RequestParam index : Int?): ResponseEntity<Any>?{
        return index?.let {
            todoService.read(it)
        }?.let{
            return ResponseEntity.ok(it)
        }?: kotlin.run{
            return ResponseEntity
                .status(HttpStatus.MOVED_PERMANENTLY)
                .header(HttpHeaders.LOCATION, "/api/todo/all").build()
        }
    }
    @GetMapping("/all")
    fun readAll(@RequestParam index : Int?): MutableList<TodoDto>?{
        return todoService.readAll()
    }
    // C
    @PostMapping("")
    fun create(@Valid @RequestBody todoDto : TodoDto): TodoDto?{
        return todoService.create(todoDto)
    }
    // U
    @PutMapping("")
    fun update(@Valid @RequestBody todoDto : TodoDto) : TodoDto?{
        return todoService.create(todoDto)
    }
    // D TODO create = 201 내리도록, 내리도록 변경
    @DeleteMapping("/{index}")
    fun delete(@PathVariable index : Int):ResponseEntity<Any>?{
        if(!todoService.delete(index)){
            return ResponseEntity.status(500).build()
        }
        return ResponseEntity.ok().build()
    }
}