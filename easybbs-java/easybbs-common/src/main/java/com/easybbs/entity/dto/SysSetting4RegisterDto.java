package com.easybbs.entity.dto;

import com.easybbs.annotation.VerifyParam;

public class SysSetting4RegisterDto {

    
    @VerifyParam(required = true)
    private String registerWelcomInfo;

    public String getRegisterWelcomInfo() {
        return registerWelcomInfo;
    }

    public void setRegisterWelcomInfo(String registerWelcomInfo) {
        this.registerWelcomInfo = registerWelcomInfo;
    }
}
