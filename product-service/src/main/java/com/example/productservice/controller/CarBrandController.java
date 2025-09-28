package com.example.productservice.controller;

import com.example.productservice.entity.CarBrand;
import com.example.productservice.service.CarBrandService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/api/car-brands")
@CrossOrigin(origins = "*")
public class CarBrandController {

    @Autowired
    private CarBrandService carBrandService;

    // GET /api/car-brands - Buscar todas as marcas
    @GetMapping
    public ResponseEntity<List<CarBrand>> getAllCarBrands() {
        List<CarBrand> carBrands = carBrandService.findAll();
        return ResponseEntity.ok(carBrands);
    }

    // GET /api/car-brands/ordered - Buscar marcas ordenadas por nome
    @GetMapping("/ordered")
    public ResponseEntity<List<CarBrand>> getAllCarBrandsOrdered() {
        List<CarBrand> carBrands = carBrandService.findAllOrderedByName();
        return ResponseEntity.ok(carBrands);
    }

    // GET /api/car-brands/{id} - Buscar marca por ID
    @GetMapping("/{id}")
    public ResponseEntity<CarBrand> getCarBrandById(@PathVariable Long id) {
        Optional<CarBrand> carBrand = carBrandService.findById(id);
        return carBrand.map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    // GET /api/car-brands/name/{name} - Buscar marca por nome
    @GetMapping("/name/{name}")
    public ResponseEntity<CarBrand> getCarBrandByName(@PathVariable String name) {
        Optional<CarBrand> carBrand = carBrandService.findByName(name);
        return carBrand.map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    // GET /api/car-brands/country/{country} - Buscar marcas por país
    @GetMapping("/country/{country}")
    public ResponseEntity<List<CarBrand>> getCarBrandsByCountry(@PathVariable String country) {
        List<CarBrand> carBrands = carBrandService.findByCountry(country);
        return ResponseEntity.ok(carBrands);
    }

    // GET /api/car-brands/founded/{year} - Buscar marcas por ano de fundação
    @GetMapping("/founded/{year}")
    public ResponseEntity<List<CarBrand>> getCarBrandsByFoundedYear(@PathVariable Integer year) {
        List<CarBrand> carBrands = carBrandService.findByFoundedYear(year);
        return ResponseEntity.ok(carBrands);
    }

    // GET /api/car-brands/country/{country}/founded/{year} - Buscar marcas por país e ano
    @GetMapping("/country/{country}/founded/{year}")
    public ResponseEntity<List<CarBrand>> getCarBrandsByCountryAndFoundedYear(
            @PathVariable String country, 
            @PathVariable Integer year) {
        List<CarBrand> carBrands = carBrandService.findByCountryAndFoundedYear(country, year);
        return ResponseEntity.ok(carBrands);
    }

    // GET /api/car-brands/search?keyword={keyword} - Buscar marcas por palavra-chave
    @GetMapping("/search")
    public ResponseEntity<List<CarBrand>> searchCarBrands(@RequestParam String keyword) {
        List<CarBrand> carBrands = carBrandService.findByDescriptionContaining(keyword);
        return ResponseEntity.ok(carBrands);
    }

    // GET /api/car-brands/statistics/cars-count - Contar carros por marca
    @GetMapping("/statistics/cars-count")
    public ResponseEntity<List<Object[]>> getCarsCountByBrand() {
        List<Object[]> statistics = carBrandService.countCarsByBrand();
        return ResponseEntity.ok(statistics);
    }

    // GET /api/car-brands/statistics/min-cars/{minCars} - Buscar marcas com mais de X carros
    @GetMapping("/statistics/min-cars/{minCars}")
    public ResponseEntity<List<CarBrand>> getBrandsWithMoreCarsThan(@PathVariable int minCars) {
        List<CarBrand> carBrands = carBrandService.findBrandsWithMoreCarsThan(minCars);
        return ResponseEntity.ok(carBrands);
    }

    // POST /api/car-brands - Criar nova marca
    @PostMapping
    public ResponseEntity<CarBrand> createCarBrand(@RequestBody CarBrand carBrand) {
        try {
            CarBrand createdCarBrand = carBrandService.save(carBrand);
            return ResponseEntity.status(HttpStatus.CREATED).body(createdCarBrand);
        } catch (IllegalArgumentException e) {
            return ResponseEntity.badRequest().build();
        }
    }

    // PUT /api/car-brands/{id} - Atualizar marca existente
    @PutMapping("/{id}")
    public ResponseEntity<CarBrand> updateCarBrand(@PathVariable Long id, @RequestBody CarBrand carBrandDetails) {
        try {
            CarBrand updatedCarBrand = carBrandService.update(id, carBrandDetails);
            return ResponseEntity.ok(updatedCarBrand);
        } catch (RuntimeException e) {
            return ResponseEntity.notFound().build();
        } catch (IllegalArgumentException e) {
            return ResponseEntity.badRequest().build();
        }
    }

    // DELETE /api/car-brands/{id} - Deletar marca
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteCarBrand(@PathVariable Long id) {
        try {
            carBrandService.deleteById(id);
            return ResponseEntity.noContent().build();
        } catch (RuntimeException e) {
            return ResponseEntity.notFound().build();
        }
    }

    // GET /api/car-brands/exists/{id} - Verificar se marca existe
    @GetMapping("/exists/{id}")
    public ResponseEntity<Boolean> checkCarBrandExists(@PathVariable Long id) {
        boolean exists = carBrandService.existsById(id);
        return ResponseEntity.ok(exists);
    }

    // GET /api/car-brands/exists/name/{name} - Verificar se marca existe por nome
    @GetMapping("/exists/name/{name}")
    public ResponseEntity<Boolean> checkCarBrandExistsByName(@PathVariable String name) {
        boolean exists = carBrandService.existsByName(name);
        return ResponseEntity.ok(exists);
    }
}
