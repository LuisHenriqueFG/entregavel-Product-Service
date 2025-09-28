package com.example.productservice.repository;

import com.example.productservice.entity.Car;
import com.example.productservice.entity.CarBrand;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.math.BigDecimal;
import java.util.List;
import java.util.Optional;

@Repository
public interface CarRepository extends JpaRepository<Car, Long> {

    // Buscar carros por marca
    List<Car> findByCarBrand(CarBrand carBrand);

    // Buscar carros por ID da marca
    List<Car> findByCarBrandId(Long carBrandId);

    // Buscar carros por modelo
    List<Car> findByModel(String model);

    // Buscar carros por ano
    List<Car> findByYear(Integer year);

    // Buscar carros por cor
    List<Car> findByColor(String color);

    // Buscar carros por faixa de preço
    List<Car> findByPriceBetween(BigDecimal minPrice, BigDecimal maxPrice);

    // Buscar carros por tipo de combustível
    List<Car> findByFuelType(String fuelType);

    // Buscar carros por transmissão
    List<Car> findByTransmission(String transmission);

    // Buscar carros disponíveis
    List<Car> findByIsAvailableTrue();

    // Buscar carros indisponíveis
    List<Car> findByIsAvailableFalse();

    // Buscar carros por marca e modelo
    List<Car> findByCarBrandIdAndModel(Long carBrandId, String model);

    // Buscar carros por marca e ano
    List<Car> findByCarBrandIdAndYear(Long carBrandId, Integer year);

    // Buscar carros por marca e tipo de combustível
    List<Car> findByCarBrandIdAndFuelType(Long carBrandId, String fuelType);

    // Buscar carros com potência maior que X
    @Query("SELECT c FROM Car c WHERE c.horsepower > :minHorsepower")
    List<Car> findByHorsepowerGreaterThan(@Param("minHorsepower") Integer minHorsepower);

    // Buscar carros com quilometragem menor que X
    @Query("SELECT c FROM Car c WHERE c.mileage < :maxMileage")
    List<Car> findByMileageLessThan(@Param("maxMileage") Integer maxMileage);

    // Buscar carros por faixa de anos
    @Query("SELECT c FROM Car c WHERE c.year BETWEEN :startYear AND :endYear")
    List<Car> findByYearBetween(@Param("startYear") Integer startYear, @Param("endYear") Integer endYear);

    // Buscar carros ordenados por preço (menor para maior)
    List<Car> findAllByOrderByPriceAsc();

    // Buscar carros ordenados por preço (maior para menor)
    List<Car> findAllByOrderByPriceDesc();

    // Buscar carros ordenados por ano (mais recentes primeiro)
    List<Car> findAllByOrderByYearDesc();

    // Buscar carros com preço menor que X e disponíveis
    @Query("SELECT c FROM Car c WHERE c.price < :maxPrice AND c.isAvailable = true")
    List<Car> findAvailableCarsWithPriceLessThan(@Param("maxPrice") BigDecimal maxPrice);

    // Buscar carros por marca, ordenados por preço
    @Query("SELECT c FROM Car c WHERE c.carBrand.id = :brandId ORDER BY c.price ASC")
    List<Car> findByCarBrandIdOrderByPriceAsc(@Param("brandId") Long brandId);

    // Contar carros por marca
    @Query("SELECT COUNT(c) FROM Car c WHERE c.carBrand.id = :brandId")
    Long countByCarBrandId(@Param("brandId") Long brandId);

    // Buscar carros com descrição contendo palavra-chave
    @Query("SELECT c FROM Car c WHERE c.description LIKE %:keyword%")
    List<Car> findByDescriptionContaining(@Param("keyword") String keyword);
}
