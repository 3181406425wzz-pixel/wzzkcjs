package com.smartshop.mapper;

import com.smartshop.entity.Role;
import com.smartshop.entity.User;
import org.apache.ibatis.annotations.*;

import java.util.List;

@Mapper
public interface UserMapper {

    @Select("SELECT id, username, password, active, email, phone FROM t_user WHERE username = #{username}")
    User findByUsername(String username);

    @Select("SELECT id, username, password, active, email, phone FROM t_user ORDER BY id")
    List<User> findAll();

    @Select("SELECT id, username, password, active, email, phone FROM t_user WHERE id = #{id}")
    User findById(Integer id);

    @Insert("INSERT INTO t_user (username, password, active, email, phone) VALUES (#{username}, #{password}, 1, #{email}, #{phone})")
    @Options(useGeneratedKeys = true, keyProperty = "id")
    int insert(User user);

    @Insert("INSERT INTO t_user_role (user_id, role_id) VALUES (#{userId}, 2)")
    int insertUserRole(Integer userId);

    @Update("UPDATE t_user SET active = #{active} WHERE id = #{id}")
    int updateActive(@Param("id") Integer id, @Param("active") Integer active);

    @Delete("DELETE FROM t_user_role WHERE user_id = #{id}")
    int deleteRoles(Integer id);

    @Delete("DELETE FROM t_user WHERE id = #{id}")
    int deleteById(Integer id);

    @Select("SELECT r.id, r.role FROM t_role r INNER JOIN t_user_role ur ON r.id = ur.role_id WHERE ur.user_id = #{userId}")
    List<Role> findRolesByUserId(Integer userId);

    @Select("SELECT COUNT(*) FROM t_user WHERE active = 1")
    int countActiveUsers();
}
