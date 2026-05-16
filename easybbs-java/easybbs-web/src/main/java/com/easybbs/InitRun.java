package com.easybbs;

import com.easybbs.entity.config.AppConfig;
import com.easybbs.entity.constants.Constants;
import com.easybbs.service.SysSettingService;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.boot.ApplicationArguments;
import org.springframework.boot.ApplicationRunner;
import org.springframework.boot.web.embedded.tomcat.TomcatServletWebServerFactory;
import org.springframework.boot.web.server.WebServerFactoryCustomizer;
import org.springframework.stereotype.Component;

import jakarta.annotation.Resource;
import java.io.File;

@Component
public class InitRun implements ApplicationRunner, WebServerFactoryCustomizer<TomcatServletWebServerFactory> {
    private static final Logger logger = LoggerFactory.getLogger(InitRun.class);

    @Resource
    private AppConfig appConfig;

    @Resource
    private SysSettingService sysSettingService;


    @Override
    public void run(ApplicationArguments args) throws Exception {
        File projectFile = new File(appConfig.getProjectFolder());
        if (!projectFile.exists()) {
            logger.info("配置文件中项目路径" + appConfig.getProjectFolder() + "不存在");
            return;
        }
        String avatarFolderName = Constants.FILE_FOLDER_FILE + Constants.FILE_FOLDER_AVATAR_NAME;

        File avatarFolder = new File(appConfig.getProjectFolder() + avatarFolderName);
        if (!avatarFolder.exists()) {
            avatarFolder.mkdirs();
        }

        File avatarFile = new File(appConfig.getProjectFolder() + avatarFolderName + Constants.AVATAR_DEFUALT);
        if (!avatarFile.exists()) {
            logger.info("文件目录下默认图片未设置,项目中默认头像将无法显示，请放置图片" + avatarFile.getAbsolutePath());
        }

        sysSettingService.refreshCache();
        logger.info("服务启动成功，开始愉快的开发吧");
    }

    @Override
    public void customize(TomcatServletWebServerFactory factory) {
        factory.addConnectorCustomizers(connector -> {
            connector.setProperty("connectionTimeout", "600000");
            connector.setProperty("keepAliveTimeout", "600000");
            connector.setProperty("maxKeepAliveRequests", "100");
        });
    }
}
