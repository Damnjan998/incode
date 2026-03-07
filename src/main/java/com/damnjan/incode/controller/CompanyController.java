package com.damnjan.incode.controller;

import com.damnjan.incode.model.response.FreeCompanyResponseDto;
import com.damnjan.incode.model.response.PremiumCompanyResponseDto;
import com.damnjan.incode.service.CompanyService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.media.Content;
import io.swagger.v3.oas.annotations.media.Schema;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.constraints.Size;
import java.util.List;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@Tag(name = "Company Controller",
    description = "Endpoints for retrieving free and premium companies from third-party services")
@RestController
@RequestMapping("/api/v1/companies")
@RequiredArgsConstructor
@Validated
public class CompanyController {

  private final CompanyService companyService;

  @Operation(summary = "Search free companies by query string")
  @ApiResponses(value = {
      @ApiResponse(responseCode = "200", description = "Successfully retrieved companies",
          content = @Content(mediaType = "application/json",
              schema = @Schema(implementation = FreeCompanyResponseDto.class))),
      @ApiResponse(responseCode = "400", description = "Query parameter is invalid",
          content = @Content),
      @ApiResponse(responseCode = "503", description = "Third-party service unavailable",
          content = @Content)
  })
  @GetMapping("/free-third-party")
  public ResponseEntity<List<FreeCompanyResponseDto>> searchFreeCompanies(
      @Parameter(description = "Query string to search for companies", required = true)
      @RequestParam(name = "query")
      @Size(min = 2, max = 100, message = "Query must be between {min} and {max} characters") String query) {
    return ResponseEntity.ok(companyService.searchFreeCompanies(query));
  }

  @Operation(summary = "Search premium companies by query string")
  @ApiResponses(value = {
      @ApiResponse(responseCode = "200", description = "Successfully retrieved companies",
          content = @Content(mediaType = "application/json",
              schema = @Schema(implementation = PremiumCompanyResponseDto.class))),
      @ApiResponse(responseCode = "400", description = "Query parameter is invalid",
          content = @Content),
      @ApiResponse(responseCode = "503", description = "Third-party service unavailable",
          content = @Content)
  })
  @GetMapping("/premium-third-party")
  public ResponseEntity<List<PremiumCompanyResponseDto>> searchPremiumCompanies(
      @Parameter(description = "Query string to search for companies", required = true)
      @RequestParam(name = "query")
      @Size(min = 2, max = 100, message = "Query must be between {min} and {max} characters") String query) {
    return ResponseEntity.ok(companyService.searchPremiumCompanies(query));
  }
}
