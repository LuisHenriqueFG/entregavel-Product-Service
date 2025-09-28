package com.example.productservice.service;

import com.example.productservice.entity.Car;
import com.example.productservice.entity.CarBrand;
import com.example.productservice.repository.CarRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;
import java.util.List;
import java.util.Optional;

@Service
@Transactional
public class CarService {

    @Autowired
    private CarRepository carRepository;

    @Autowired
    private CarBrandService carBrandService;

    // Buscar todos os carros
    public List<Car> findAll() {
        return carRepository.findAll();
    }

    // Buscar carro por ID
    public Optional<Car> findById(Long id) {
        return carRepository.findById(id);
    }

    // Buscar carros por marca
    public List<Car> findByCarBrandId(Long carBrandId) {
        return carRepository.findByCarBrandId(carBrandId);
    }

    // Buscar carros por modelo
    public List<Car> findByModel(String model) {
        return carRepository.findByModel(model);
    }

    // Buscar carros por ano
    public List<Car> findByYear(Integer year) {
        return carRepository.findByYear(year);
    }

    // Buscar carros por cor
    public List<Car> findByColor(String color) {
        return carRepository.findByColor(color);
    }

    // Buscar carros por faixa de preço
    public List<Car> findByPriceRange(BigDecimal minPrice, BigDecimal maxPrice) {
        return carRepository.findByPriceBetween(minPrice, maxPrice);
    }

    // Buscar carros por tipo de combustível
    public List<Car> findByFuelType(String fuelType) {
        return carRepository.findByFuelType(fuelType);
    }

    // Buscar carros por transmissão
    public List<Car> findByTransmission(String transmission) {
        return carRepository.findByTransmission(transmission);
    }

    // Buscar carros disponíveis
    public List<Car> findAvailableCars() {
        return carRepository.findByIsAvailableTrue();
    }

    // Buscar carros por marca e modelo
    public List<Car> findByCarBrandIdAndModel(Long carBrandId, String model) {
        return carRepository.findByCarBrandIdAndModel(carBrandId, model);
    }

    // Buscar carros por marca e ano
    public List<Car> findByCarBrandIdAndYear(Long carBrandId, Integer year) {
        return carRepository.findByCarBrandIdAndYear(carBrandId, year);
    }

    // Buscar carros por marca e tipo de combustível
    public List<Car> findByCarBrandIdAndFuelType(Long carBrandId, String fuelType) {
        return carRepository.findByCarBrandIdAndFuelType(carBrandId, fuelType);
    }

    // Buscar carros com potência maior que X
    public List<Car> findByHorsepowerGreaterThan(Integer minHorsepower) {
        return carRepository.findByHorsepowerGreaterThan(minHorsepower);
    }

    // Buscar carros com quilometragem menor que X
    public List<Car> findByMileageLessThan(Integer maxMileage) {
        return carRepository.findByMileageLessThan(maxMileage);
    }

    // Buscar carros por faixa de anos
    public List<Car> findByYearRange(Integer startYear, Integer endYear) {
        return carRepository.findByYearBetween(startYear, endYear);
    }

    // Buscar carros ordenados por preço (menor para maior)
    public List<Car> findAllOrderedByPriceAsc() {
        return carRepository.findAllByOrderByPriceAsc();
    }

    // Buscar carros ordenados por preço (maior para menor)
    public List<Car> findAllOrderedByPriceDesc() {
        return carRepository.findAllByOrderByPriceDesc();
    }

    // Buscar carros ordenados por ano (mais recentes primeiro)
    public List<Car> findAllOrderedByYearDesc() {
        return carRepository.findAllByOrderByYearDesc();
    }

    // Buscar carros disponíveis com preço menor que X
    public List<Car> findAvailableCarsWithPriceLessThan(BigDecimal maxPrice) {
        return carRepository.findAvailableCarsWithPriceLessThan(maxPrice);
    }

    // Buscar carros por marca, ordenados por preço
    public List<Car> findByCarBrandIdOrderByPrice(Long carBrandId) {
        return carRepository.findByCarBrandIdOrderByPriceAsc(carBrandId);
    }

    // Contar carros por marca
    public Long countByCarBrandId(Long brandId) {
        return carRepository.countByCarBrandId(brandId);
    }

    // Buscar carros por palavra-chave na descrição
    public List<Car> findByDescriptionContaining(String keyword) {
        return carRepository.findByDescriptionContaining(keyword);
    }

    // Salvar novo carro
    public Car save(Car car) {
        // Verificar se a marca existe
        if (car.getCarBrand() != null && car.getCarBrand().getId() != null) {
            CarBrand carBrand = carBrandService.findById(car.getCarBrand().getId())
                    .orElseThrow(() -> new RuntimeException("Marca não encontrada com ID: " + car.getCarBrand().getId()));
            car.setCarBrand(carBrand);
        } else {
            throw new IllegalArgumentException("Marca é obrigatória para criar um carro!");
        }
        
        return carRepository.save(car);
    }

    // Atualizar carro existente
    public Car update(Long id, Car carDetails) {
        Car car = carRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Carro não encontrado com ID: " + id));

        // Verificar se a marca existe se estiver sendo alterada
        if (carDetails.getCarBrand() != null && carDetails.getCarBrand().getId() != null) {
            CarBrand carBrand = carBrandService.findById(carDetails.getCarBrand().getId())
                    .orElseThrow(() -> new RuntimeException("Marca não encontrada com ID: " + carDetails.getCarBrand().getId()));
            car.setCarBrand(carBrand);
        }

        car.setModel(carDetails.getModel());
        car.setYear(carDetails.getYear());
        car.setColor(carDetails.getColor());
        car.setPrice(carDetails.getPrice());
        car.setEngineType(carDetails.getEngineType());
        car.setHorsepower(carDetails.getHorsepower());
        car.setFuelType(carDetails.getFuelType());
        car.setTransmission(carDetails.getTransmission());
        car.setMileage(carDetails.getMileage());
        car.setDescription(carDetails.getDescription());
        car.setIsAvailable(carDetails.getIsAvailable());

        return carRepository.save(car);
    }

    // Deletar carro
    public void deleteById(Long id) {
        if (!carRepository.existsById(id)) {
            throw new RuntimeException("Carro não encontrado com ID: " + id);
        }
        carRepository.deleteById(id);
    }

    // Alterar disponibilidade do carro
    public Car toggleAvailability(Long id) {
        Car car = carRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Carro não encontrado com ID: " + id));
        
        car.setIsAvailable(!car.getIsAvailable());
        return carRepository.save(car);
    }

    // Verificar se carro existe
    public boolean existsById(Long id) {
        return carRepository.existsById(id);
    }
}
