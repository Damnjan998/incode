package com.damnjan.incode.entity;

import com.damnjan.incode.model.VerificationSource;
import com.damnjan.incode.model.response.VerificationResponse;
import io.hypersistence.utils.hibernate.type.json.JsonBinaryType;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import java.util.UUID;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.hibernate.annotations.JdbcTypeCode;
import org.hibernate.annotations.Type;
import org.hibernate.type.SqlTypes;

@Entity
@Table(name = "verifications")
@Data
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class VerificationEntity {

  @Id
  @GeneratedValue(strategy = GenerationType.IDENTITY)
  private Long id;

  @Column(name = "verification_id", nullable = false, unique = true)
  private UUID verificationId;

  @Column(name = "query_text", nullable = false)
  private String queryText;

  @Type(JsonBinaryType.class)
  @JdbcTypeCode(SqlTypes.JSON)
  @Column(name = "result", columnDefinition = "jsonb", nullable = false)
  private VerificationResponse result;

  @Enumerated(EnumType.STRING)
  @Column(name = "source", nullable = false)
  private VerificationSource source;
}
