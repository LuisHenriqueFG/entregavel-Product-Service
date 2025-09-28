-- Create car_brands table
CREATE TABLE car_brands (
    id BIGSERIAL PRIMARY KEY,
    name VARCHAR(100) NOT NULL UNIQUE,
    country VARCHAR(100),
    founded_year INTEGER,
    description TEXT,
    website VARCHAR(255),
    created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    updated_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP
);

-- Create index on name for better performance
CREATE INDEX idx_car_brands_name ON car_brands(name);

-- Insert some sample data
INSERT INTO car_brands (name, country, founded_year, description, website) VALUES
('Toyota', 'Japan', 1937, 'Japanese automotive manufacturer known for reliability and innovation.', 'https://www.toyota.com'),
('BMW', 'Germany', 1916, 'German luxury vehicle manufacturer.', 'https://www.bmw.com'),
('Mercedes-Benz', 'Germany', 1926, 'German luxury automotive brand.', 'https://www.mercedes-benz.com'),
('Ford', 'United States', 1903, 'American multinational automaker.', 'https://www.ford.com'),
('Volkswagen', 'Germany', 1937, 'German automotive manufacturer.', 'https://www.volkswagen.com'),
('Honda', 'Japan', 1948, 'Japanese multinational conglomerate known for motorcycles and automobiles.', 'https://www.honda.com'),
('Nissan', 'Japan', 1933, 'Japanese multinational automobile manufacturer.', 'https://www.nissan.com'),
('Audi', 'Germany', 1909, 'German luxury automobile manufacturer.', 'https://www.audi.com');
