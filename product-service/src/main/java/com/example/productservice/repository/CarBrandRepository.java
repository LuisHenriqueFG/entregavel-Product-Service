package com.example.productservice.repository;

import com.example.productservice.entity.CarBrand;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface CarBrandRepository extends JpaRepository<CarBrand, Long> {

    // Buscar marca por nome
    Optional<CarBrand> findByName(String name);

    // Buscar marcas por país
    List<CarBrand> findByCountry(String country);

    // Buscar marcas fundadas em um ano específico
    List<CarBrand> findByFoundedYear(Integer foundedYear);

    // Buscar marcas por país e ano de fundação
    List<CarBrand> findByCountryAndFoundedYear(String country, Integer foundedYear);

    // Buscar marcas que contêm uma palavra na descrição
    @Query("SELECT cb FROM CarBrand cb WHERE cb.description LIKE %:keyword%")
    List<CarBrand> findByDescriptionContaining(@Param("keyword") String keyword);

    // Buscar marcas ordenadas por nome
    List<CarBrand> findAllByOrderByNameAsc();

    // Contar carros por marca
    @Query("SELECT cb.name, COUNT(c) FROM CarBrand cb LEFT JOIN cb.cars c GROUP BY cb.id, cb.name")
    List<Object[]> countCarsByBrand();

    // Buscar marcas com mais de X carros
    @Query("SELECT cb FROM CarBrand cb WHERE SIZE(cb.cars) > :minCars")
    List<CarBrand> findBrandsWithMoreCarsThan(@Param("minCars") int minCars);

    // Verificar se existe marca com o nome
    boolean existsByName(String name);
}
