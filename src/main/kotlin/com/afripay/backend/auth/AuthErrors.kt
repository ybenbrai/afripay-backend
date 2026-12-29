package com.afripay.backend.auth

import org.springframework.http.HttpStatus
import org.springframework.http.ResponseEntity
import org.springframework.web.bind.annotation.ExceptionHandler
import org.springframework.web.bind.annotation.RestControllerAdvice

/** A wrong password or an already used phone number is not a server error. */
@RestControllerAdvice
class AuthErrors {
    @ExceptionHandler(IllegalArgumentException::class)
    fun handle(error: IllegalArgumentException): ResponseEntity<Map<String, String>> {
        val status = if (error.message == "Invalid credentials") HttpStatus.UNAUTHORIZED else HttpStatus.BAD_REQUEST
        return ResponseEntity.status(status).body(mapOf("message" to (error.message ?: "Invalid request")))
    }
}
