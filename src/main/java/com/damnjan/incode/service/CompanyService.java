package com.damnjan.incode.service;

import static com.damnjan.incode.utility.CompanyConstants.FREE_COMPANY_ERROR_PROBABILITY;
import static com.damnjan.incode.utility.CompanyConstants.FREE_SERVICE_COMPANIES_JSON;
import static com.damnjan.incode.utility.CompanyConstants.PREMIUM_COMPANY_ERROR_PROBABILITY;
import static com.damnjan.incode.utility.CompanyConstants.PREMIUM_SERVICE_COMPANIES_JSON;

import com.damnjan.incode.exception.VerificationApiExceptionSupplier;
import com.damnjan.incode.model.response.FreeCompanyResponseDto;
import com.damnjan.incode.model.response.PremiumCompanyResponseDto;
import com.fasterxml.jackson.core.type.TypeReference;
import com.fasterxml.jackson.databind.ObjectMapper;
import java.io.IOException;
import java.io.InputStream;
import java.util.List;
import lombok.RequiredArgsConstructor;
import org.springframework.core.io.ClassPathResource;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class CompanyService {

  private final ObjectMapper objectMapper;
  private final RandomProvider randomProvider;

  public List<FreeCompanyResponseDto> searchFreeCompanies(String query) {
    String normalizedQuery = query.trim().toLowerCase();
    return searchCompanies(
        FREE_COMPANY_ERROR_PROBABILITY,
        FREE_SERVICE_COMPANIES_JSON,
        new TypeReference<>() {
        },
        c -> c.getCin() != null && c.getCin().toLowerCase().contains(normalizedQuery)
    );
  }

  public List<PremiumCompanyResponseDto> searchPremiumCompanies(String query) {
    String normalizedQuery = query.trim().toLowerCase();

    return searchCompanies(
        PREMIUM_COMPANY_ERROR_PROBABILITY,
        PREMIUM_SERVICE_COMPANIES_JSON,
        new TypeReference<>() {
        },
        c -> c.getCompanyIdentificationNumber() != null &&
            c.getCompanyIdentificationNumber().toLowerCase().contains(normalizedQuery)
    );
  }

  protected <T> List<T> searchCompanies(
      double errorProbability,
      String filePath,
      TypeReference<List<T>> typeReference,
      java.util.function.Predicate<T> filterPredicate
  ) {
    simulateServiceUnavailable(errorProbability);

    List<T> companies = readFromFile(filePath, typeReference);

    return companies.stream()
        .filter(filterPredicate)
        .toList();
  }

  protected void simulateServiceUnavailable(double probability) {
    if (randomProvider.nextDouble() < probability) {
      throw VerificationApiExceptionSupplier.serviceUnavailable();
    }
  }

  private <T> List<T> readFromFile(String classpathFile, TypeReference<List<T>> typeReference) {
    try (InputStream is = new ClassPathResource(classpathFile).getInputStream()) {
      return objectMapper.readValue(is, typeReference);
    } catch (IOException e) {
      throw VerificationApiExceptionSupplier.unableToReadFile(classpathFile);
    }
  }
}