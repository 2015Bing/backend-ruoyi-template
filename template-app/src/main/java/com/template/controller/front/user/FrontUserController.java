package com.template.controller.front.user;

import com.template.cmd.user.UserRecordActionCmd;
import com.template.common.model.Result;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

/**
 * @Description user控制器
 * @Author Bing
 * @Date 2025/4/14 15:06
 */
@RequiredArgsConstructor
@RestController
@RequestMapping("/front/user")
public class FrontUserController {

    private final UserRecordActionCmd userRecordActionCmd;

    /**
     * 手机号验证码登录
     * @param mobile 手机号
     * @param code 验证码
     * @return
     */
    @GetMapping("login")
    public Result<String> login(@RequestParam("mobile") String mobile, @RequestParam("code")String code){
        String token = userRecordActionCmd.login(mobile,code);
        return Result.success("登录成功",token);
    }
}
