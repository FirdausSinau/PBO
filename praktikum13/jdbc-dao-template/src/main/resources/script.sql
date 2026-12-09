USE testdb;

CREATE TABLE IF NOT EXISTS users (
	id int NOT NULL AUTO_INCREMENT,
	name varchar(100) NOT NULL,
	mobile varchar(20),
	email varchar(100),
	created_date TIMESTAMP NULL DEFAULT CURRENT_TIMESTAMP,
	updated_date TIMESTAMP NULL DEFAULT NULL,
	PRIMARY KEY (id)
);
