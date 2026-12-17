-- ==========================================
-- DML - Datos iniciales de prueba
-- ==========================================

INSERT INTO categories (name, description, daily_rate) VALUES
('Económico', 'Vehículos compactos de bajo consumo de combustible', 550.00),
('Sedán', 'Vehículos medianos cómodos para ciudad y carretera', 850.00),
('SUV', 'Camionetas amplias con mayor capacidad de pasajeros y equipaje', 1300.00);

INSERT INTO vehicles (category_id, brand, model, year, license_plate, color, daily_rate, status, has_mechanical_issues, notes) VALUES
(1, 'Nissan', 'March', 2023, 'ABC-123-A', 'Blanco', 550.00, 'DISPONIBLE', FALSE, 'Excelente estado'),
(1, 'Chevrolet', 'Aveo', 2022, 'DEF-456-B', 'Gris', 580.00, 'DISPONIBLE', FALSE, 'Sin detalles'),
(2, 'Toyota', 'Corolla', 2024, 'GHI-789-C', 'Negro', 850.00, 'DISPONIBLE', FALSE, 'Listo para renta'),
(2, 'Honda', 'Civic', 2023, 'JKL-012-D', 'Rojo', 900.00, 'MANTENIMIENTO', TRUE, 'Revisión de frenos'),
(3, 'Mazda', 'CX-5', 2024, 'MNO-345-E', 'Azul', 1300.00, 'DISPONIBLE', FALSE, 'Servicio recién realizado');

INSERT INTO customers (full_name, address, birth_date, phone) VALUES
('Juan Pérez García', 'Av. Insurgentes Sur 123, CDMX', '1990-05-14', '5512345678'),
('María López Hernández', 'Calle Reforma 456, CDMX', '1988-11-22', '5587654321');

INSERT INTO employees (employee_number, full_name, birth_date, phone, username, password_hash, role, active) VALUES
('EMP-001', 'Carlos Ramírez Soto', '1992-03-10', '5544332211', 'empleado1', '$2a$10$7EqJtq98hPqEX7fNZaFWoOhi5E8h8V5h8h8h8h8h8h8h8h8h8h8h8', 'EMPLOYEE', TRUE);