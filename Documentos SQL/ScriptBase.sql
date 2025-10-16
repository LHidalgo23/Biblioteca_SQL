CREATE DATABASE IF NOT EXISTS Base;
USE Base;

-- Tabla: autor
CREATE TABLE autor (
    id_autor INT PRIMARY KEY,
    nombre VARCHAR(135) NOT NULL
);

-- Tabla: libro
CREATE TABLE libro (
    id_libro INT PRIMARY KEY,
    titulo VARCHAR(135) NOT NULL,
    publicacion INT,
    genero VARCHAR(45),
    isbn VARCHAR(45),
    estado BOOLEAN DEFAULT TRUE
);


-- Tabla: usuario
CREATE TABLE usuario (
    id_usuario INT PRIMARY KEY,
    nombre VARCHAR(135) NOT NULL,
    email VARCHAR(135) NOT NULL
);

-- Tabla: escrito_por 
CREATE TABLE escrito_por (
    id_libro INT NOT NULL,
    autor_id_autor INT NOT NULL,
    PRIMARY KEY (id_libro, autor_id_autor),
    FOREIGN KEY (id_libro) REFERENCES libro(id_libro) ON DELETE CASCADE,
    FOREIGN KEY (autor_id_autor) REFERENCES autor(id_autor) ON DELETE CASCADE
);

-- Tabla: prestamo 
CREATE TABLE prestamo (
    id_prestamo INT PRIMARY KEY AUTO_INCREMENT,
    fecha_prestamo DATE NOT NULL,
    fecha_devolucion DATE,
    libro_id_libro INT NOT NULL,
    usuario_id_usuario INT NOT NULL,
    FOREIGN KEY (libro_id_libro) REFERENCES libro(id_libro) ON DELETE CASCADE,
    FOREIGN KEY (usuario_id_usuario) REFERENCES usuario(id_usuario) ON DELETE CASCADE
);