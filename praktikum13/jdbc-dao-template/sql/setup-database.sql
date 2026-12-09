-- Jalankan sebagai root sekali saja:
-- mysql -u root -p < sql/setup-database.sql

CREATE DATABASE IF NOT EXISTS testdb
	CHARACTER SET utf8mb4
	COLLATE utf8mb4_unicode_ci;

CREATE USER IF NOT EXISTS 'pbo'@'localhost' IDENTIFIED BY 'pbo13';
ALTER USER 'pbo'@'localhost' IDENTIFIED BY 'pbo13';

GRANT ALL PRIVILEGES ON testdb.* TO 'pbo'@'localhost';
FLUSH PRIVILEGES;
