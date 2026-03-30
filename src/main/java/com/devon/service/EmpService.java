package com.devon.service;

import com.devon.pojo.Emp;
import com.devon.pojo.PageBean;

import java.time.LocalDate;
import java.util.List;

/**
 * 员工管理
 */
public interface EmpService {

    PageBean getPage(Integer page, Integer pageSize, String name, Short gender,
                     LocalDate begin,
                     LocalDate end);

    void delete(List<Integer> ids);

    void save(Emp emp);

    Emp getById(Integer id);

    void update(Emp emp);

    Emp login(String username, String password);
}

