package com.smartshop.mapper;

import com.smartshop.entity.Order;
import com.smartshop.entity.OrderItem;
import org.apache.ibatis.annotations.*;

import java.util.List;

@Mapper
public interface OrderMapper {

    @Insert("INSERT INTO t_order (user_id, total_amount, status, receiver_name, receiver_phone, receiver_address, create_time) VALUES (#{userId}, #{totalAmount}, #{status}, #{receiverName}, #{receiverPhone}, #{receiverAddress}, NOW())")
    @Options(useGeneratedKeys = true, keyProperty = "id")
    int insertOrder(Order order);

    @Insert("INSERT INTO t_order_item (order_id, product_id, product_name, product_photo, price, quantity, create_time) VALUES (#{orderId}, #{productId}, #{productName}, #{productPhoto}, #{price}, #{quantity}, NOW())")
    int insertOrderItem(OrderItem item);

    @Select("SELECT id, user_id, total_amount, status, receiver_name, receiver_phone, receiver_address, create_time, return_reason, return_reply FROM t_order WHERE user_id = #{userId} ORDER BY create_time DESC")
    @Results({
        @Result(property = "userId", column = "user_id"),
        @Result(property = "totalAmount", column = "total_amount"),
        @Result(property = "receiverName", column = "receiver_name"),
        @Result(property = "receiverPhone", column = "receiver_phone"),
        @Result(property = "receiverAddress", column = "receiver_address"),
        @Result(property = "createTime", column = "create_time"),
        @Result(property = "returnReason", column = "return_reason"),
        @Result(property = "returnReply", column = "return_reply")
    })
    List<Order> findByUserId(Integer userId);

    @Select("SELECT id, user_id, total_amount, status, receiver_name, receiver_phone, receiver_address, create_time, return_reason, return_reply FROM t_order ORDER BY create_time DESC")
    @Results({
        @Result(property = "userId", column = "user_id"),
        @Result(property = "totalAmount", column = "total_amount"),
        @Result(property = "receiverName", column = "receiver_name"),
        @Result(property = "receiverPhone", column = "receiver_phone"),
        @Result(property = "receiverAddress", column = "receiver_address"),
        @Result(property = "createTime", column = "create_time"),
        @Result(property = "returnReason", column = "return_reason"),
        @Result(property = "returnReply", column = "return_reply")
    })
    List<Order> findAll();

    @Select("SELECT id, order_id, product_id, product_name, product_photo, price, quantity, create_time FROM t_order_item WHERE order_id = #{orderId}")
    @Results({
        @Result(property = "orderId", column = "order_id"),
        @Result(property = "productId", column = "product_id"),
        @Result(property = "productName", column = "product_name"),
        @Result(property = "productPhoto", column = "product_photo"),
        @Result(property = "createTime", column = "create_time")
    })
    List<OrderItem> findItemsByOrderId(Integer orderId);

    @Select("SELECT id, user_id, total_amount, status, receiver_name, receiver_phone, receiver_address, create_time, return_reason, return_reply FROM t_order WHERE id = #{id}")
    @Results({
        @Result(property = "userId", column = "user_id"),
        @Result(property = "totalAmount", column = "total_amount"),
        @Result(property = "receiverName", column = "receiver_name"),
        @Result(property = "receiverPhone", column = "receiver_phone"),
        @Result(property = "receiverAddress", column = "receiver_address"),
        @Result(property = "createTime", column = "create_time"),
        @Result(property = "returnReason", column = "return_reason"),
        @Result(property = "returnReply", column = "return_reply")
    })
    Order findById(Integer id);

    @Update("UPDATE t_order SET status = #{status} WHERE id = #{id}")
    int updateStatus(@Param("id") Integer id, @Param("status") String status);

    @Update("UPDATE t_order SET return_reason = #{reason} WHERE id = #{id}")
    int updateReturnReason(@Param("id") Integer id, @Param("reason") String reason);

    @Update("UPDATE t_order SET return_reply = #{reply} WHERE id = #{id}")
    int updateReturnReply(@Param("id") Integer id, @Param("reply") String reply);

    @Select("SELECT COUNT(*) FROM t_order")
    int countAll();

    @Select("SELECT COUNT(*) FROM t_order WHERE status = '已下单'")
    int countPending();

    @Select("SELECT * FROM t_order ORDER BY create_time DESC LIMIT 5")
    @Results({
        @Result(property = "userId", column = "user_id"),
        @Result(property = "totalAmount", column = "total_amount"),
        @Result(property = "receiverName", column = "receiver_name"),
        @Result(property = "receiverPhone", column = "receiver_phone"),
        @Result(property = "receiverAddress", column = "receiver_address"),
        @Result(property = "createTime", column = "create_time"),
        @Result(property = "returnReason", column = "return_reason"),
        @Result(property = "returnReply", column = "return_reply")
    })
    List<Order> findRecent5();
}