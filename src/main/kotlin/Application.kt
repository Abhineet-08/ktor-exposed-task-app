package com.example


import com.example.model.PostgresTaskRepository
import io.ktor.server.application.*
import org.jetbrains.exposed.sql.Database

fun main(args: Array<String>) {
    io.ktor.server.netty.EngineMain.main(args)
}

fun Application.module() {
    val repository = PostgresTaskRepository()

    configureSerialization(repository)
    configureDatabases()
    configureRouting()
}

fun Application.configureDatabases() {
    Database.Companion.connect(
        "jdbc:postgresql://localhost:5432/ktor_tutorial_db",
        user = "ktor_user",
        password = "Kumar@1234"
    )
}