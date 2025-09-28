package com.example.productservice.controller;

import com.example.productservice.entity.Car;
import com.example.productservice.service.CarService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.math.BigDecimal;
import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/api/cars")
@CrossOrigin(origins = "*")
public class CarController {

    @Autowired
    private CarService carService;

    // GET /api/cars - Buscar todos os carros
    @GetMapping
    public ResponseEntity<List<Car>> getAllCars() {
        List<Car> cars = carService.findAll();
        return ResponseEntity.ok(cars);
    }

    // GET /api/cars/available - Buscar carros disponíveis
    @GetMapping("/available")
    public ResponseEntity<List<Car>> getAvailableCars() {
        List<Car> cars = carService.findAvailableCars();
        return ResponseEntity.ok(cars);
    }

    // GET /api/cars/price-asc - Buscar carros ordenados por preço (menor para maior)
    @GetMapping("/price-asc")
    public ResponseEntity<List<Car>> getCarsOrderedByPriceAsc() {
        List<Car> cars = carService.findAllOrderedByPriceAsc();
        return ResponseEntity.ok(cars);
    }

    // GET /api/cars/price-desc - Buscar carros ordenados por preço (maior para menor)
    @GetMapping("/price-desc")
    public ResponseEntity<List<Car>> getCarsOrderedByPriceDesc() {
        List<Car> cars = carService.findAllOrderedByPriceDesc();
        return ResponseEntity.ok(cars);
    }

    // GET /api/cars/year-desc - Buscar carros ordenados por ano (mais recentes primeiro)
    @GetMapping("/year-desc")
    public ResponseEntity<List<Car>> getCarsOrderedByYearDesc() {
        List<Car> cars = carService.findAllOrderedByYearDesc();
        return ResponseEntity.ok(cars);
    }

    // GET /api/cars/{id} - Buscar carro por ID
    @GetMapping("/{id}")
    public ResponseEntity<Car> getCarById(@PathVariable Long id) {
        Optional<Car> car = carService.findById(id);
        return car.map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    // GET /api/cars/brand/{brandId} - Buscar carros por marca
    @GetMapping("/brand/{brandId}")
    public ResponseEntity<List<Car>> getCarsByBrand(@PathVariable Long brandId) {
        List<Car> cars = carService.findByCarBrandId(brandId);
        return ResponseEntity.ok(cars);
    }

    // GET /api/cars/brand/{brandId}/price-asc - Buscar carros por marca ordenados por preço
    @GetMapping("/brand/{brandId}/price-asc")
    public ResponseEntity<List<Car>> getCarsByBrandOrderedByPrice(@PathVariable Long brandId) {
        List<Car> cars = carService.findByCarBrandIdOrderByPrice(brandId);
        return ResponseEntity.ok(cars);
    }

    // GET /api/cars/model/{model} - Buscar carros por modelo
    @GetMapping("/model/{model}")
    public ResponseEntity<List<Car>> getCarsByModel(@PathVariable String model) {
        List<Car> cars = carService.findByModel(model);
        return ResponseEntity.ok(cars);
    }

    // GET /api/cars/year/{year} - Buscar carros por ano
    @GetMapping("/year/{year}")
    public ResponseEntity<List<Car>> getCarsByYear(@PathVariable Integer year) {
        List<Car> cars = carService.findByYear(year);
        return ResponseEntity.ok(cars);
    }

    // GET /api/cars/year-range?start={start}&end={end} - Buscar carros por faixa de anos
    @GetMapping("/year-range")
    public ResponseEntity<List<Car>> getCarsByYearRange(
            @RequestParam Integer start, 
            @RequestParam Integer end) {
        List<Car> cars = carService.findByYearRange(start, end);
        return ResponseEntity.ok(cars);
    }

    // GET /api/cars/color/{color} - Buscar carros por cor
    @GetMapping("/color/{color}")
    public ResponseEntity<List<Car>> getCarsByColor(@PathVariable String color) {
        List<Car> cars = carService.findByColor(color);
        return ResponseEntity.ok(cars);
    }

    // GET /api/cars/price-range?min={min}&max={max} - Buscar carros por faixa de preço
    @GetMapping("/price-range")
    public ResponseEntity<List<Car>> getCarsByPriceRange(
            @RequestParam BigDecimal min, 
            @RequestParam BigDecimal max) {
        List<Car> cars = carService.findByPriceRange(min, max);
        return ResponseEntity.ok(cars);
    }

    // GET /api/cars/fuel-type/{fuelType} - Buscar carros por tipo de combustível
    @GetMapping("/fuel-type/{fuelType}")
    public ResponseEntity<List<Car>> getCarsByFuelType(@PathVariable String fuelType) {
        List<Car> cars = carService.findByFuelType(fuelType);
        return ResponseEntity.ok(cars);
    }

    // GET /api/cars/transmission/{transmission} - Buscar carros por transmissão
    @GetMapping("/transmission/{transmission}")
    public ResponseEntity<List<Car>> getCarsByTransmission(@PathVariable String transmission) {
        List<Car> cars = carService.findByTransmission(transmission);
        return ResponseEntity.ok(cars);
    }

    // GET /api/cars/horsepower-greater/{horsepower} - Buscar carros com potência maior que X
    @GetMapping("/horsepower-greater/{horsepower}")
    public ResponseEntity<List<Car>> getCarsByHorsepowerGreaterThan(@PathVariable Integer horsepower) {
        List<Car> cars = carService.findByHorsepowerGreaterThan(horsepower);
        return ResponseEntity.ok(cars);
    }

    // GET /api/cars/mileage-less/{mileage} - Buscar carros com quilometragem menor que X
    @GetMapping("/mileage-less/{mileage}")
    public ResponseEntity<List<Car>> getCarsByMileageLessThan(@PathVariable Integer mileage) {
        List<Car> cars = carService.findByMileageLessThan(mileage);
        return ResponseEntity.ok(cars);
    }

    // GET /api/cars/available/price-less/{price} - Buscar carros disponíveis com preço menor que X
    @GetMapping("/available/price-less/{price}")
    public ResponseEntity<List<Car>> getAvailableCarsWithPriceLessThan(@PathVariable BigDecimal price) {
        List<Car> cars = carService.findAvailableCarsWithPriceLessThan(price);
        return ResponseEntity.ok(cars);
    }

    // GET /api/cars/brand/{brandId}/model/{model} - Buscar carros por marca e modelo
    @GetMapping("/brand/{brandId}/model/{model}")
    public ResponseEntity<List<Car>> getCarsByBrandAndModel(
            @PathVariable Long brandId, 
            @PathVariable String model) {
        List<Car> cars = carService.findByCarBrandIdAndModel(brandId, model);
        return ResponseEntity.ok(cars);
    }

    // GET /api/cars/brand/{brandId}/year/{year} - Buscar carros por marca e ano
    @GetMapping("/brand/{brandId}/year/{year}")
    public ResponseEntity<List<Car>> getCarsByBrandAndYear(
            @PathVariable Long brandId, 
            @PathVariable Integer year) {
        List<Car> cars = carService.findByCarBrandIdAndYear(brandId, year);
        return ResponseEntity.ok(cars);
    }

    // GET /api/cars/brand/{brandId}/fuel-type/{fuelType} - Buscar carros por marca e combustível
    @GetMapping("/brand/{brandId}/fuel-type/{fuelType}")
    public ResponseEntity<List<Car>> getCarsByBrandAndFuelType(
            @PathVariable Long brandId, 
            @PathVariable String fuelType) {
        List<Car> cars = carService.findByCarBrandIdAndFuelType(brandId, fuelType);
        return ResponseEntity.ok(cars);
    }

    // GET /api/cars/search?keyword={keyword} - Buscar carros por palavra-chave na descrição
    @GetMapping("/search")
    public ResponseEntity<List<Car>> searchCars(@RequestParam String keyword) {
        List<Car> cars = carService.findByDescriptionContaining(keyword);
        return ResponseEntity.ok(cars);
    }

    // GET /api/cars/count/brand/{brandId} - Contar carros por marca
    @GetMapping("/count/brand/{brandId}")
    public ResponseEntity<Long> countCarsByBrand(@PathVariable Long brandId) {
        Long count = carService.countByCarBrandId(brandId);
        return ResponseEntity.ok(count);
    }

    // POST /api/cars - Criar novo carro
    @PostMapping
    public ResponseEntity<Car> createCar(@RequestBody Car car) {
        try {
            Car createdCar = carService.save(car);
            return ResponseEntity.status(HttpStatus.CREATED).body(createdCar);
        } catch (RuntimeException | IllegalArgumentException e) {
            return ResponseEntity.badRequest().build();
        }
    }

    // PUT /api/cars/{id} - Atualizar carro existente
    @PutMapping("/{id}")
    public ResponseEntity<Car> updateCar(@PathVariable Long id, @RequestBody Car carDetails) {
        try {
            Car updatedCar = carService.update(id, carDetails);
            return ResponseEntity.ok(updatedCar);
        } catch (RuntimeException e) {
            return ResponseEntity.notFound().build();
        }
    }

    // DELETE /api/cars/{id} - Deletar carro
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteCar(@PathVariable Long id) {
        try {
            carService.deleteById(id);
            return ResponseEntity.noContent().build();
        } catch (RuntimeException e) {
            return ResponseEntity.notFound().build();
        }
    }

    // PATCH /api/cars/{id}/toggle-availability - Alterar disponibilidade do carro
    @PatchMapping("/{id}/toggle-availability")
    public ResponseEntity<Car> toggleCarAvailability(@PathVariable Long id) {
        try {
            Car car = carService.toggleAvailability(id);
            return ResponseEntity.ok(car);
        } catch (RuntimeException e) {
            return ResponseEntity.notFound().build();
        }
    }

    // GET /api/cars/exists/{id} - Verificar se carro existe
    @GetMapping("/exists/{id}")
    public ResponseEntity<Boolean> checkCarExists(@PathVariable Long id) {
        boolean exists = carService.existsById(id);
        return ResponseEntity.ok(exists);
    }
}
