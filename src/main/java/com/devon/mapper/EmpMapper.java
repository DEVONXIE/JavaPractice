package com.devon.mapper;

import com.devon.anno.Log;
import com.devon.pojo.Emp;
import org.apache.ibatis.annotations.Mapper;

import java.time.LocalDate;
import java.util.List;

/**
 * 员工管理
 */
@Mapper
public interface EmpMapper {
//    @Select("select id, username, password, name, gender, image, job, entrydate, dept_id, create_time, update_time from emp limit #{page},#{pageSize}")
//    List<Emp> getPage(Integer page, Integer pageSize);
//
//    @Select("select count(*) from emp")
//    Integer getCount();

//    @Select("select id, username, password, name, gender, image, job, entrydate, dept_id, create_time, update_time from emp")
//    List<Emp> list();

    public List<Emp> list(String name, Short gender, LocalDate begin, LocalDate end);

    @Log
    void delete(List<Integer> ids);

    @Log
    void save(Emp emp);

    Emp getById(Integer id);

    @Log
    void update(Emp emp);

    Emp getByNameAndPassword(String username, String password);
    
    @Log
    void deleteByDeptId(Integer id);
}
