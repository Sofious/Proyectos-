
CREATE DATABASE  centro_reciclaje;
USE centro_reciclaje;
CREATE TABLE usuarios (
    id INT AUTO_INCREMENT PRIMARY KEY,
    nombre VARCHAR(100) NOT NULL,
    usuario VARCHAR(50) NOT NULL UNIQUE,
    contrasena VARCHAR(100) NOT NULL,
    rol ENUM('Administrador','Recolector') NOT NULL,
    puntos INT DEFAULT 0
);

CREATE TABLE materiales (
    id INT AUTO_INCREMENT PRIMARY KEY,
    nombre VARCHAR(50) NOT NULL,
    tipo ENUM('Plástico','Vidrio') NOT NULL,
    precio_kg DECIMAL(10,2) NOT NULL
);

CREATE TABLE entregas (
    id INT AUTO_INCREMENT PRIMARY KEY,
    id_recolector INT NOT NULL,
    id_material INT NOT NULL,
    peso_kg DECIMAL(10,2) NOT NULL,
    total DECIMAL(10,2) NOT NULL,
    fecha DATETIME DEFAULT NOW()
);


CREATE TABLE recompensas (
  id INT AUTO_INCREMENT PRIMARY KEY,
  id_usuario INT NOT NULL,
  monto DECIMAL(10,2) NOT NULL,
  descripcion VARCHAR(100) NOT NULL,
  FOREIGN KEY (id_usuario) REFERENCES usuarios(id)
);



INSERT INTO usuarios (nombre, usuario, contrasena, rol, puntos) VALUES
('Admin Principal', 'admin', '1234', 'Administrador', 0),
('Josue Perez', 'josue', '1234', 'Recolector', 10),
('Alejandra Reyes', 'maria', '1234', 'Recolector', 25);

INSERT INTO materiales (nombre, tipo, precio_kg) VALUES
('Botella PET', 'Plástico', 5.50),
('Envase de Vidrio', 'Vidrio', 3.25);

INSERT INTO entregas (id_recolector, id_material, peso_kg, total) VALUES
(2, 1, 10.5, 57.75),
(3, 2, 8.3, 26.98);


INSERT INTO recompensas (id_usuario, monto, descripcion) VALUES
(2, 50.00, 'Descuento en el super'),
(3, 30.00, 'Cupón de comida rápida');

