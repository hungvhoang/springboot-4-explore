package com.example.spring_http.rest;

import com.example.spring_http.services.TestService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ResponseBody;

@Controller
@ResponseBody
public class TestController {

    private TestService testService;

    public TestController(TestService testService) {
        this.testService = testService;
    }


    @GetMapping("/")
    public String get() {
        return testService.get();
    }

    @GetMapping("/retry")
    public String retry() {
        return testService.fail();
    }

}
