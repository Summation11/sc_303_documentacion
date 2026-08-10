
-- QuickDelivery - esquema de base de datos corregido
-- Compatible con las clases Java actuales del proyecto.


DROP DATABASE IF EXISTS quickdelivery_db;
CREATE DATABASE quickdelivery_db
    CHARACTER SET utf8mb4
    COLLATE utf8mb4_unicode_ci;

USE quickdelivery_db;


-- roles
CREATE TABLE roles (
    id_rol      INT AUTO_INCREMENT PRIMARY KEY,
    nombre_rol  VARCHAR(30) NOT NULL UNIQUE
) ENGINE = InnoDB;


-- usuarios
CREATE TABLE usuarios (
    id_usuario      INT AUTO_INCREMENT PRIMARY KEY,
    nombre_usuario  VARCHAR(50) NOT NULL UNIQUE,
    contrasena_hash VARCHAR(255) NOT NULL,
    nombre_completo VARCHAR(100) NOT NULL,
    id_rol          INT NOT NULL,
    activo          TINYINT(1) NOT NULL DEFAULT 1,
    fecha_creacion  DATETIME NOT NULL DEFAULT CURRENT_TIMESTAMP,
    CONSTRAINT fk_usuarios_rol
        FOREIGN KEY (id_rol) REFERENCES roles(id_rol)
        ON UPDATE CASCADE ON DELETE RESTRICT
) ENGINE = InnoDB;

-- conductores

CREATE TABLE conductores (
    id_conductor    INT AUTO_INCREMENT PRIMARY KEY,
    id_usuario      INT NOT NULL UNIQUE,
    numero_licencia VARCHAR(30) NOT NULL UNIQUE,
    telefono        VARCHAR(20),
    CONSTRAINT fk_conductores_usuario
        FOREIGN KEY (id_usuario) REFERENCES usuarios(id_usuario)
        ON UPDATE CASCADE ON DELETE CASCADE
) ENGINE = InnoDB;

-- tipos vehiculo

CREATE TABLE tipos_vehiculo (
    id_tipo_vehiculo INT AUTO_INCREMENT PRIMARY KEY,
    nombre_tipo      VARCHAR(30) NOT NULL UNIQUE,
    descripcion      VARCHAR(150)
) ENGINE = InnoDB;

--  vehiculos

CREATE TABLE vehiculos (
    id_vehiculo      INT AUTO_INCREMENT PRIMARY KEY,
    placa            VARCHAR(15) NOT NULL UNIQUE,
    capacidad_carga  DOUBLE NOT NULL,
    id_tipo_vehiculo INT NOT NULL,
    id_conductor     INT NULL,
    estado           VARCHAR(20) NOT NULL DEFAULT 'DISPONIBLE',
    numero_ejes      INT NULL,
    cilindrada       INT NULL,
    CONSTRAINT fk_vehiculos_tipo
        FOREIGN KEY (id_tipo_vehiculo) REFERENCES tipos_vehiculo(id_tipo_vehiculo)
        ON UPDATE CASCADE ON DELETE RESTRICT,
    CONSTRAINT fk_vehiculos_conductor
        FOREIGN KEY (id_conductor) REFERENCES conductores(id_conductor)
        ON UPDATE CASCADE ON DELETE SET NULL
) ENGINE = InnoDB;


-- estados paquete 

CREATE TABLE estados_paquete (
    id_estado     INT AUTO_INCREMENT PRIMARY KEY,
    nombre_estado VARCHAR(20) NOT NULL UNIQUE
) ENGINE = InnoDB;


--  paquetes

CREATE TABLE paquetes (
    id_paquete          INT PRIMARY KEY,
    descripcion         VARCHAR(150) NOT NULL,
    peso                DOUBLE NOT NULL,
    direccion_origen    VARCHAR(150) NOT NULL,
    direccion_destino   VARCHAR(150) NOT NULL,
    nombre_destinatario VARCHAR(100) NOT NULL,
    id_estado           INT NOT NULL,
    placa_vehiculo      VARCHAR(15) NULL,
    fecha_registro      DATETIME NOT NULL DEFAULT CURRENT_TIMESTAMP,
    CONSTRAINT fk_paquetes_estado
        FOREIGN KEY (id_estado) REFERENCES estados_paquete(id_estado)
        ON UPDATE CASCADE ON DELETE RESTRICT,
    CONSTRAINT fk_paquetes_vehiculo
        FOREIGN KEY (placa_vehiculo) REFERENCES vehiculos(placa)
        ON UPDATE CASCADE ON DELETE SET NULL
) ENGINE = InnoDB;


--  asignaciones paquetes 

CREATE TABLE asignaciones_paquetes (
    id_asignacion   INT AUTO_INCREMENT PRIMARY KEY,
    id_paquete      INT NOT NULL,
    id_vehiculo     INT NOT NULL,
    fecha_asignacion DATETIME NOT NULL DEFAULT CURRENT_TIMESTAMP,
    fecha_entrega    DATETIME NULL,
    CONSTRAINT fk_asignaciones_paquete
        FOREIGN KEY (id_paquete) REFERENCES paquetes(id_paquete)
        ON UPDATE CASCADE ON DELETE CASCADE,
    CONSTRAINT fk_asignaciones_vehiculo
        FOREIGN KEY (id_vehiculo) REFERENCES vehiculos(id_vehiculo)
        ON UPDATE CASCADE ON DELETE CASCADE
) ENGINE = InnoDB;


-- ubicaciones vehiculos

CREATE TABLE ubicaciones_vehiculos (
    id_ubicacion INT AUTO_INCREMENT PRIMARY KEY,
    id_vehiculo  INT NOT NULL,
    latitud      DOUBLE NOT NULL,
    longitud     DOUBLE NOT NULL,
    fecha_hora   DATETIME NOT NULL DEFAULT CURRENT_TIMESTAMP,
    CONSTRAINT fk_ubicaciones_vehiculo
        FOREIGN KEY (id_vehiculo) REFERENCES vehiculos(id_vehiculo)
        ON UPDATE CASCADE ON DELETE CASCADE
) ENGINE = InnoDB;


--  incidencias

CREATE TABLE incidencias (
    id_incidencia INT AUTO_INCREMENT PRIMARY KEY,
    id_paquete    INT NULL,
    id_vehiculo   INT NULL,
    descripcion   VARCHAR(255) NOT NULL,
    gravedad      VARCHAR(20) NOT NULL DEFAULT 'BAJA',
    fecha_hora    DATETIME NOT NULL DEFAULT CURRENT_TIMESTAMP,
    CONSTRAINT fk_incidencias_paquete
        FOREIGN KEY (id_paquete) REFERENCES paquetes(id_paquete)
        ON UPDATE CASCADE ON DELETE SET NULL,
    CONSTRAINT fk_incidencias_vehiculo
        FOREIGN KEY (id_vehiculo) REFERENCES vehiculos(id_vehiculo)
        ON UPDATE CASCADE ON DELETE SET NULL
) ENGINE = InnoDB;


-- logs sistema

CREATE TABLE logs_sistema (
    id_log     INT AUTO_INCREMENT PRIMARY KEY,
    fecha_hora DATETIME NOT NULL DEFAULT CURRENT_TIMESTAMP,
    nivel      VARCHAR(10) NOT NULL DEFAULT 'INFO',
    origen     VARCHAR(80) NOT NULL,
    mensaje    VARCHAR(255) NOT NULL
) ENGINE = InnoDB;


-- DATOS DE PRUEBA


INSERT INTO roles (nombre_rol) VALUES
    ('ADMINISTRADOR'),
    ('DESPACHADOR'),
    ('CONDUCTOR');

INSERT INTO usuarios (nombre_usuario, contrasena_hash, nombre_completo, id_rol) VALUES
    ('admin',    SHA2('admin123', 256),    'Ana Rodríguez',   1),
    ('despacho1',SHA2('despacho123', 256), 'Bryan Solano',    2),
    ('conductor1',SHA2('conductor123', 256),'Carlos Jiménez', 3),
    ('conductor2',SHA2('conductor123', 256),'Diana Vargas',   3);

INSERT INTO conductores (id_usuario, numero_licencia, telefono) VALUES
    (3, 'B1-234567', '8888-1111'),
    (4, 'B1-987654', '8888-2222');

INSERT INTO tipos_vehiculo (nombre_tipo, descripcion) VALUES
    ('MOTO',   'Vehículo de dos ruedas para paquetes livianos'),
    ('CAMION', 'Vehículo de carga para paquetes pesados');

-- Los estados se relacionan con Java mediante nombre_estado.
-- No se debe utilizar ordinal(), porque Java empieza en 0 y SQL empieza en 1.
INSERT INTO estados_paquete (nombre_estado) VALUES
    ('PENDIENTE'),
    ('EN_TRANSITO'),
    ('ENTREGADO'),
    ('CANCELADO');

INSERT INTO vehiculos (placa, capacidad_carga, id_tipo_vehiculo, id_conductor, estado, numero_ejes, cilindrada) VALUES
    ('MOTO-001',   25.0,    1, 1,    'DISPONIBLE', NULL, 250),
    ('CAMION-001', 10000.0, 2, 2,    'DISPONIBLE', 2,    NULL),
    ('MOTO-002',   30.0,    1, NULL, 'DISPONIBLE', NULL, 300);

INSERT INTO paquetes (id_paquete, descripcion, peso, direccion_origen, direccion_destino, nombre_destinatario, id_estado, placa_vehiculo) VALUES
    (1, 'Laptop Dell 15"',        2.5,  'San José Centro',   'Cartago Centro',    'María Fernández', 1, NULL),
    (2, 'Caja de repuestos',      12.0, 'Heredia Centro',    'Alajuela Centro',   'José Castro',     2, 'CAMION-001'),
    (3, 'Documentos legales',     0.5,  'San Pedro',         'Escazú',            'Laura Méndez',    3, 'MOTO-001');

INSERT INTO asignaciones_paquetes (id_paquete, id_vehiculo, fecha_asignacion, fecha_entrega) VALUES
    (2, 2, NOW(), NULL),
    (3, 1, NOW(), NOW());

INSERT INTO ubicaciones_vehiculos (id_vehiculo, latitud, longitud) VALUES
    (1, 9.9281, -84.0907),
    (2, 9.9346, -84.0805),
    (3, 9.9200, -84.0800);

INSERT INTO incidencias (id_paquete, id_vehiculo, descripcion, gravedad) VALUES
    (2, 2, 'Retraso por tráfico en ruta a Alajuela', 'BAJA');

INSERT INTO logs_sistema (nivel, origen, mensaje) VALUES
    ('INFO', 'ServidorQuickDelivery', 'Servidor iniciado correctamente'),
    ('INFO', 'PaqueteDAO', 'Carga inicial de datos de prueba completada');
-- Usuario utilizado por la aplicación Java

CREATE USER IF NOT EXISTS 'quickdelivery_app'@'localhost'
IDENTIFIED BY 'QuickDelivery2026';

ALTER USER 'quickdelivery_app'@'localhost'
IDENTIFIED BY 'QuickDelivery2026';

GRANT SELECT, INSERT, UPDATE, DELETE
ON quickdelivery_db.*
TO 'quickdelivery_app'@'localhost';

FLUSH PRIVILEGES;
