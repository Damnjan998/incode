package com.damnjan.incode.mapper;

import com.damnjan.incode.entity.VerificationEntity;
import com.damnjan.incode.model.VerificationSource;
import com.damnjan.incode.model.response.CompanyResultDto;
import com.damnjan.incode.model.response.FreeCompanyResponseDto;
import com.damnjan.incode.model.response.PremiumCompanyResponseDto;
import com.damnjan.incode.model.response.VerificationResponse;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

@Mapper(componentModel = "spring")
public interface CompanyMapper {

  CompanyResultDto fromFree(FreeCompanyResponseDto dto);

  @Mapping(source = "companyIdentificationNumber", target = "cin")
  @Mapping(source = "companyName", target = "name")
  @Mapping(source = "companyFullAddress", target = "address")
  CompanyResultDto fromPremium(PremiumCompanyResponseDto dto);

  @Mapping(target = "id", ignore = true)
  @Mapping(target = "verificationId", source = "response.verificationId")
  @Mapping(target = "queryText", source = "response.query")
  @Mapping(target = "result", source = "response")
  VerificationEntity toEntity(VerificationResponse response, VerificationSource source);
}
