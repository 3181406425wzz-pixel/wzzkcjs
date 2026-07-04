package com.smartshop.mapper;

import com.smartshop.entity.Category;
import org.apache.ibatis.annotations.*;

import java.util.List;

@Mapper
public interface CategoryMapper {

    @Select("SELECT c.id, c.code, c.name, c.descp, (SELECT COUNT(*) FROM product p WHERE p.cat_id = c.id) AS product_count FROM category c ORDER BY c.id")
    List<Category> findAll();

    @Select("SELECT id, code, name, descp FROM category WHERE id = #{id}")
    Category findById(Integer id);

    @Insert("INSERT INTO category(code, name, descp) VALUES(#{code}, #{name}, #{descp})")
    @Options(useGeneratedKeys = true, keyProperty = "id")
    int insert(Category category);

    @Update("UPDATE category SET code = #{code}, name = #{name}, descp = #{descp} WHERE id = #{id}")
    int update(Category category);

    @Delete("DELETE FROM category WHERE id = #{id}")
    int deleteById(Integer id);
}
