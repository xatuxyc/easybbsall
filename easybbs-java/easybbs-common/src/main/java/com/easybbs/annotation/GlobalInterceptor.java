package com.easybbs.annotation;

import com.easybbs.entity.enums.UserOperFrequencyTypeEnum;
import org.springframework.web.bind.annotation.Mapping;

import java.lang.annotation.*;

@Target({ElementType.METHOD, ElementType.TYPE})
@Retention(RetentionPolicy.RUNTIME)
@Documented
@Mapping
public @interface GlobalInterceptor {
    
    boolean checkLogin() default false;

    
    boolean checkParams() default false;

    
    UserOperFrequencyTypeEnum frequencyType() default UserOperFrequencyTypeEnum.NO_CHECK;
}
