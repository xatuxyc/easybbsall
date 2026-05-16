package com.easybbs.service;

import com.easybbs.entity.dto.SessionWebUserDto;
import com.easybbs.entity.enums.UserIntegralOperTypeEnum;
import com.easybbs.entity.po.UserInfo;
import com.easybbs.entity.query.UserInfoQuery;
import com.easybbs.entity.vo.PaginationResultVO;
import org.springframework.web.multipart.MultipartFile;

import java.util.List;



public interface UserInfoService {

    
    List<UserInfo> findListByParam(UserInfoQuery param);

    
    Integer findCountByParam(UserInfoQuery param);

    
    PaginationResultVO<UserInfo> findListByPage(UserInfoQuery param);

    
    Integer add(UserInfo bean);

    
    Integer addBatch(List<UserInfo> listBean);

    
    Integer addOrUpdateBatch(List<UserInfo> listBean);

    
    UserInfo getUserInfoByUserId(String userId);


    
    Integer updateUserInfoByUserId(UserInfo bean, String userId);


    
    Integer deleteUserInfoByUserId(String userId);


    
    UserInfo getUserInfoByEmail(String email);


    
    Integer updateUserInfoByEmail(UserInfo bean, String email);


    
    Integer deleteUserInfoByEmail(String email);


    
    UserInfo getUserInfoByNickName(String nickName);


    
    Integer updateUserInfoByNickName(UserInfo bean, String nickName);


    
    Integer deleteUserInfoByNickName(String nickName);

    SessionWebUserDto login(String email, String password, String ip);

    void register(String email, String nickName, String password, String emailCode);

    void resetPwd(String email, String password, String emailCode);

    void updateUserIntegral(String userId, UserIntegralOperTypeEnum operTypeEnum, Integer changeType, Integer integral);

    void updateUserInfo(UserInfo userInfo, MultipartFile avatar);

    void updateUserStatus(Integer status, String userId);

    void sendMessage(String userId, String message, Integer integral);
}