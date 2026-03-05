package com.damnjan.incode.model.response;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class CompanyResultDto {

  private String cin;
  private String name;
  private String registrationDate;
  private String address;
}
