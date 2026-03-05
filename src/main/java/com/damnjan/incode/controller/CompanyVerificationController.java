package com.damnjan.incode.controller;

import com.damnjan.incode.model.response.VerificationResponse;
import com.damnjan.incode.service.CompanyVerificationService;
import jakarta.validation.constraints.NotBlank;
import java.util.UUID;
import lombok.RequiredArgsConstructor;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/v1/verifications")
@RequiredArgsConstructor
@Validated
public class CompanyVerificationController {

  private final CompanyVerificationService companyVerificationService;

  @GetMapping("/company-verifications")
  public VerificationResponse verifyCompany(
      @RequestParam(name = "verificationId") UUID verificationId,
      @RequestParam(name = "query") @NotBlank String query) {

    return companyVerificationService.verify(verificationId, query);
  }

  @GetMapping("/verification/{verificationId}")
  public VerificationResponse retrieveCompanyVerification(
      @PathVariable(name = "verificationId") UUID verificationId) {
    return companyVerificationService.retrieveCompanyVerification(verificationId);
  }
}
