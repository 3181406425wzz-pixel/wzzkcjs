package com.smartshop.service.impl;

import com.github.pagehelper.PageHelper;
import com.github.pagehelper.PageInfo;
import com.smartshop.entity.Product;
import com.smartshop.mapper.ProductMapper;
import com.smartshop.service.ProductService;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.cache.annotation.CacheEvict;
import org.springframework.cache.annotation.CachePut;
import org.springframework.cache.annotation.Cacheable;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ProductServiceImpl implements ProductService {

    private static final Logger log = LoggerFactory.getLogger(ProductServiceImpl.class);

    @Autowired
    private ProductMapper productMapper;

    @Override
    @Cacheable(value = "productListAll")
    public List<Product> listAllWithCategory() {
        log.info("Cache MISS: productListAll, loading from MySQL");
        return productMapper.findAllWithCategory();
    }

    @Override
    @Cacheable(value = "product", key = "#id")
    public Product getById(Integer id) {
        log.info("Cache MISS: product id={}, loading from MySQL", id);
        return productMapper.findByIdWithCategory(id);
    }

    @Override
    public PageInfo<Product> search(Integer catId, String name, Double minPrice, Double maxPrice, int pageNum, int pageSize) {
        PageHelper.startPage(pageNum, pageSize);
        List<Product> products = productMapper.search(catId, name, minPrice, maxPrice);
        return new PageInfo<>(products);
    }

    @Override
    @CachePut(value = "product", key = "#result.id")
    public Product save(Product product) {
        String displayPrice = String.format("%.0f", product.getPrice());
        if (product.getDiscount() != null && product.getDiscount() < 1.0) {
            displayPrice = String.format("%.0f", product.getPrice() * product.getDiscount());
        }
        product.setDisplayPrice(displayPrice);
        productMapper.insert(product);
        log.info("Product saved, cache updated: id={}", product.getId());
        return product;
    }

    @Override
    @CachePut(value = "product", key = "#product.id")
    @CacheEvict(value = "productListAll", allEntries = true)
    public Product update(Product product) {
        String displayPrice = String.format("%.0f", product.getPrice());
        if (product.getDiscount() != null && product.getDiscount() < 1.0) {
            displayPrice = String.format("%.0f", product.getPrice() * product.getDiscount());
        }
        product.setDisplayPrice(displayPrice);
        productMapper.update(product);
        log.info("Product updated, cache refreshed: id={}", product.getId());
        return product;
    }

    @Override
    @CacheEvict(value = {"product", "productListAll"}, allEntries = true)
    public void delete(Integer id) {
        productMapper.deleteById(id);
        log.info("Product deleted, cache cleared: id={}", id);
    }
}
