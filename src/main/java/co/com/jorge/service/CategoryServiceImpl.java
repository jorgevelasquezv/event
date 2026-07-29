package co.com.jorge.service;

import co.com.jorge.domain.Category;
import co.com.jorge.exceptions.ResourceNotFountException;
import co.com.jorge.repository.CategoryRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@RequiredArgsConstructor
public class CategoryServiceImpl implements ICategoryService{
    private final CategoryRepository categoryRepository;

    @Override
    @Transactional(readOnly = true)
    public List<Category> findAll() {
        return categoryRepository.findAll();
    }

    @Override
    @Transactional(readOnly = true)
    public Category findById(Long id) {
        return categoryRepository
                .findById(id)
                .orElseThrow(() -> new ResourceNotFountException("Category not found with id: " + id));
    }

    @Override
    @Transactional
    public Category save(Category category) {
        return categoryRepository.save(category);
    }

    @Override
    @Transactional
    public Category update(Category category) {
        return categoryRepository.findById(category.getId())
                .map(existingCategory -> categoryRepository.save(existingCategory.toBuilder()
                        .name(category.getName())
                        .description(category.getDescription())
                        .build()))
                .orElseThrow(() -> new ResourceNotFountException("Category not found with id: " + category.getId()));
    }

    @Override
    @Transactional
    public void deleteById(Long id) {
        categoryRepository.findById(id)
                .ifPresentOrElse(categoryRepository::delete, () -> {
                    throw new ResourceNotFountException("Category not found with id: " + id);
                });
    }
}
