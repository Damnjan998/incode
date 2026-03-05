package com.damnjan.incode.model.response;

import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class FreeCompanyResponseDto {

  private String cin;
  private String name;

  @JsonProperty("registration_date")
  private String registrationDate;

  private String address;

  @JsonProperty("is_active")
  private boolean isActive;
}
