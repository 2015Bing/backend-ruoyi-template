package net.jjjshop.generator.config;

import com.baomidou.mybatisplus.generator.config.PackageConfig;

public class CustomPackageConfig extends PackageConfig {

    private String vo = "";
    private String param = "";

    public String getVo() {
        return vo;
    }

    public CustomPackageConfig setVo(String vo) {
        this.vo = vo;
        return this;
    }

    public String getParam() {
        return param;
    }

    public CustomPackageConfig setParam(String param) {
        this.param = param;
        return this;
    }

}
