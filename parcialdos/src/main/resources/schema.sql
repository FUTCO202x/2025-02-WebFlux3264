-- Recreate table each startup: drop then create
DROP TABLE IF EXISTS accounts;

CREATE TABLE accounts (
  id BIGINT NOT NULL AUTO_INCREMENT,
  numero_cuenta VARCHAR(50) NOT NULL,
  dueno VARCHAR(150) NOT NULL,
  balance_actual DECIMAL(19,2) NOT NULL DEFAULT 0.00,
  activa BOOLEAN NOT NULL DEFAULT TRUE,
  PRIMARY KEY (id),
  UNIQUE KEY uk_account_number (numero_cuenta)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4;
