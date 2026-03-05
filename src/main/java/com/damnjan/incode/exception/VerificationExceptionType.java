package com.damnjan.incode.exception;

import lombok.Getter;

@Getter
public enum VerificationExceptionType {

  SERVICE_UNAVAILABLE("Service unavailable", VerificationExceptionSeverityType.ERROR),
  INTERNAL_SERVER_ERROR("Internal Server Error", VerificationExceptionSeverityType.ERROR),
  BAD_REQUEST("Bad request", VerificationExceptionSeverityType.ERROR),
  ALREADY_EXISTS("Already exists", VerificationExceptionSeverityType.ERROR),
  NOT_FOUND("Verification not found", VerificationExceptionSeverityType.ERROR);

  private final String message;
  private final VerificationExceptionSeverityType severity;

  VerificationExceptionType(String message, VerificationExceptionSeverityType severity) {
    this.message = message;
    this.severity = severity;
  }

}
