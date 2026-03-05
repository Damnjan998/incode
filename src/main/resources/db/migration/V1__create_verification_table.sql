CREATE TABLE verifications (
                               id BIGSERIAL PRIMARY KEY,
                               verification_id UUID NOT NULL UNIQUE,
                               query_text TEXT NOT NULL,
                               timestamp TIMESTAMP NOT NULL DEFAULT now(),
                               result JSONB NOT NULL,
                               source VARCHAR(20) NOT NULL
);