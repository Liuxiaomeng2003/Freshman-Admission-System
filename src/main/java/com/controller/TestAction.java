package com.controller;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;

@Controller  // 关键注解：声明这是一个控制器
public class TestAction {
    @GetMapping("/test")
    public String test() {
        return "test"; // 对应 templates/test.html
    }
}