package com.example.productservice.service;

import com.example.productservice.entity.CarBrand;
import com.example.productservice.repository.CarBrandRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Optional;

@Service
@Transactional
public class CarBrandService {

    @Autowired
    private CarBrandRepository carBrandRepository;

    // Buscar todas as marcas
    public List<CarBrand> findAll() {
        return carBrandRepository.findAll();
    }

    // Buscar marca por ID
    public Optional<CarBrand> findById(Long id) {
        return carBrandRepository.findById(id);
    }

    // Buscar marca por nome
    public Optional<CarBrand> findByName(String name) {
        return carBrandRepository.findByName(name);
    }

    // Buscar marcas por país
    public List<CarBrand> findByCountry(String country) {
        return carBrandRepository.findByCountry(country);
    }

    // Buscar marcas por ano de fundação
    public List<CarBrand> findByFoundedYear(Integer foundedYear) {
        return carBrandRepository.findByFoundedYear(foundedYear);
    }

    // Buscar marcas por país e ano
    public List<CarBrand> findByCountryAndFoundedYear(String country, Integer foundedYear) {
        return carBrandRepository.findByCountryAndFoundedYear(country, foundedYear);
    }

    // Buscar marcas por palavra-chave na descrição
    public List<CarBrand> findByDescriptionContaining(String keyword) {
        return carBrandRepository.findByDescriptionContaining(keyword);
    }

    // Buscar marcas ordenadas por nome
    public List<CarBrand> findAllOrderedByName() {
        return carBrandRepository.findAllByOrderByNameAsc();
    }

    // Contar carros por marca
    public List<Object[]> countCarsByBrand() {
        return carBrandRepository.countCarsByBrand();
    }

    // Buscar marcas com mais de X carros
    public List<CarBrand> findBrandsWithMoreCarsThan(int minCars) {
        return carBrandRepository.findBrandsWithMoreCarsThan(minCars);
    }

    // Salvar nova marca
    public CarBrand save(CarBrand carBrand) {
        if (carBrandRepository.existsByName(carBrand.getName())) {
            throw new IllegalArgumentException("Marca com nome '" + carBrand.getName() + "' já existe!");
        }
        return carBrandRepository.save(carBrand);
    }

    // Atualizar marca existente
    public CarBrand update(Long id, CarBrand carBrandDetails) {
        CarBrand carBrand = carBrandRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Marca não encontrada com ID: " + id));

        // Verificar se o nome está sendo alterado e se já existe
        if (!carBrand.getName().equals(carBrandDetails.getName()) && 
            carBrandRepository.existsByName(carBrandDetails.getName())) {
            throw new IllegalArgumentException("Marca com nome '" + carBrandDetails.getName() + "' já existe!");
        }

        carBrand.setName(carBrandDetails.getName());
        carBrand.setCountry(carBrandDetails.getCountry());
        carBrand.setFoundedYear(carBrandDetails.getFoundedYear());
        carBrand.setDescription(carBrandDetails.getDescription());
        carBrand.setWebsite(carBrandDetails.getWebsite());

        return carBrandRepository.save(carBrand);
    }

    // Deletar marca
    public void deleteById(Long id) {
        if (!carBrandRepository.existsById(id)) {
            throw new RuntimeException("Marca não encontrada com ID: " + id);
        }
        carBrandRepository.deleteById(id);
    }

    // Verificar se marca existe
    public boolean existsById(Long id) {
        return carBrandRepository.existsById(id);
    }

    // Verificar se marca existe por nome
    public boolean existsByName(String name) {
        return carBrandRepository.existsByName(name);
    }
}
