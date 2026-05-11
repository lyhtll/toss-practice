package com.example.toss_practice.api.exception

import com.example.toss_practice.domain.exception.AppException
import com.example.toss_practice.domain.exception.ErrorCode
import com.example.toss_practice.common.logging.logger
import org.springframework.http.ResponseEntity
import org.springframework.web.bind.MethodArgumentNotValidException
import org.springframework.web.bind.annotation.ExceptionHandler
import org.springframework.web.bind.annotation.RestControllerAdvice
import org.springframework.web.servlet.resource.NoResourceFoundException

@RestControllerAdvice
class GlobalExceptionHandler {

    private val log by logger()

    @ExceptionHandler(AppException::class)
    fun handleAppException(e: AppException): ResponseEntity<ErrorResponse> =
        errorResponse(e.errorCode)

    @ExceptionHandler(MethodArgumentNotValidException::class)
    fun handleValidationException(e: MethodArgumentNotValidException): ResponseEntity<ErrorResponse> {
        val errors = e.bindingResult.fieldErrors.map {
            FieldError(field = it.field, message = it.defaultMessage ?: "Invalid value")
        }
        return ResponseEntity.badRequest().body(
            ErrorResponse(
                code = ErrorCode.VALIDATION_ERROR.name,
                message = ErrorCode.VALIDATION_ERROR.message,
                errors = errors,
            )
        )
    }

    @ExceptionHandler(NoResourceFoundException::class)
    fun handleNoResourceFound(e: NoResourceFoundException): ResponseEntity<Void> =
        ResponseEntity.notFound().build()

    @ExceptionHandler(Exception::class)
    fun handleException(e: Exception): ResponseEntity<ErrorResponse> {
        log.error("Unexpected error", e)
        return errorResponse(ErrorCode.INTERNAL_ERROR)
    }

    private fun errorResponse(errorCode: ErrorCode): ResponseEntity<ErrorResponse> =
        ResponseEntity
            .status(errorCode.status)
            .body(
                ErrorResponse(
                    code = errorCode.name,
                    message = errorCode.message,
                )
            )
}