-- Dados de exemplo para teste com H2
-- Este arquivo é executado automaticamente quando o Spring Boot inicia

-- Inserir marcas de carros
INSERT INTO car_brands (name, country, founded_year, description, website, created_at, updated_at) VALUES
('Toyota', 'Japan', 1937, 'Japanese automotive manufacturer known for reliability and innovation.', 'https://www.toyota.com', CURRENT_TIMESTAMP, CURRENT_TIMESTAMP),
('BMW', 'Germany', 1916, 'German luxury vehicle manufacturer.', 'https://www.bmw.com', CURRENT_TIMESTAMP, CURRENT_TIMESTAMP),
('Mercedes-Benz', 'Germany', 1926, 'German luxury automotive brand.', 'https://www.mercedes-benz.com', CURRENT_TIMESTAMP, CURRENT_TIMESTAMP),
('Ford', 'United States', 1903, 'American multinational automaker.', 'https://www.ford.com', CURRENT_TIMESTAMP, CURRENT_TIMESTAMP),
('Volkswagen', 'Germany', 1937, 'German automotive manufacturer.', 'https://www.volkswagen.com', CURRENT_TIMESTAMP, CURRENT_TIMESTAMP),
('Honda', 'Japan', 1948, 'Japanese multinational conglomerate known for motorcycles and automobiles.', 'https://www.honda.com', CURRENT_TIMESTAMP, CURRENT_TIMESTAMP),
('Nissan', 'Japan', 1933, 'Japanese multinational automobile manufacturer.', 'https://www.nissan.com', CURRENT_TIMESTAMP, CURRENT_TIMESTAMP),
('Audi', 'Germany', 1909, 'German luxury automobile manufacturer.', 'https://www.audi.com', CURRENT_TIMESTAMP, CURRENT_TIMESTAMP);

-- Inserir carros
INSERT INTO cars (model, year, color, price, engine_type, horsepower, fuel_type, transmission, mileage, description, is_available, created_at, updated_at, car_brand_id) VALUES
('Camry', 2023, 'Silver', 32000.00, 'V6', 301, 'Gasoline', 'Automatic', 15000, 'Reliable mid-size sedan with excellent fuel economy.', true, CURRENT_TIMESTAMP, CURRENT_TIMESTAMP, 1),
('Corolla', 2023, 'White', 22000.00, 'I4', 169, 'Gasoline', 'CVT', 8000, 'Compact car perfect for city driving.', true, CURRENT_TIMESTAMP, CURRENT_TIMESTAMP, 1),
('RAV4', 2023, 'Blue', 28000.00, 'I4 Hybrid', 219, 'Hybrid', 'CVT', 12000, 'Popular compact SUV with hybrid technology.', true, CURRENT_TIMESTAMP, CURRENT_TIMESTAMP, 1),
('3 Series', 2023, 'Black', 45000.00, 'I4 Turbo', 255, 'Gasoline', 'Automatic', 20000, 'Luxury sedan with sporty performance.', true, CURRENT_TIMESTAMP, CURRENT_TIMESTAMP, 2),
('X5', 2023, 'White', 65000.00, 'V8 Turbo', 523, 'Gasoline', 'Automatic', 18000, 'Premium SUV with powerful engine.', true, CURRENT_TIMESTAMP, CURRENT_TIMESTAMP, 2),
('C-Class', 2023, 'Silver', 42000.00, 'I4 Turbo', 255, 'Gasoline', 'Automatic', 22000, 'Luxury compact sedan with advanced features.', true, CURRENT_TIMESTAMP, CURRENT_TIMESTAMP, 3),
('E-Class', 2023, 'Black', 58000.00, 'V6 Turbo', 362, 'Gasoline', 'Automatic', 16000, 'Executive sedan with exceptional comfort.', true, CURRENT_TIMESTAMP, CURRENT_TIMESTAMP, 3),
('F-150', 2023, 'Red', 38000.00, 'V6 Turbo', 325, 'Gasoline', 'Automatic', 25000, 'Best-selling pickup truck in America.', true, CURRENT_TIMESTAMP, CURRENT_TIMESTAMP, 4),
('Mustang', 2023, 'Yellow', 35000.00, 'V8', 450, 'Gasoline', 'Manual', 5000, 'Iconic American muscle car.', true, CURRENT_TIMESTAMP, CURRENT_TIMESTAMP, 4),
('Golf', 2023, 'Gray', 24000.00, 'I4 Turbo', 147, 'Gasoline', 'Manual', 14000, 'Compact hatchback with European styling.', true, CURRENT_TIMESTAMP, CURRENT_TIMESTAMP, 5);
