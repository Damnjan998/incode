package com.damnjan.incode.service;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.doThrow;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

import com.damnjan.incode.entity.VerificationEntity;
import com.damnjan.incode.exception.VerificationApiException;
import com.damnjan.incode.mapper.CompanyMapper;
import com.damnjan.incode.model.response.CompanyResultDto;
import com.damnjan.incode.model.response.FreeCompanyResponseDto;
import com.damnjan.incode.model.response.PremiumCompanyResponseDto;
import com.damnjan.incode.model.response.VerificationResponse;
import com.damnjan.incode.repository.VerificationRepository;
import java.util.List;
import java.util.Optional;
import java.util.UUID;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

@ExtendWith(MockitoExtension.class)
class CompanyVerificationServiceTest {

  @Mock
  private CompanyService companyService;

  @Mock
  private CompanyMapper companyMapper;

  @Mock
  private VerificationRepository verificationRepository;

  @InjectMocks
  private CompanyVerificationService companyVerificationService;

  @Test
  void shouldUseFreeCompaniesWhenAvailable() {

    UUID verificationId = UUID.randomUUID();
    String query = "123";

    FreeCompanyResponseDto freeCompany = new FreeCompanyResponseDto();
    freeCompany.setActive(true);

    CompanyResultDto mapped = new CompanyResultDto();

    when(companyService.searchFreeCompanies(query))
        .thenReturn(List.of(freeCompany));

    when(companyMapper.fromFree(freeCompany))
        .thenReturn(mapped);

    when(companyMapper.toEntity(any(), any()))
        .thenReturn(new VerificationEntity());

    VerificationResponse response =
        companyVerificationService.verify(verificationId, query);

    assertNotNull(response);
    assertEquals(verificationId, response.getVerificationId());

    verify(verificationRepository).save(any());
  }

  @Test
  void shouldFallbackToPremiumWhenFreeEmpty() {

    UUID verificationId = UUID.randomUUID();
    String query = "123";

    PremiumCompanyResponseDto premium = new PremiumCompanyResponseDto();
    premium.setActive(true);

    CompanyResultDto mapped = new CompanyResultDto();

    when(companyService.searchFreeCompanies(query))
        .thenReturn(List.of());

    when(companyService.searchPremiumCompanies(query))
        .thenReturn(List.of(premium));

    when(companyMapper.fromPremium(premium))
        .thenReturn(mapped);

    when(companyMapper.toEntity(any(), any()))
        .thenReturn(new VerificationEntity());

    VerificationResponse response =
        companyVerificationService.verify(verificationId, query);

    assertNotNull(response);
    verify(verificationRepository).save(any());
  }

  @Test
  void shouldFallbackToPremiumWhenFreeThrowsException() {

    UUID verificationId = UUID.randomUUID();
    String query = "123";

    PremiumCompanyResponseDto premium = new PremiumCompanyResponseDto();
    premium.setActive(true);

    CompanyResultDto mapped = new CompanyResultDto();

    doThrow(VerificationApiException.class).when(companyService).searchFreeCompanies(query);

    when(companyService.searchPremiumCompanies(query))
        .thenReturn(List.of(premium));

    when(companyMapper.fromPremium(premium))
        .thenReturn(mapped);

    when(companyMapper.toEntity(any(), any()))
        .thenReturn(new VerificationEntity());

    VerificationResponse response =
        companyVerificationService.verify(verificationId, query);

    assertNotNull(response);
  }

  @Test
  void shouldReturnNoActiveCompaniesMessage() {

    UUID verificationId = UUID.randomUUID();
    String query = "123";

    when(companyService.searchFreeCompanies(query))
        .thenReturn(List.of());

    when(companyService.searchPremiumCompanies(query))
        .thenReturn(List.of());

    when(companyMapper.toEntity(any(), any()))
        .thenReturn(new VerificationEntity());

    VerificationResponse response =
        companyVerificationService.verify(verificationId, query);

    assertNotNull(response);
    assertEquals("No active companies found", response.getResult().getMessage());
  }

  @Test
  void shouldRetrieveVerification() {

    UUID verificationId = UUID.randomUUID();

    VerificationResponse stored = VerificationResponse.builder()
        .verificationId(verificationId)
        .build();

    VerificationEntity entity = new VerificationEntity();
    entity.setResult(stored);

    when(verificationRepository.findByVerificationId(verificationId))
        .thenReturn(Optional.of(entity));

    VerificationResponse result =
        companyVerificationService.retrieveCompanyVerification(verificationId);

    assertEquals(verificationId, result.getVerificationId());
  }

  @Test
  void shouldThrowWhenVerificationNotFound() {

    UUID verificationId = UUID.randomUUID();

    when(verificationRepository.findByVerificationId(verificationId))
        .thenReturn(Optional.empty());

    assertThrows(
        VerificationApiException.class,
        () -> companyVerificationService.retrieveCompanyVerification(verificationId)
    );
  }
}