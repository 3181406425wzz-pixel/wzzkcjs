package com.smartshop.service;

import com.github.pagehelper.PageInfo;
import com.smartshop.entity.Product;

import java.util.List;

public interface ProductService {

    List<Product> listAllWithCategory();

    Product getById(Integer id);

    PageInfo<Product> search(Integer catId, String name, Double minPrice, Double maxPrice, int pageNum, int pageSize);

    Product save(Product product);

    Product update(Product product);

    void delete(Integer id);
}
