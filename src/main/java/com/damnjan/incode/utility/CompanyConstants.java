package com.damnjan.incode.utility;

import lombok.experimental.UtilityClass;

@UtilityClass
public class CompanyConstants {

  public static final double FREE_COMPANY_ERROR_PROBABILITY = 0.4;
  public static final String FREE_SERVICE_COMPANIES_JSON = "data/free_service_companies-1.json";

  public static final double PREMIUM_COMPANY_ERROR_PROBABILITY = 0.1;
  public static final String PREMIUM_SERVICE_COMPANIES_JSON = "data/premium_service_companies-1.json";

  public static final String NO_ACTIVE_COMPANIES_FOUND_MESSAGE = "No active companies found";
}
