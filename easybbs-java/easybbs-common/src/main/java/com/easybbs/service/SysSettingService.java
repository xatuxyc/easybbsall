package com.easybbs.service;

import com.easybbs.entity.dto.SysSettingDto;
import com.easybbs.entity.po.SysSetting;
import com.easybbs.entity.query.SysSettingQuery;
import com.easybbs.entity.vo.PaginationResultVO;

import java.util.List;



public interface SysSettingService {

    
    List<SysSetting> findListByParam(SysSettingQuery param);

    
    Integer findCountByParam(SysSettingQuery param);

    
    PaginationResultVO<SysSetting> findListByPage(SysSettingQuery param);

    
    Integer add(SysSetting bean);

    
    Integer addBatch(List<SysSetting> listBean);

    
    Integer addOrUpdateBatch(List<SysSetting> listBean);

    
    SysSetting getSysSettingByCode(String code);


    
    Integer updateSysSettingByCode(SysSetting bean, String code);


    
    Integer deleteSysSettingByCode(String code);

    void saveSetting(SysSettingDto sysSettingDto);

    
    SysSettingDto refreshCache();
}