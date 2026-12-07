package com.electromove.charging.platform.u202114790.charging.interfaces.rest.controllers;

import com.electromove.charging.platform.u202114790.charging.application.exceptions.ChargingStationNotFoundException;
import com.electromove.charging.platform.u202114790.charging.domain.model.exceptions.ChargingStationUnavailableException;
import com.electromove.charging.platform.u202114790.charging.domain.model.exceptions.EnergyUnitMismatchException;
import com.electromove.charging.platform.u202114790.charging.domain.model.exceptions.InsufficientEnergyException;
import com.electromove.charging.platform.u202114790.charging.interfaces.rest.resources.ApiErrorResource;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.validation.ConstraintViolationException;
import org.springframework.context.MessageSource;
import org.springframework.dao.OptimisticLockingFailureException;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.http.converter.HttpMessageNotReadableException;
import org.springframework.validation.FieldError;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;
import org.springframework.web.method.annotation.MethodArgumentTypeMismatchException;

import java.time.DateTimeException;
import java.time.Instant;
import java.util.Locale;

/**
 * Translates domain, validation, and concurrency failures into localized HTTP responses.
 *
 * @author RSSint
 */
@RestControllerAdvice
public class GlobalExceptionHandler {
    private final MessageSource messageSource;

    public GlobalExceptionHandler(MessageSource messageSource) {
        this.messageSource = messageSource;
    }

    @ExceptionHandler(ChargingStationNotFoundException.class)
    public ResponseEntity<ApiErrorResource> handleNotFound(ChargingStationNotFoundException exception,
                                                            HttpServletRequest request, Locale locale) {
        return response(HttpStatus.NOT_FOUND, "error.station.not-found", exception.getMessage(), request, locale);
    }

    @ExceptionHandler({ChargingStationUnavailableException.class, OptimisticLockingFailureException.class})
    public ResponseEntity<ApiErrorResource> handleConflict(Exception exception,
                                                            HttpServletRequest request, Locale locale) {
        return response(HttpStatus.CONFLICT, "error.station.conflict", null, request, locale);
    }

    @ExceptionHandler({EnergyUnitMismatchException.class, InsufficientEnergyException.class})
    public ResponseEntity<ApiErrorResource> handleUnprocessable(Exception exception,
                                                                HttpServletRequest request, Locale locale) {
        String key = exception instanceof EnergyUnitMismatchException
                ? "error.energy.unit-mismatch"
                : "error.energy.insufficient";
        return response(HttpStatus.UNPROCESSABLE_ENTITY, key, null, request, locale);
    }

    @ExceptionHandler(MethodArgumentNotValidException.class)
    public ResponseEntity<ApiErrorResource> handleInvalidBody(MethodArgumentNotValidException exception,
                                                               HttpServletRequest request, Locale locale) {
        FieldError fieldError = exception.getBindingResult().getFieldErrors().stream().findFirst().orElse(null);
        String message = fieldError == null
                ? localized("error.request.invalid", locale)
                : messageSource.getMessage(fieldError, locale);
        return response(HttpStatus.BAD_REQUEST, "error.request.invalid", message, request, locale);
    }

    @ExceptionHandler({ConstraintViolationException.class, MethodArgumentTypeMismatchException.class,
            HttpMessageNotReadableException.class, DateTimeException.class, IllegalArgumentException.class})
    public ResponseEntity<ApiErrorResource> handleBadRequest(Exception exception,
                                                              HttpServletRequest request, Locale locale) {
        return response(HttpStatus.BAD_REQUEST, "error.request.invalid", null, request, locale);
    }

    private ResponseEntity<ApiErrorResource> response(HttpStatus status, String key, String message,
                                                       HttpServletRequest request, Locale locale) {
        String detail = message == null ? localized(key, locale) : message;
        ApiErrorResource body = new ApiErrorResource(Instant.now(), status.value(), status.getReasonPhrase(),
                detail, request.getRequestURI());
        return ResponseEntity.status(status).body(body);
    }

    private String localized(String key, Locale locale) {
        return messageSource.getMessage(key, null, key, locale);
    }
}
