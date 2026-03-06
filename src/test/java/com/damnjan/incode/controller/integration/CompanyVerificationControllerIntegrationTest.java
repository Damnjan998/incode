package com.damnjan.incode.controller.integration;

import static org.mockito.Mockito.when;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

import com.damnjan.incode.config.BaseIntegrationTest;
import com.damnjan.incode.exception.VerificationApiExceptionSupplier;
import com.damnjan.incode.model.response.VerificationResponse;
import com.damnjan.incode.service.CompanyVerificationService;
import com.fasterxml.jackson.databind.ObjectMapper;
import java.util.UUID;
import org.assertj.core.api.Assertions;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.mock.mockito.MockBean;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;

public class CompanyVerificationControllerIntegrationTest extends BaseIntegrationTest {

  @Autowired
  private MockMvc mockMvc;

  @Autowired
  private ObjectMapper objectMapper;

  @MockBean
  private CompanyVerificationService companyVerificationService;

  private UUID validVerificationId;
  private String query;

  @BeforeEach
  void setup() {
    validVerificationId = UUID.randomUUID();
    query = "TestQuery";
  }

  @Test
  void shouldReturn200WhenVerifyCompany() throws Exception {
    VerificationResponse response = VerificationResponse.builder()
        .verificationId(validVerificationId)
        .query(query)
        .build();

    when(companyVerificationService.verify(validVerificationId, query))
        .thenReturn(response);

    var mvcResult = mockMvc.perform(get("/api/v1/verifications/company-verifications")
            .param("verificationId", validVerificationId.toString())
            .param("query", query)
            .accept(MediaType.APPLICATION_JSON))
        .andExpect(status().isOk())
        .andReturn();

    String json = mvcResult.getResponse().getContentAsString();
    VerificationResponse returned = objectMapper.readValue(json, VerificationResponse.class);
    Assertions.assertThat(returned.getVerificationId()).isEqualTo(validVerificationId);
    Assertions.assertThat(returned.getQuery()).isEqualTo(query);
  }

  @Test
  void shouldReturn400WhenQueryBlank() throws Exception {
    mockMvc.perform(get("/api/v1/verifications/company-verifications")
            .param("verificationId", validVerificationId.toString())
            .param("query", "")
            .accept(MediaType.APPLICATION_JSON))
        .andExpect(status().isBadRequest());
  }

  @Test
  void shouldReturn400WhenVerificationIdInvalid() throws Exception {
    mockMvc.perform(get("/api/v1/verifications/company-verifications")
            .param("verificationId", "not-a-uuid")
            .param("query", query)
            .accept(MediaType.APPLICATION_JSON))
        .andExpect(status().isBadRequest());
  }

  @Test
  void shouldReturn200WhenRetrieveCompanyVerification() throws Exception {
    VerificationResponse response = VerificationResponse.builder()
        .verificationId(validVerificationId)
        .query(query)
        .build();

    when(companyVerificationService.retrieveCompanyVerification(validVerificationId))
        .thenReturn(response);

    var mvcResult = mockMvc.perform(get("/api/v1/verifications/verification/" + validVerificationId)
            .accept(MediaType.APPLICATION_JSON))
        .andExpect(status().isOk())
        .andReturn();

    String json = mvcResult.getResponse().getContentAsString();
    VerificationResponse returned = objectMapper.readValue(json, VerificationResponse.class);
    Assertions.assertThat(returned.getVerificationId()).isEqualTo(validVerificationId);
  }

  @Test
  void shouldReturn404WhenVerificationNotFound() throws Exception {
    when(companyVerificationService.retrieveCompanyVerification(validVerificationId))
        .thenThrow(VerificationApiExceptionSupplier.verificationNotFound(UUID.randomUUID()));

    mockMvc.perform(get("/api/v1/verifications/verification/" + validVerificationId)
            .accept(MediaType.APPLICATION_JSON))
        .andExpect(status().isNotFound());
  }
}
