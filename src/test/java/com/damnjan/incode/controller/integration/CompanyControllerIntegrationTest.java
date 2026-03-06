package com.damnjan.incode.controller.integration;

import static org.assertj.core.api.AssertionsForInterfaceTypes.assertThat;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

import com.damnjan.incode.config.BaseIntegrationTest;
import com.damnjan.incode.model.response.FreeCompanyResponseDto;
import com.damnjan.incode.model.response.PremiumCompanyResponseDto;
import com.damnjan.incode.service.CompanyService;
import com.fasterxml.jackson.core.type.TypeReference;
import com.fasterxml.jackson.databind.ObjectMapper;
import java.util.List;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;

public class CompanyControllerIntegrationTest extends BaseIntegrationTest {

  @Autowired
  private MockMvc mockMvc;

  @Autowired
  private ObjectMapper objectMapper;

  @Autowired
  private CompanyService companyService;

  @Test
  void shouldReturnFreeCompanies200() throws Exception {
    var mvcResult = mockMvc.perform(get("/api/v1/companies/free-third-party")
            .param("query", "123")
            .accept(MediaType.APPLICATION_JSON))
        .andExpect(status().isOk())
        .andReturn();

    String json = mvcResult.getResponse().getContentAsString();
    List<FreeCompanyResponseDto> companies = objectMapper.readValue(json, new TypeReference<>() {
    });
    assertThat(companies).allMatch(c -> c.getCin().contains("123"));
  }

  @Test
  void shouldReturnPremiumCompanies200() throws Exception {
    var mvcResult = mockMvc.perform(get("/api/v1/companies/premium-third-party")
            .param("query", "456")
            .accept(MediaType.APPLICATION_JSON))
        .andExpect(status().isOk())
        .andReturn();

    String json = mvcResult.getResponse().getContentAsString();
    List<PremiumCompanyResponseDto> companies = objectMapper.readValue(json, new TypeReference<>() {
    });
    assertThat(companies).allMatch(c -> c.getCompanyIdentificationNumber().contains("456"));
  }

  @Test
  void shouldReturn400WhenQueryBlank() throws Exception {
    mockMvc.perform(get("/api/v1/companies/free-third-party")
            .param("query", "")
            .accept(MediaType.APPLICATION_JSON))
        .andExpect(status().isBadRequest());

    mockMvc.perform(get("/api/v1/companies/premium-third-party")
            .param("query", "")
            .accept(MediaType.APPLICATION_JSON))
        .andExpect(status().isBadRequest());
  }
}
