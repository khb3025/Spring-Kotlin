package com.example.todo.database

import com.example.todo.model.http.TodoDto
import java.time.LocalDateTime
import java.time.format.DateTimeFormatter

data class Todo (
    var index: Int ?= null,
    var title: String ?= null,
    var description: String ?= null,
    var schedule : LocalDateTime ?= null,
    var createAt : LocalDateTime?= null,
    var updateAt : LocalDateTime?= null
)

fun Todo.convertTodo(todoDto : TodoDto) : Todo {
    return Todo().apply {
        index = todoDto.index
        title = todoDto.title
        description = todoDto.description
        schedule = LocalDateTime.parse(todoDto.schedule, DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss"))
        createAt = todoDto.createAt
        updateAt = todoDto.updateAt
    }
}

fun TodoDto.convertTodoDto(todo: Todo?) : TodoDto {
    return TodoDto().apply {
        this.index = todo?.index
        this.title = todo?.title
        this.description = todo?.description
        this.schedule = todo?.schedule?.format(DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss"))
        this.createAt = todo?.createAt
        this.updateAt = todo?.updateAt
    }
}