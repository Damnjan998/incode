package com.damnjan.incode.exception;

import com.damnjan.incode.model.response.VerificationApiExceptionDto;
import com.damnjan.incode.utility.TimeStampFormatterUtils;
import jakarta.validation.ConstraintViolation;
import jakarta.validation.ConstraintViolationException;
import java.util.Objects;
import org.springframework.dao.DataIntegrityViolationException;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.MissingServletRequestParameterException;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.method.annotation.MethodArgumentTypeMismatchException;

@ControllerAdvice
public class VerificationGlobalExceptionHandler {

  @ExceptionHandler(VerificationApiException.class)
  public ResponseEntity<VerificationApiExceptionDto> handleApiException(
      VerificationApiException exception) {
    VerificationApiExceptionDto verificationApiExceptionDto = VerificationApiExceptionDto.of(
        exception);
    return ResponseEntity.status(exception.getHttpStatus()).body(verificationApiExceptionDto);
  }

  @ExceptionHandler(MethodArgumentTypeMismatchException.class)
  public ResponseEntity<VerificationApiExceptionDto> handleTypeMismatch(
      MethodArgumentTypeMismatchException ex) {
    VerificationApiExceptionDto dto = VerificationApiExceptionDto.builder()
        .type(VerificationExceptionType.BAD_REQUEST.name())
        .message("Invalid parameter: " + ex.getName() +
            ". Expected type: " + Objects.requireNonNull(ex.getRequiredType()).getSimpleName())
        .timestamp(TimeStampFormatterUtils.getFormattedTimestamp())
        .severity(VerificationExceptionSeverityType.ERROR.name())
        .build();
    return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(dto);
  }

  @ExceptionHandler(MissingServletRequestParameterException.class)
  public ResponseEntity<VerificationApiExceptionDto> handleMissingParam(
      MissingServletRequestParameterException ex) {
    VerificationApiExceptionDto dto = VerificationApiExceptionDto.builder()
        .type(VerificationExceptionType.BAD_REQUEST.name())
        .message("Missing required parameter: " + ex.getParameterName())
        .timestamp(TimeStampFormatterUtils.getFormattedTimestamp())
        .severity(VerificationExceptionSeverityType.ERROR.name())
        .build();
    return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(dto);
  }

  @ExceptionHandler(ConstraintViolationException.class)
  public ResponseEntity<VerificationApiExceptionDto> handleConstraintViolation(
      ConstraintViolationException ex) {
    String message = ex.getConstraintViolations()
        .stream()
        .map(ConstraintViolation::getMessage)
        .findFirst()
        .orElse("Validation error");

    VerificationApiExceptionDto dto = VerificationApiExceptionDto.builder()
        .type(VerificationExceptionType.BAD_REQUEST.name())
        .message(message)
        .timestamp(TimeStampFormatterUtils.getFormattedTimestamp())
        .severity(VerificationExceptionSeverityType.ERROR.name())
        .build();

    return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(dto);
  }

  @ExceptionHandler(DataIntegrityViolationException.class)
  public ResponseEntity<VerificationApiExceptionDto> handleDataIntegrityViolation(DataIntegrityViolationException ex) {
    String message = "Duplicate verificationId: the same ID already exists";

    VerificationApiExceptionDto dto = VerificationApiExceptionDto.builder()
        .type(VerificationExceptionType.ALREADY_EXISTS.name())
        .message(message)
        .timestamp(TimeStampFormatterUtils.getFormattedTimestamp())
        .severity(VerificationExceptionSeverityType.ERROR.name())
        .build();

    return ResponseEntity.status(HttpStatus.CONFLICT).body(dto);
  }

  @ExceptionHandler(Exception.class)
  @ResponseStatus(HttpStatus.INTERNAL_SERVER_ERROR)
  public ResponseEntity<VerificationApiExceptionDto> handleUnexpectedError() {
    VerificationApiExceptionDto dto = VerificationApiExceptionDto.builder()
        .type(VerificationExceptionType.INTERNAL_SERVER_ERROR.name())
        .message("Something went wrong")
        .timestamp(TimeStampFormatterUtils.getFormattedTimestamp())
        .severity(VerificationExceptionSeverityType.ERROR.name())
        .build();
    return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(dto);
  }
}
