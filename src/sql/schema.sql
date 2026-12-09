CREATE TABLE IF NOT EXISTS products (
    id INT AUTO_INCREMENT PRIMARY KEY,
    name VARCHAR(100) NOT NULL UNIQUE,
    catalog_name VARCHAR(100) NOT NULL UNIQUE,
    stock INT NOT NULL DEFAULT 0,
    price DECIMAL(10,2) NOT NULL,
    image VARCHAR(255) NOT NULL,
    CONSTRAINT stock_non_negative CHECK(stock >= 0),
    CONSTRAINT price_non_negative CHECK(price >= 0)
) ENGINE=InnoDB;

CREATE TABLE IF NOT EXISTS cart_items (
    product_id INT PRIMARY KEY,
    quantity INT NOT NULL,
    FOREIGN KEY(product_id) REFERENCES products(id) ON DELETE CASCADE,
    CONSTRAINT quantity_positive CHECK(quantity > 0)
) ENGINE=InnoDB;

CREATE TABLE IF NOT EXISTS sales (
    id INT AUTO_INCREMENT PRIMARY KEY,
    payment DECIMAL(10,2) NOT NULL,
    total DECIMAL(10,2) NOT NULL,
    change_amount DECIMAL(10,2) NOT NULL,
    created_at TIMESTAMP NOT NULL DEFAULT CURRENT_TIMESTAMP
) ENGINE=InnoDB;

CREATE TABLE IF NOT EXISTS sale_items (
    id INT AUTO_INCREMENT PRIMARY KEY,
    sale_id INT NOT NULL,
    product_id INT NOT NULL,
    quantity INT NOT NULL,
    unit_price DECIMAL(10,2) NOT NULL,
    subtotal DECIMAL(10,2) NOT NULL,
    FOREIGN KEY(sale_id) REFERENCES sales(id) ON DELETE CASCADE,
    FOREIGN KEY(product_id) REFERENCES products(id)
) ENGINE=InnoDB;

INSERT IGNORE INTO products(name, catalog_name, stock, price, image) VALUES
('Frijoles', 'Frijol(1 kg)', 100, 36.90, 'frijol1.jpg'),
('Arroz', 'Arroz(1 kg)', 101, 26.50, 'arroz.jpg'),
('Aceite', 'Aceite(1 L)', 102, 25.55, 'aceite.jpg'),
('Azucar', 'Azucar(1 kg)', 103, 29.90, 'azucar.jpg'),
('Atun', 'Lata de atun(Pza)', 104, 15.90, 'atun.jpg'),
('Pan Blanco', 'Paquete Pan Blanco(G)', 105, 36.80, 'producto3.jpg'),
('Papel Higienico', 'Papel Higienico(4 piezas)', 106, 20.00, 'rollo.jpg'),
('Leche', 'Leche(1 L)', 107, 19.85, 'leche.jpg'),
('Cloro', 'Cloro(1 L)', 108, 14.50, 'cloro.png'),
('Garrafon de Agua', 'Garrafon de Agua(19 L)', 109, 38.00, 'garrafon.jpg');
