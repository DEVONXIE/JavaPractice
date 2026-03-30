package com.devon.controller;

import com.devon.pojo.Emp;
import com.devon.pojo.PageBean;
import com.devon.pojo.Result;
import com.devon.service.EmpService;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDate;
import java.util.List;

/**
 * 员工管理Controller
 */
@Slf4j
@RestController
@RequestMapping("/emps")
public class EmpController {
    @Autowired
    private EmpService es;

    @GetMapping
    public Result getPage(@RequestParam(defaultValue = "1") Integer page,
                          @RequestParam(defaultValue = "10") Integer pageSize,
                          String name, Short gender,
                          @DateTimeFormat(pattern = ("yyyy-MM-dd")) LocalDate begin,
                          @DateTimeFormat(pattern = ("yyyy-MM-dd")) LocalDate end) {
        PageBean pageBean = es.getPage(page, pageSize, name, gender, begin, end);
        return Result.success(pageBean);
    }

    @DeleteMapping("/{ids}")
    public Result delete(@PathVariable List<Integer> ids) {
        es.delete(ids);
        return Result.success();

    }


    @PostMapping
    public Result save(@RequestBody Emp emp) {
        es.save(emp);
        return Result.success();
    }

    @GetMapping("/{id}")
    public Result getById(@PathVariable Integer id) {
        Emp emp = es.getById(id);
        return Result.success(emp);
    }

    @PutMapping
    public Result update(@RequestBody Emp emp) {
        log.info("{}", emp);
        es.update(emp);
        return Result.success();
    }
}
