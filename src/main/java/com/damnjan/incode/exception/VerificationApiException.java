package com.damnjan.incode.exception;

import lombok.EqualsAndHashCode;
import lombok.Value;
import org.springframework.http.HttpStatus;

@Value
@EqualsAndHashCode(callSuper = true)
public class VerificationApiException extends RuntimeException {

  public VerificationExceptionType type;
  public HttpStatus httpStatus;
  public VerificationExceptionSeverityType severity;

  public VerificationApiException(String message, VerificationExceptionType type, HttpStatus status) {
    super(message);
    this.type = type;
    this.httpStatus = status;
    this.severity = type.getSeverity();
  }
}
