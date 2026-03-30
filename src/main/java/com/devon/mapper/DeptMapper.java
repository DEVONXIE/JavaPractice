package com.devon.mapper;

import com.devon.anno.Log;
import com.devon.pojo.Dept;
import org.apache.ibatis.annotations.*;

import java.util.List;

/**
 * 部门管理
 */
@Mapper
public interface DeptMapper {
    @Select("select id, name, create_time, update_time from dept")
    public List<Dept> getAllDept();

    @Log
    @Delete("delete from dept where id = #{id}")
    void deleteById(Integer id);

    @Log
    @Insert("insert into dept(name, create_time, update_time) values (#{name}, #{createTime}, #{updateTime})")
    void insertByName(Dept dept);

    @Select("select id, name, create_time, update_time from dept where id = #{id}")
    Dept queryById(Integer id);

    @Log
    @Update("update dept set name=#{name},update_time=#{updateTime} where id=#{id}")
    void update(Dept dept);

}
