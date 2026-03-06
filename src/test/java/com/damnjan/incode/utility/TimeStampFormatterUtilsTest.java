package com.damnjan.incode.utility;

import static org.junit.jupiter.api.Assertions.assertDoesNotThrow;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertNotNull;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import org.junit.jupiter.api.Test;

class TimeStampFormatterUtilsTest {

  @Test
  void shouldReturnFormattedTimestamp() {
    String timestamp = TimeStampFormatterUtils.getFormattedTimestamp();

    assertNotNull(timestamp);
    assertFalse(timestamp.isBlank());

    DateTimeFormatter formatter = DateTimeFormatter.ofPattern("dd-MM-yyyy HH:mm:ss");

    assertDoesNotThrow(() -> LocalDateTime.parse(timestamp, formatter));
  }
}