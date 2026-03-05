package com.mybackend

import io.ktor.http.*
import io.ktor.server.application.*
import io.ktor.server.request.*
import io.ktor.server.response.*
import io.ktor.server.routing.*

fun Application.configureRouting() {

    val notes = mutableListOf<Note>()
    var idCounter = 1

    routing {

        get("/") {
            call.respond(ApiResponse("Server running"))
        }

        get("/notes") {
            call.respond(notes)
        }

        post("/notes") {

            val request = call.receive<Note>()

            val newNote = Note(
                id = idCounter++,
                title = request.title,
                description = request.description
            )

            notes.add(newNote)

            call.respond(HttpStatusCode.Created, newNote)
        }

        put("/notes/{id}") {

            val id = call.parameters["id"]?.toIntOrNull()
                ?: return@put call.respond(
                    HttpStatusCode.BadRequest,
                    ApiResponse("Invalid id")
                )

            val request = call.receive<Note>()
            val note = notes.find { it.id == id }

            if (note == null) {
                call.respond(HttpStatusCode.NotFound, ApiResponse("Note not found"))
                return@put
            }

            note.title = request.title
            note.description = request.description

            call.respond(HttpStatusCode.OK, note)
        }

        delete("/notes/{id}") {

            val id = call.parameters["id"]?.toIntOrNull()
                ?: return@delete call.respond(
                    HttpStatusCode.BadRequest,
                    ApiResponse("Invalid id")
                )

            val removed = notes.removeIf { it.id == id }

            if (removed) {
                call.respond(ApiResponse("Note deleted"))
            } else {
                call.respond(HttpStatusCode.NotFound, ApiResponse("Note not found"))
            }
        }
    }
}