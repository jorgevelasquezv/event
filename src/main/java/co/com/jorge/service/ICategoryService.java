package co.com.jorge.service;

import co.com.jorge.domain.Category;

import java.util.List;

public interface ICategoryService {
    List<Category> findAll();
    Category findById(Long id);
    Category save(Category category);
    Category update(Category category);
    void deleteById(Long id);
}
