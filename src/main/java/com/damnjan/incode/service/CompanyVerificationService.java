package com.damnjan.incode.service;

import static com.damnjan.incode.utility.CompanyConstants.NO_ACTIVE_COMPANIES_FOUND_MESSAGE;

import com.damnjan.incode.entity.VerificationEntity;
import com.damnjan.incode.exception.VerificationApiException;
import com.damnjan.incode.exception.VerificationApiExceptionSupplier;
import com.damnjan.incode.mapper.CompanyMapper;
import com.damnjan.incode.model.VerificationSource;
import com.damnjan.incode.model.response.CompanyResultDto;
import com.damnjan.incode.model.response.FreeCompanyResponseDto;
import com.damnjan.incode.model.response.PremiumCompanyResponseDto;
import com.damnjan.incode.model.response.VerificationResponse;
import com.damnjan.incode.model.response.VerificationResultDto;
import com.damnjan.incode.repository.VerificationRepository;
import java.util.List;
import java.util.UUID;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@RequiredArgsConstructor
@Slf4j
public class CompanyVerificationService {

  private final CompanyService companyService;
  private final CompanyMapper companyMapper;
  private final VerificationRepository verificationRepository;

  @Transactional(readOnly = true)
  public VerificationResponse retrieveCompanyVerification(UUID verificationId) {
    VerificationEntity verificationEntity = verificationRepository.findByVerificationId(
            verificationId)
        .orElseThrow(() -> VerificationApiExceptionSupplier.verificationNotFound(verificationId));

    return verificationEntity.getResult();
  }

  public VerificationResponse verify(UUID verificationId, String query) {
    List<CompanyResultDto> companyResultDtoList;
    VerificationSource sourceUsed;

    try {
      List<FreeCompanyResponseDto> freeCompanies = companyService.searchFreeCompanies(query);
      if (freeCompanies.isEmpty()) {
        companyResultDtoList = getFromPremium(query);
        sourceUsed = VerificationSource.PREMIUM;
      } else {
        companyResultDtoList = freeCompanies.stream().filter(FreeCompanyResponseDto::isActive).map(
            companyMapper::fromFree).toList();
        sourceUsed = VerificationSource.FREE;
      }
    } catch (VerificationApiException exception) {
      companyResultDtoList = getFromPremium(query);
      sourceUsed = VerificationSource.PREMIUM;
    }

    VerificationResultDto resultDto;
    List<CompanyResultDto> otherResults;

    if (companyResultDtoList.isEmpty()) {
      resultDto = new VerificationResultDto(null, NO_ACTIVE_COMPANIES_FOUND_MESSAGE);
      otherResults = null;
    } else {
      CompanyResultDto first = companyResultDtoList.getFirst();
      resultDto = new VerificationResultDto(first, null);
      otherResults = companyResultDtoList.size() > 1
          ? companyResultDtoList.subList(1, companyResultDtoList.size())
          : null;
    }

    VerificationResponse verificationResponse = VerificationResponse.builder()
        .verificationId(verificationId)
        .query(query)
        .result(resultDto)
        .otherResults(otherResults)
        .build();

    saveVerification(verificationResponse, sourceUsed);

    return verificationResponse;
  }

  private List<CompanyResultDto> getFromPremium(String query) {
    try {
      return companyService.searchPremiumCompanies(query).stream()
          .filter(PremiumCompanyResponseDto::isActive)
          .map(companyMapper::fromPremium)
          .toList();
    } catch (VerificationApiException exception) {
      return List.of();
    }
  }

  private void saveVerification(VerificationResponse verificationResponse,
      VerificationSource source) {
    VerificationEntity verificationEntity = companyMapper.toEntity(verificationResponse, source);
    verificationRepository.save(verificationEntity);
  }
}
