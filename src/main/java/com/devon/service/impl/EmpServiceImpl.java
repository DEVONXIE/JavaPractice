package com.devon.service.impl;

import com.devon.mapper.EmpMapper;
import com.devon.pojo.Emp;
import com.devon.pojo.PageBean;
import com.devon.service.EmpService;
import com.github.pagehelper.Page;
import com.github.pagehelper.PageHelper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.List;

@Service
public class EmpServiceImpl implements EmpService {
    @Autowired
    private EmpMapper em;

    @Override
    public PageBean getPage(Integer page, Integer pageSize, String name, Short gender,
                            LocalDate begin,
                            LocalDate end) {
        PageHelper.startPage(page, pageSize);
        List<Emp> emps = em.list(name, gender, begin, end);
        Page<Emp> pages = (Page<Emp>) emps;
        return new PageBean(pages.getTotal(), pages.getResult());
    }


    @Override
    public void delete(List<Integer> ids) {
        em.delete(ids);
    }

    @Override
    public void save(Emp emp) {
        emp.setCreateTime(LocalDateTime.now());
        emp.setUpdateTime(LocalDateTime.now());
        em.save(emp);
    }

    @Override
    public Emp getById(Integer id) {
        Emp emp = em.getById(id);
        return emp;
    }

    @Override
    public void update(Emp emp) {
        emp.setUpdateTime(LocalDateTime.now());
        em.update(emp);
    }

    @Override
    public Emp login(String username, String password) {
        Emp emp = em.getByNameAndPassword(username, password);
        return emp;
    }
}
