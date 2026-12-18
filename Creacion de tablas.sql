CREATE DATABASE MotorSur
	CHARACTER SET UTF8MB4;
USE MotorSur;

CREATE TABLE tipo_vehiculo(
tipo VARCHAR(12) NOT NULL,
PRIMARY KEY (tipo)
) ENGINE = INNODB;

INSERT IGNORE INTO tipo_vehiculo(tipo)
VALUES ('Auto'),('Camion'),('Motocicleta');

CREATE TABLE propietario(
id INT NOT NULL AUTO_INCREMENT,
rut VARCHAR(10) NOT NULL UNIQUE,
nombre VARCHAR(40) NOT NULL,
telefono VARCHAR(9) NOT NULL,
PRIMARY KEY (id)
) ENGINE = INNODB;

CREATE TABLE vehiculo(
id INT NOT NULL AUTO_INCREMENT,
tipo VARCHAR(12)NOT NULL,
propietario_id INT NOT NULL,
patente VARCHAR(6) NOT NULL UNIQUE,
marca VARCHAR(30) NOT NULL,
modelo VARCHAR(45) NOT NULL,
anio_de_fabricacion INT(4) NOT NULL,
kilometraje INT NOT NULL,

cantidad_de_puertas INT,
combustible VARCHAR(9),

capacidad_de_carga DECIMAL(4,2),
cantidad_de_ejes NUMERIC(1),

cilindrada INT,
tipo_de_uso VARCHAR(12),

estado VARCHAR(13),
permiso_vigente BOOLEAN DEFAULT FALSE,
PRIMARY KEY (id),
CONSTRAINT fk_vihiculo_tipo_vehiculo FOREIGN KEY (tipo) REFERENCES tipo_vehiculo(tipo),
CONSTRAINT fk_vehiculo_propietario FOREIGN KEY (propietario_id) REFERENCES propietario(id)
) ENGINE = InnoDB;