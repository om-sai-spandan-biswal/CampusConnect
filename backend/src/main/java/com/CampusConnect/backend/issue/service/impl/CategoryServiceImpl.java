package com.CampusConnect.backend.issue.service.impl;

import com.CampusConnect.backend.issue.dto.CategoryRequest;
import com.CampusConnect.backend.issue.dto.CategoryResponse;
import com.CampusConnect.backend.issue.entity.Category;
import com.CampusConnect.backend.issue.repository.CategoryRepository;
import com.CampusConnect.backend.issue.service.CategoryService;
import com.CampusConnect.backend.shared.exceptions.ResourceNotFoundException;
import java.util.List;
import org.springframework.stereotype.Service;

@Service
public class CategoryServiceImpl implements CategoryService {
    private final CategoryRepository repository;

    public CategoryServiceImpl(CategoryRepository repository) {
        this.repository = repository;
    }

    public List<CategoryResponse> findAll() {
        return repository.findAll().stream().map(this::toResponse).toList();
    }

    public CategoryResponse findById(Long id) {
        return toResponse(get(id));
    }

    public CategoryResponse create(CategoryRequest request) {
        return toResponse(repository.save(apply(new Category(), request)));
    }

    public CategoryResponse update(Long id, CategoryRequest request) {
        return toResponse(repository.save(apply(get(id), request)));
    }

    public void delete(Long id) {
        repository.delete(get(id));
    }

    private Category apply(Category category, CategoryRequest request) {
        category.setName(request.name());
        category.setDescription(request.description());
        category.setActive(request.active());
        return category;
    }

    private Category get(Long id) {
        return repository.findById(id).orElseThrow(() -> new ResourceNotFoundException("Category not found: " + id));
    }

    private CategoryResponse toResponse(Category c) {
        return new CategoryResponse(c.getId(), c.getName(), c.getDescription(), c.isActive());
    }
}
