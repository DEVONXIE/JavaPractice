package com.devon.service;

import com.devon.pojo.Dept;

import java.util.List;

/**
 * 部门管理
 */
public interface DeptService {
    public List<Dept> getAllDept();

    void deleteById(Integer id);

    void insertByName(Dept dept);

    Dept queryById(Integer id);

    void update(Dept dept);
}
