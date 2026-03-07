package com.damnjan.incode.controller;

import com.damnjan.incode.model.response.VerificationResponse;
import com.damnjan.incode.service.CompanyVerificationService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.media.Content;
import io.swagger.v3.oas.annotations.media.Schema;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.constraints.Size;
import java.util.UUID;
import lombok.RequiredArgsConstructor;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@Tag(name = "Company Verification Controller",
    description = "Endpoints for verifying companies and retrieving verification results")
@RestController
@RequestMapping("/api/v1/verifications")
@RequiredArgsConstructor
@Validated
public class CompanyVerificationController {

  private final CompanyVerificationService companyVerificationService;

  @Operation(summary = "Verify a company with a given query and verification ID")
  @ApiResponses(value = {
      @ApiResponse(responseCode = "200", description = "Company verified successfully",
          content = @Content(mediaType = "application/json",
              schema = @Schema(implementation = VerificationResponse.class))),
      @ApiResponse(responseCode = "400", description = "Invalid request parameters",
          content = @Content)
  })
  @GetMapping("/company-verifications")
  public VerificationResponse verifyCompany(
      @Parameter(description = "Verification UUID", required = true)
      @RequestParam(name = "verificationId") UUID verificationId,
      @Parameter(description = "Query string to verify company", required = true)
      @RequestParam(name = "query")
      @Size(min = 2, max = 100, message = "Query must be between {min} and {max} characters") String query) {

    return companyVerificationService.verify(verificationId, query);
  }

  @Operation(summary = "Retrieve company verification by verification ID")
  @ApiResponses(value = {
      @ApiResponse(responseCode = "200", description = "Verification retrieved successfully",
          content = @Content(mediaType = "application/json",
              schema = @Schema(implementation = VerificationResponse.class))),
      @ApiResponse(responseCode = "404", description = "Verification ID not found",
          content = @Content)
  })
  @GetMapping("/verification/{verificationId}")
  public VerificationResponse retrieveCompanyVerification(
      @Parameter(description = "Verification UUID", required = true)
      @PathVariable(name = "verificationId") UUID verificationId) {
    return companyVerificationService.retrieveCompanyVerification(verificationId);
  }
}
