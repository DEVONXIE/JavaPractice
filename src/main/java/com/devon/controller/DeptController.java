package com.devon.controller;

import com.devon.pojo.Dept;
import com.devon.pojo.Result;
import com.devon.service.DeptService;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

/**
 * 部门管理Controller
 */
@Slf4j
@RestController
@RequestMapping("/depts")
public class DeptController {
    @Autowired
    DeptService ds;

    @GetMapping
    public Result list() {

        log.info("查询部门全部数据");
        List<Dept> allDept = ds.getAllDept();
        return Result.success(allDept);
    }

    @DeleteMapping("/{id}")
    public Result deletById(@PathVariable Integer id) {
        log.info("根据ID删除单条部门信息");
        ds.deleteById(id);
        return Result.success();
    }

    @PostMapping
    public Result insertByName(@RequestBody Dept dept) {
        log.info("根据名字插入部门信息");
        ds.insertByName(dept);
        return Result.success();
    }

    @GetMapping("/{id}")
    public Result queryById(@PathVariable Integer id) {
        log.info("根据ID查询部门信息");
        Dept dept = ds.queryById(id);
        return Result.success(dept);
    }

    @PutMapping
    public Result update(@RequestBody Dept dept) {
        log.info("修改部门信息");
        ds.update(dept);
        return Result.success();
    }
}
