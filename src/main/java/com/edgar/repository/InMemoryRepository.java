package com.edgar.repository;

import com.edgar.model.Identifiable;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

public class InMemoryRepository<T extends Identifiable> implements Repository<T> {

    private final List<T> entities;

    public InMemoryRepository() {
        this.entities = new ArrayList<>();
    }

    @Override
    public void save(T entity) {
        entities.add(entity);
    }

    @Override
    public Optional<T> findById(int id) {
        return entities.stream()
                .filter(entity -> entity.getId() == id)
                .findFirst();
    }

    @Override
    public List<T> findAll() {
        return new ArrayList<>(entities);
    }

    @Override
    public void delete(T entity) {
        entities.remove(entity);
    }
}