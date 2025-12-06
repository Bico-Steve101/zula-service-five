-- Migration timestamp: 2025.12.06.04.38.18
-- Naming convention: Vyyyy.MM.dd.HH.mm.ss__meaningful_name.sql (example: V2025.12.06.04.38.18__initial_migration.sql)
CREATE SCHEMA IF NOT EXISTS service_five;

CREATE TABLE IF NOT EXISTS service_five.service-five_template_entity (
    id BIGSERIAL PRIMARY KEY,
    sample_field VARCHAR(255) NOT NULL,
    example_value VARCHAR(255),
    status VARCHAR(50) DEFAULT 'ACTIVE',
    created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    updated_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP
);

CREATE INDEX IF NOT EXISTS idx_service-five_status ON service_five.service-five_template_entity(status);
CREATE INDEX IF NOT EXISTS idx_service-five_created_at ON service_five.service-five_template_entity(created_at);
