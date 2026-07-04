package com.smartshop.mapper;

import com.smartshop.entity.Review;
import org.apache.ibatis.annotations.*;

import java.util.List;

@Mapper
public interface ReviewMapper {

    @Select("SELECT id, product_id, username, rating, content, create_time FROM review WHERE product_id = #{productId} ORDER BY create_time DESC")
    @Results({
        @Result(property = "productId", column = "product_id"),
        @Result(property = "createTime", column = "create_time")
    })
    List<Review> findByProductId(Integer productId);

    @Select("SELECT r.id, r.product_id, r.username, r.rating, r.content, r.create_time, p.name AS productName FROM review r LEFT JOIN product p ON r.product_id = p.id ORDER BY r.create_time DESC")
    @Results({
        @Result(property = "productId", column = "product_id"),
        @Result(property = "createTime", column = "create_time"),
        @Result(property = "productName", column = "productName")
    })
    List<Review> findAll();

    @Insert("INSERT INTO review (product_id, username, rating, content, create_time) VALUES (#{productId}, #{username}, #{rating}, #{content}, NOW())")
    int insert(Review review);

    @Delete("DELETE FROM review WHERE id = #{id}")
    int deleteById(Integer id);

    @Select("SELECT COUNT(*) FROM review")
    int countAll();
}
