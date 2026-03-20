package com.cyz.controller.user;


import com.cyz.pojo.Result;
import com.cyz.utils.ThreadLocalUtils;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.extern.slf4j.Slf4j;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.Map;

@Slf4j
@RestController
@RequestMapping("/user/article")
@Tag(name = "文章模块", description = "文章相关操作")
public class ArticleController {


    @Operation(
            summary = "查找文章列表"
    )
    @GetMapping("/list")
    public Result<String> list(){
        /*System.out.println( "我的id是"+TheadLocalUtils.get().toString());*/
        Map<String,Object> map = ThreadLocalUtils.get();
        String username = map.get("username").toString();
        Long id = Long.valueOf(map.get("id").toString());
        System.out.println("用户名是"+username+"id是"+id);
        return Result.success("文章列表");

    }

}
