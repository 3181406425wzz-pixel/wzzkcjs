package com.smartshop.service;

import com.smartshop.entity.Category;

import java.util.List;

public interface CategoryService {

    List<Category> listAll();

    Category getById(Integer id);

    Category save(Category category);

    Category update(Category category);

    void delete(Integer id);
}
