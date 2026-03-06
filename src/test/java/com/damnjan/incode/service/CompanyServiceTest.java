package com.damnjan.incode.service;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.when;

import com.damnjan.incode.exception.VerificationApiException;
import com.damnjan.incode.model.response.FreeCompanyResponseDto;
import com.damnjan.incode.model.response.PremiumCompanyResponseDto;
import com.fasterxml.jackson.core.type.TypeReference;
import com.fasterxml.jackson.databind.ObjectMapper;
import java.io.InputStream;
import java.util.List;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.http.HttpStatus;

@ExtendWith(MockitoExtension.class)
class CompanyServiceTest {

  @Mock
  private ObjectMapper objectMapper;

  @Mock
  private RandomProvider randomProvider;

  @InjectMocks
  private CompanyService companyService;

  @Test
  void shouldReturnFilteredFreeCompanies() throws Exception {

    FreeCompanyResponseDto company1 = new FreeCompanyResponseDto();
    company1.setCin("12345");

    FreeCompanyResponseDto company2 = new FreeCompanyResponseDto();
    company2.setCin("99999");

    List<FreeCompanyResponseDto> companies = List.of(company1, company2);

    when(randomProvider.nextDouble()).thenReturn(0.9);

    when(objectMapper.readValue(any(InputStream.class), any(TypeReference.class)))
        .thenReturn(companies);

    List<FreeCompanyResponseDto> result =
        companyService.searchFreeCompanies("123");

    assertEquals(1, result.size());
    assertEquals("12345", result.getFirst().getCin());
  }

  @Test
  void shouldReturnFilteredPremiumCompanies() throws Exception {

    PremiumCompanyResponseDto company1 = new PremiumCompanyResponseDto();
    company1.setCompanyIdentificationNumber("12345");

    PremiumCompanyResponseDto company2 = new PremiumCompanyResponseDto();
    company2.setCompanyIdentificationNumber("99999");

    List<PremiumCompanyResponseDto> companies = List.of(company1, company2);

    when(randomProvider.nextDouble()).thenReturn(0.9);

    when(objectMapper.readValue(any(InputStream.class), any(TypeReference.class)))
        .thenReturn(companies);

    List<PremiumCompanyResponseDto> result =
        companyService.searchPremiumCompanies("123");

    assertEquals(1, result.size());
    assertEquals("12345", result.getFirst().getCompanyIdentificationNumber());
  }

  @Test
  void shouldThrowExceptionWhenServiceUnavailable() {

    when(randomProvider.nextDouble()).thenReturn(0.0);

    VerificationApiException exception = assertThrows(VerificationApiException.class,
        () -> companyService.searchFreeCompanies("query"));
    assertEquals(HttpStatus.SERVICE_UNAVAILABLE, exception.getHttpStatus());
  }
}