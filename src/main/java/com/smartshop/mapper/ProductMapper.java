package com.smartshop.mapper;

import com.smartshop.entity.Product;
import org.apache.ibatis.annotations.*;

import java.util.List;

@Mapper
public interface ProductMapper {

    @Select("SELECT p.*, c.name AS cat_name FROM product p LEFT JOIN category c ON p.cat_id = c.id ORDER BY p.id")
    List<Product> findAllWithCategory();

    @Select("SELECT p.*, c.name AS cat_name FROM product p LEFT JOIN category c ON p.cat_id = c.id WHERE p.id = #{id}")
    Product findByIdWithCategory(Integer id);

    @Select("<script>" +
            "SELECT p.*, c.name AS cat_name FROM product p LEFT JOIN category c ON p.cat_id = c.id" +
            "<where>" +
            "<if test='catId != null'> AND p.cat_id = #{catId}</if>" +
            "<if test='name != null and name != \"\"'> AND (p.name LIKE CONCAT('%', #{name}, '%') OR p.keywords LIKE CONCAT('%', #{name}, '%') OR p.descp LIKE CONCAT('%', #{name}, '%') OR p.specs LIKE CONCAT('%', #{name}, '%'))</if>" +
            "<if test='minPrice != null'> AND p.price &gt;= #{minPrice}</if>" +
            "<if test='maxPrice != null'> AND p.price &lt;= #{maxPrice}</if>" +
            "</where>" +
            "ORDER BY p.id" +
            "</script>")
    List<Product> search(@Param("catId") Integer catId,
                         @Param("name") String name,
                         @Param("minPrice") Double minPrice,
                         @Param("maxPrice") Double maxPrice);

    @Insert("INSERT INTO product(code, name, photo_url, price, descp, release_date, cat_id, specs, discount, display_price, is_hot, is_new, keywords) " +
            "VALUES(#{code}, #{name}, #{photoUrl}, #{price}, #{descp}, #{releaseDate}, #{catId}, #{specs}, #{discount}, #{displayPrice}, #{isHot}, #{isNew}, #{keywords})")
    @Options(useGeneratedKeys = true, keyProperty = "id")
    int insert(Product product);

    @Update("UPDATE product SET code = #{code}, name = #{name}, photo_url = #{photoUrl}, price = #{price}, " +
            "descp = #{descp}, release_date = #{releaseDate}, cat_id = #{catId}, specs = #{specs}, " +
            "discount = #{discount}, display_price = #{displayPrice}, is_hot = #{isHot}, is_new = #{isNew}, keywords = #{keywords} WHERE id = #{id}")
    int update(Product product);

    @Delete("DELETE FROM product WHERE id = #{id}")
    int deleteById(Integer id);
}
