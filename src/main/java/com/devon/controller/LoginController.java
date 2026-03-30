package com.devon.controller;

import com.devon.pojo.Emp;
import com.devon.pojo.Result;
import com.devon.service.EmpService;
import com.devon.utils.myJWT;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import java.util.HashMap;
import java.util.Map;

@RestController
public class LoginController {
    @Autowired
    private EmpService es;

    @PostMapping("/login")
    public Result login(@RequestBody Emp e) {
        Emp emp = es.login(e.getUsername(), e.getPassword());
        if (emp != null) {
            Map<String, Object> claims = new HashMap<>();
            claims.put("id", emp.getId());
            claims.put("name", emp.getName());
            claims.put("username", emp.getUsername());

            String s = myJWT.JWTTest(claims);
            return Result.success(s);

        }
        return Result.error("用户名或密码错误");
    }
}
