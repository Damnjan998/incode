package com.damnjan.incode.controller;

import com.damnjan.incode.model.response.FreeCompanyResponseDto;
import com.damnjan.incode.model.response.PremiumCompanyResponseDto;
import com.damnjan.incode.service.CompanyService;
import jakarta.validation.constraints.NotBlank;
import java.util.List;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/v1/companies")
@RequiredArgsConstructor
@Validated
public class CompanyController {

  private final CompanyService companyService;

  @GetMapping("/free-third-party")
  public ResponseEntity<List<FreeCompanyResponseDto>> searchFreeCompanies(
      @RequestParam(name = "query") @NotBlank String query) {
    return ResponseEntity.ok(companyService.searchFreeCompanies(query));
  }

  @GetMapping("/premium-third-party")
  public ResponseEntity<List<PremiumCompanyResponseDto>> searchPremiumCompanies(
      @RequestParam(name = "query") @NotBlank String query) {
    return ResponseEntity.ok(companyService.searchPremiumCompanies(query));
  }
}
