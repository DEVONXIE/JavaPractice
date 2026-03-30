package com.devon.service.impl;

import com.devon.mapper.DeptMapper;
import com.devon.mapper.EmpMapper;
import com.devon.pojo.Dept;
import com.devon.service.DeptService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;
import java.util.List;

@Service
public class DeptServiceImpl implements DeptService {
    @Autowired
    DeptMapper dm;

    @Autowired
    EmpMapper em;

    @Override
    public List<Dept> getAllDept() {
        return dm.getAllDept();
    }

    @Transactional(rollbackFor = Exception.class)
    @Override
    public void deleteById(Integer id) {
        dm.deleteById(id);
        em.deleteByDeptId(id);
    }

    @Override
    public void insertByName(Dept dept) {
        dept.setCreateTime(LocalDateTime.now());
        dept.setUpdateTime(LocalDateTime.now());
        dm.insertByName(dept);
    }

    @Override
    public Dept queryById(Integer id) {
        Dept dept = dm.queryById(id);
        return dept;
    }

    @Override
    public void update(Dept dept) {
        dept.setUpdateTime(LocalDateTime.now());
        dm.update(dept);
    }
}
