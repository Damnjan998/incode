package com.damnjan.incode.controller;


import static org.mockito.Mockito.when;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

import com.damnjan.incode.exception.VerificationApiExceptionSupplier;
import com.damnjan.incode.model.response.FreeCompanyResponseDto;
import com.damnjan.incode.model.response.PremiumCompanyResponseDto;
import com.damnjan.incode.service.CompanyService;
import java.util.List;
import org.junit.jupiter.api.Test;
import org.mockito.Mockito;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.WebMvcTest;
import org.springframework.boot.test.mock.mockito.MockBean;
import org.springframework.test.web.servlet.MockMvc;

@WebMvcTest(value = CompanyController.class)
class CompanyControllerTest {

  @Autowired
  private MockMvc mockMvc;

  @MockBean
  private CompanyService companyService;

  @Test
  void shouldReturnFreeCompanies200() throws Exception {
    FreeCompanyResponseDto dto = new FreeCompanyResponseDto();
    dto.setCin("12345");
    dto.setActive(true);

    when(companyService.searchFreeCompanies("123")).thenReturn(List.of(dto));

    mockMvc.perform(get("/api/v1/companies/free-third-party")
            .param("query", "123"))
        .andExpect(status().isOk())
        .andExpect(jsonPath("$[0].cin").value("12345"));
  }

  @Test
  void shouldReturnFreeCompanies400WhenQueryBlank() throws Exception {
    mockMvc.perform(get("/api/v1/companies/free-third-party")
            .param("query", ""))
        .andExpect(status().isBadRequest());
  }

  @Test
  void shouldReturnFreeCompanies500WhenUnexpectedError() throws Exception {
    when(companyService.searchFreeCompanies("123"))
        .thenThrow(new RuntimeException());

    mockMvc.perform(get("/api/v1/companies/free-third-party")
            .param("query", "123"))
        .andExpect(status().isInternalServerError());
  }

  @Test
  void shouldReturnFreeCompanies503WhenServiceUnavailable() throws Exception {
    Mockito.doThrow(VerificationApiExceptionSupplier.serviceUnavailable())
        .when(companyService).searchFreeCompanies("123");

    mockMvc.perform(get("/api/v1/companies/free-third-party")
            .param("query", "123"))
        .andExpect(status().isServiceUnavailable());
  }

  @Test
  void shouldReturnPremiumCompanies200() throws Exception {
    PremiumCompanyResponseDto dto = new PremiumCompanyResponseDto();
    dto.setCompanyIdentificationNumber("456");
    dto.setActive(true);

    when(companyService.searchPremiumCompanies("456")).thenReturn(List.of(dto));

    mockMvc.perform(get("/api/v1/companies/premium-third-party")
            .param("query", "456"))
        .andExpect(status().isOk())
        .andExpect(jsonPath("$[0].companyIdentificationNumber").value("456"));
  }

  @Test
  void shouldReturnPremiumCompanies400WhenQueryBlank() throws Exception {
    mockMvc.perform(get("/api/v1/companies/premium-third-party")
            .param("query", ""))
        .andExpect(status().isBadRequest());
  }

  @Test
  void shouldReturnPremiumCompanies500WhenUnexpectedError() throws Exception {
    when(companyService.searchPremiumCompanies("456"))
        .thenThrow(new RuntimeException());

    mockMvc.perform(get("/api/v1/companies/premium-third-party")
            .param("query", "456"))
        .andExpect(status().isInternalServerError());
  }

  @Test
  void shouldReturnPremiumCompanies503WhenServiceUnavailable() throws Exception {
    Mockito.doThrow(VerificationApiExceptionSupplier.serviceUnavailable())
        .when(companyService).searchPremiumCompanies("456");

    mockMvc.perform(get("/api/v1/companies/premium-third-party")
            .param("query", "456"))
        .andExpect(status().isServiceUnavailable());
  }
}