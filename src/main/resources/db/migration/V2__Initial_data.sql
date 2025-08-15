-- Usuarios
INSERT INTO usuarios (nombre, email, username, password, role) VALUES
('Maria Garcia', 'maria@example.com', 'maria', '$2a$10$xn3LIw.5WjL8vqK0YVQZP.FYVZ7XlWtGJ9XZCZ6X3bW6XKJd9YbZG', 'USER'),
('Carlos Lopez', 'carlos@example.com', 'carlos', '$2a$10$xn3LIw.5WjL8vqK0YVQZP.FYVZ7XlWtGJ9XZCZ6X3bW6XKJd9YbZG', 'USER'),
('Admin Sistema', 'admin@foro.com', 'admin', '$2a$10$xn3LIw.5WjL8vqK0YVQZP.FYVZ7XlWtGJ9XZCZ6X3bW6XKJd9YbZG', 'ADMIN');

-- Cursos
INSERT INTO cursos (nombre, categoria) VALUES
('Spring Boot', 'Programación'),
('MySQL', 'Bases de datos'),
('Docker', 'DevOps');

-- Topicos (asumiendo IDs 1,2,3 para usuarios y cursos)
INSERT INTO topicos (titulo, mensaje, fecha_creacion, status, autor_id, curso_id) VALUES
('Problema con configuración', 'No puedo hacer funcionar mi aplicación', NOW(), 'ABIERTO', 1, 1),
('Consulta sobre JOINs', 'Cómo hago joins complejos?', NOW(), 'ABIERTO', 2, 2),
('Docker compose', 'Cómo configurar múltiples servicios', NOW(), 'ABIERTO', 3, 3);