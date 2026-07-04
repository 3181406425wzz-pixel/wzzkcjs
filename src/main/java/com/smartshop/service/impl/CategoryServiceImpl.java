package com.smartshop.service.impl;

import com.smartshop.entity.Category;
import com.smartshop.mapper.CategoryMapper;
import com.smartshop.service.CategoryService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.cache.annotation.CacheEvict;
import org.springframework.cache.annotation.Cacheable;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class CategoryServiceImpl implements CategoryService {

    @Autowired
    private CategoryMapper categoryMapper;

    @Override
    @Cacheable(value = "categoryList")
    public List<Category> listAll() {
        return categoryMapper.findAll();
    }

    @Override
    public Category getById(Integer id) {
        return categoryMapper.findById(id);
    }

    @Override
    @CacheEvict(value = "categoryList", allEntries = true)
    public Category save(Category category) {
        categoryMapper.insert(category);
        return category;
    }

    @Override
    @CacheEvict(value = "categoryList", allEntries = true)
    public Category update(Category category) {
        categoryMapper.update(category);
        return category;
    }

    @Override
    @CacheEvict(value = "categoryList", allEntries = true)
    public void delete(Integer id) {
        categoryMapper.deleteById(id);
    }
}
