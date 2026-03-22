package com.hw.auth.api;

import com.hw.auth.api.factory.RemoteAuthClientServiceFallback;
import com.hw.common.core.web.entity.Response;
import com.hw.common.core.constants.ServerConstant;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.http.MediaType;
import org.springframework.util.MultiValueMap;
import org.springframework.web.bind.annotation.RequestHeader;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RequestParam;

import java.util.Map;

/**
 * @Description (认证远端服务)
 * @PackageName com.hw.auth.api
 * @Classname RemoteAuthClientService
 * @Author hewen
 * @Date 2023/3/17 11:39
 */
@FeignClient(name = ServerConstant.HW_AUTH, contextId = "remoteAuthClientService", fallbackFactory = RemoteAuthClientServiceFallback.class)
public interface RemoteAuthClientService {

    @RequestMapping(value = "/auth/smsCaptcha", method = RequestMethod.GET, produces = {MediaType.APPLICATION_JSON_VALUE})
    Response smsCaptcha(@RequestParam("loginName") String loginName, @RequestParam ("key") String key);

    @RequestMapping(value = "/auth/oauth/token", method = RequestMethod.POST, produces = {MediaType.APPLICATION_JSON_VALUE})
    Map<String, String> login(@RequestHeader MultiValueMap<String, String> headers, @RequestParam MultiValueMap<String, String> parameters);

    @RequestMapping(value = "/auth/signout", method = RequestMethod.DELETE, produces = {MediaType.APPLICATION_JSON_VALUE})
    Response logout(@RequestHeader MultiValueMap<String, String> headers);


}
