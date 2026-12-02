-- Categorías
INSERT IGNORE INTO categorias (id_categoria, nombre, descripcion, estado) VALUES
(1, 'Laptops', 'Computadoras portátiles', 1),
(2, 'Celulares', 'Teléfonos inteligentes', 1),
(3, 'Audio', 'Audífonos y bocinas', 1),
(4, 'Accesorios', 'Mouse, teclados y cargadores', 1),
(5, 'Monitores', 'Pantallas para PC', 0);

-- Productos
INSERT IGNORE INTO productos (id_producto, codigo, nombre, marca, modelo, precio, stock, estado, id_categoria) VALUES
(1, 'LAP-001', 'Laptop Inspiron 15', 'Dell', 'Inspiron 3520', 45000.00, 12, 1, 1),
(2, 'LAP-002', 'Laptop IdeaPad 3', 'Lenovo', 'IdeaPad 3 15ITL6', 38500.00, 4, 1, 1),
(3, 'LAP-003', 'MacBook Air M2', 'Apple', 'MLY33LL/A', 85000.00, 25, 1, 1),
(4, 'CEL-001', 'Galaxy A54', 'Samsung', 'SM-A546E', 22000.00, 30, 1, 2),
(5, 'CEL-002', 'iPhone 15', 'Apple', 'A3090', 62000.00, 3, 1, 2),
(6, 'CEL-003', 'Redmi Note 13', 'Xiaomi', '23129RAA4G', 14500.00, 18, 1, 2),
(7, 'AUD-001', 'Audífonos WH-1000XM5', 'Sony', 'WH-1000XM5', 21000.00, 8, 1, 3),
(8, 'AUD-002', 'Bocina Flip 6', 'JBL', 'Flip 6', 7500.00, 40, 1, 3),
(9, 'ACC-001', 'Mouse MX Master 3S', 'Logitech', 'MX Master 3S', 5200.00, 2, 1, 4),
(10, 'ACC-002', 'Teclado mecánico K552', 'Redragon', 'K552', 2800.00, 15, 1, 4);