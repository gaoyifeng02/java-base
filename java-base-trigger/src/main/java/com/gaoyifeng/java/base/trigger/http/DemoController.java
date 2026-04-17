package com.gaoyifeng.java.base.trigger.http;

import com.gaoyifeng.java.base.types.common.Result;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping
public class DemoController {

    @GetMapping("/test")
    public Result<String> test() {
        return Result.success("Hello");
    }

}
