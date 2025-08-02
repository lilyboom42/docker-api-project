package org.example.dogapi.service;

import org.example.dogapi.model.Dog;
import org.example.dogapi.repository.DogRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class DogService {

    private final DogRepository dogRepository;

    public DogService(DogRepository dogRepository) {
        this.dogRepository = dogRepository;
    }

    public List<Dog> getAll() {
        return dogRepository.findAll();
    }

    public Optional<Dog> getById(Long id) {
        return dogRepository.findById(id);
    }

    public Dog create(Dog dog) {
        return dogRepository.save(dog);
    }

    public Optional<Dog> update(Long id, Dog dog) {
        return dogRepository.findById(id)
                .map(existingDog -> {
                    existingDog.setName(dog.getName());
                    existingDog.setBreed(dog.getBreed());
                    existingDog.setAge(dog.getAge());
                    return dogRepository.save(existingDog);
                });
    }

    public void delete(Long id) {
        dogRepository.deleteById(id);
    }
}
