package com.damnjan.incode.config;

import lombok.extern.slf4j.Slf4j;
import org.testcontainers.containers.PostgreSQLContainer;

@Slf4j
public final class PostgresContainer {

  private static final String DOCKER_IMAGE_NAME = "postgres:16";
  private static PostgreSQLContainer<?> POSTGRE_SQL_CONTAINER;

  private PostgresContainer() {

  }

  public static synchronized PostgreSQLContainer<?> getPostgresContainer() {
    if (POSTGRE_SQL_CONTAINER == null) {
      startContainer();
    }

    return POSTGRE_SQL_CONTAINER;
  }

  private static void startContainer() {
    log.info("Starting PostgreSQL container");

    POSTGRE_SQL_CONTAINER = new PostgreSQLContainer<>(DOCKER_IMAGE_NAME)
        .withDatabaseName("testdb")
        .withUsername("test")
        .withPassword("test")
        .withReuse(true);

    POSTGRE_SQL_CONTAINER.start();

    log.info("PostgreSQL container started");
  }
}
