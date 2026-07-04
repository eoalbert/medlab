package com.edgar.repository;

import com.edgar.model.Identifiable;

import java.util.List;
import java.util.Optional;

public interface Repository<T extends Identifiable> {

    void save(T entity);

    Optional<T> findById(int id);

    List<T> findAll();

    void delete(T entity);

    default boolean existsById(int id) {
        return findById(id).isPresent();
    }
}