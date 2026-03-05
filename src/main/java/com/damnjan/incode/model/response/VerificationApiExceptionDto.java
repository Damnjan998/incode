package com.damnjan.incode.model.response;

import com.damnjan.incode.exception.VerificationApiException;
import com.damnjan.incode.utility.TimeStampFormatterUtils;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.ToString;
import lombok.Value;

@Value(staticConstructor = "of")
@Builder
@NoArgsConstructor(force = true)
@AllArgsConstructor
@Getter
@ToString
public class VerificationApiExceptionDto {

  String type;
  String message;
  String timestamp;
  String severity;

  public static VerificationApiExceptionDto of(VerificationApiException e) {

    return VerificationApiExceptionDto.builder()
        .type(e.getType().name())
        .message(e.getMessage())
        .timestamp(TimeStampFormatterUtils.getFormattedTimestamp())
        .severity(e.getType().getSeverity().name())
        .build();
  }

}
