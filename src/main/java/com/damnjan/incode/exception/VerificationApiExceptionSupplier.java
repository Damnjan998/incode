package com.damnjan.incode.exception;

import java.util.UUID;
import lombok.experimental.UtilityClass;
import org.springframework.http.HttpStatus;

@UtilityClass
public class VerificationApiExceptionSupplier {

  public static VerificationApiException serviceUnavailable() {
    VerificationExceptionType exceptionType = VerificationExceptionType.SERVICE_UNAVAILABLE;
    HttpStatus httpStatus = HttpStatus.SERVICE_UNAVAILABLE;
    String message = "Service is currently unavailable.";
    return new VerificationApiException(message, exceptionType, httpStatus);
  }

  public static VerificationApiException unableToReadFile(String jsonFile) {
    VerificationExceptionType exceptionType = VerificationExceptionType.INTERNAL_SERVER_ERROR;
    HttpStatus httpStatus = HttpStatus.INTERNAL_SERVER_ERROR;
    String message = "Unable to read file: " + jsonFile;
    return new VerificationApiException(message, exceptionType, httpStatus);
  }

  public static VerificationApiException verificationNotFound(UUID uuid) {
    VerificationExceptionType exceptionType = VerificationExceptionType.NOT_FOUND;
    HttpStatus httpStatus = HttpStatus.NOT_FOUND;
    String message = "Verification not found for given uuid: " + uuid;
    return new VerificationApiException(message, exceptionType, httpStatus);
  }
}
