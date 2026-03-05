package com.damnjan.incode.utility;

import java.time.Instant;
import java.time.ZoneId;
import java.time.format.DateTimeFormatter;
import lombok.experimental.UtilityClass;

@UtilityClass
public class TimeStampFormatterUtils {

  private static final String DATE_TIME_PATTERN = "dd-MM-yyyy HH:mm:ss";

  public static String getFormattedTimestamp() {
    DateTimeFormatter formatter = DateTimeFormatter.ofPattern(DATE_TIME_PATTERN)
        .withZone(ZoneId.systemDefault());

    return formatter.format(Instant.now());
  }
}
