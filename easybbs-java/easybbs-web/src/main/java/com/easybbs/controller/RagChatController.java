package com.easybbs.controller;

import com.easybbs.annotation.GlobalInterceptor;
import com.easybbs.annotation.VerifyParam;
import com.easybbs.controller.base.BaseController;
import com.easybbs.entity.dto.AiAgentDto;
import com.easybbs.entity.vo.ResponseVO;
import com.easybbs.exception.BusinessException;
import com.easybbs.utils.AiAgentClient;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import jakarta.annotation.Resource;

@RestController
@RequestMapping("/ai")
public class RagChatController extends BaseController {

    @Resource
    private AiAgentClient aiAgentClient;

    @RequestMapping("/chat")
    @GlobalInterceptor(checkParams = true)
    public ResponseVO chat(@VerifyParam(required = true) String query,
                           @VerifyParam(required = true) String sessionId) {
        AiAgentDto.RagChatResponse response = aiAgentClient.ragChat(query, sessionId, 5);
        if (response == null) {
            throw new BusinessException("AI服务暂不可用");
        }
        return getSuccessResponseVO(response);
    }
}
