-- Create cars table
CREATE TABLE cars (
    id BIGSERIAL PRIMARY KEY,
    model VARCHAR(100) NOT NULL,
    year INTEGER NOT NULL,
    color VARCHAR(50),
    price DECIMAL(10,2),
    engine_type VARCHAR(50),
    horsepower INTEGER,
    fuel_type VARCHAR(30),
    transmission VARCHAR(30),
    mileage INTEGER,
    description TEXT,
    is_available BOOLEAN DEFAULT TRUE,
    created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    updated_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    car_brand_id BIGINT NOT NULL,
    CONSTRAINT fk_cars_car_brand FOREIGN KEY (car_brand_id) REFERENCES car_brands(id) ON DELETE CASCADE
);

-- Create indexes for better performance
CREATE INDEX idx_cars_model ON cars(model);
CREATE INDEX idx_cars_year ON cars(year);
CREATE INDEX idx_cars_car_brand_id ON cars(car_brand_id);
CREATE INDEX idx_cars_is_available ON cars(is_available);

-- Insert some sample data
INSERT INTO cars (model, year, color, price, engine_type, horsepower, fuel_type, transmission, mileage, description, car_brand_id) VALUES
('Camry', 2023, 'Silver', 32000.00, 'V6', 301, 'Gasoline', 'Automatic', 15000, 'Reliable mid-size sedan with excellent fuel economy.', 1),
('Corolla', 2023, 'White', 22000.00, 'I4', 169, 'Gasoline', 'CVT', 8000, 'Compact car perfect for city driving.', 1),
('RAV4', 2023, 'Blue', 28000.00, 'I4 Hybrid', 219, 'Hybrid', 'CVT', 12000, 'Popular compact SUV with hybrid technology.', 1),
('3 Series', 2023, 'Black', 45000.00, 'I4 Turbo', 255, 'Gasoline', 'Automatic', 20000, 'Luxury sedan with sporty performance.', 2),
('X5', 2023, 'White', 65000.00, 'V8 Turbo', 523, 'Gasoline', 'Automatic', 18000, 'Premium SUV with powerful engine.', 2),
('C-Class', 2023, 'Silver', 42000.00, 'I4 Turbo', 255, 'Gasoline', 'Automatic', 22000, 'Luxury compact sedan with advanced features.', 3),
('E-Class', 2023, 'Black', 58000.00, 'V6 Turbo', 362, 'Gasoline', 'Automatic', 16000, 'Executive sedan with exceptional comfort.', 3),
('F-150', 2023, 'Red', 38000.00, 'V6 Turbo', 325, 'Gasoline', 'Automatic', 25000, 'Best-selling pickup truck in America.', 4),
('Mustang', 2023, 'Yellow', 35000.00, 'V8', 450, 'Gasoline', 'Manual', 5000, 'Iconic American muscle car.', 4),
('Golf', 2023, 'Gray', 24000.00, 'I4 Turbo', 147, 'Gasoline', 'Manual', 14000, 'Compact hatchback with European styling.', 5);
