package com.damnjan.incode.controller;

import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.when;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

import com.damnjan.incode.exception.VerificationApiExceptionSupplier;
import com.damnjan.incode.model.response.CompanyResultDto;
import com.damnjan.incode.model.response.VerificationResponse;
import com.damnjan.incode.model.response.VerificationResultDto;
import com.damnjan.incode.service.CompanyVerificationService;
import java.util.List;
import java.util.UUID;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.Mockito;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.WebMvcTest;
import org.springframework.boot.test.mock.mockito.MockBean;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;

@WebMvcTest(value = CompanyVerificationController.class)
class CompanyVerificationControllerTest {

  @Autowired
  private MockMvc mockMvc;

  @MockBean
  private CompanyVerificationService companyVerificationService;

  private UUID verificationId;
  private String query;

  @BeforeEach
  void setup() {
    verificationId = UUID.randomUUID();
    query = "testQuery";
  }

  @Test
  void shouldReturn200ForVerifyCompany() throws Exception {
    CompanyResultDto firstCompany = new CompanyResultDto();
    firstCompany.setName("Test Company");

    VerificationResponse response = VerificationResponse.builder()
        .verificationId(verificationId)
        .query(query)
        .result(new VerificationResultDto(firstCompany, null))
        .otherResults(List.of())
        .build();

    when(companyVerificationService.verify(verificationId, query)).thenReturn(response);

    mockMvc.perform(get("/api/v1/verifications/company-verifications")
            .param("verificationId", verificationId.toString())
            .param("query", query)
            .contentType(MediaType.APPLICATION_JSON))
        .andExpect(status().isOk());
  }

  @Test
  void shouldReturn400ForVerifyCompanyWhenQueryMissing() throws Exception {
    mockMvc.perform(get("/api/v1/verifications/company-verifications")
            .param("verificationId", verificationId.toString())
            .contentType(MediaType.APPLICATION_JSON))
        .andExpect(status().isBadRequest());
  }

  @Test
  void shouldReturn404ForRetrieveCompanyVerification() throws Exception {
    Mockito.doThrow(VerificationApiExceptionSupplier.verificationNotFound(UUID.randomUUID()))
        .when(companyVerificationService).retrieveCompanyVerification(any());

    mockMvc.perform(get("/api/v1/verifications/verification/{verificationId}", verificationId)
            .contentType(MediaType.APPLICATION_JSON))
        .andExpect(status().isNotFound());
  }

  @Test
  void shouldReturn200ForRetrieveCompanyVerification() throws Exception {
    CompanyResultDto firstCompany = new CompanyResultDto();
    firstCompany.setName("Test Company");

    VerificationResponse response = VerificationResponse.builder()
        .verificationId(verificationId)
        .query(query)
        .result(new VerificationResultDto(firstCompany, null))
        .otherResults(List.of())
        .build();

    when(companyVerificationService.retrieveCompanyVerification(verificationId)).thenReturn(
        response);

    mockMvc.perform(get("/api/v1/verifications/verification/{verificationId}", verificationId)
            .contentType(MediaType.APPLICATION_JSON))
        .andExpect(status().isOk());
  }
}