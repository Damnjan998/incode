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
public class PremiumCompanyResponseDto {

  private String companyIdentificationNumber;
  private String companyName;
  private String registrationDate;

  @JsonProperty("fullAddress")
  private String companyFullAddress;

  @JsonProperty("isActive")
  private boolean isActive;
}
