package com.interceptor;

import java.io.PrintWriter;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import org.apache.commons.lang3.StringUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Component;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.method.HandlerMethod;
import org.springframework.web.servlet.HandlerInterceptor;

import com.alibaba.fastjson.JSONObject;
import com.annotation.IgnoreAuth;
import com.entity.TokenEntity;
import com.service.TokenService;
import com.utils.R;

/**
 * 权限(Token)验证
 */
@Component
public class AuthorizationInterceptor implements HandlerInterceptor {

    public static final String LOGIN_TOKEN_KEY = "Token";

    @Autowired
    private TokenService tokenService;

    @Override
    public boolean preHandle(HttpServletRequest request, HttpServletResponse response, Object handler) throws Exception {
        response.setCharacterEncoding("UTF-8");
        response.setContentType("application/json; charset=UTF-8");
        response.setHeader("Access-Control-Allow-Methods", "POST, GET, OPTIONS, DELETE, PUT");
        response.setHeader("Access-Control-Max-Age", "3600");
        response.setHeader("Access-Control-Allow-Credentials", "true");
        response.setHeader("Access-Control-Allow-Headers", "x-requested-with,request-source,Token,token,Origin,imgType,Content-Type,cache-control,postman-token,Cookie,Accept,authorization,Authorization");
        response.setHeader("Access-Control-Allow-Origin", request.getHeader("Origin"));

        if (RequestMethod.OPTIONS.name().equals(request.getMethod())) {
            response.setStatus(HttpStatus.OK.value());
            return false;
        }

        String requestURI = request.getRequestURI();
        if (requestURI.endsWith(".html") || requestURI.endsWith(".css")
            || requestURI.endsWith(".js") || requestURI.endsWith(".jpg")
            || requestURI.endsWith(".png") || requestURI.endsWith(".ico")
            || requestURI.endsWith(".webp") || requestURI.endsWith(".gif")
            || requestURI.endsWith(".svg") || requestURI.endsWith(".woff")
            || requestURI.endsWith(".woff2") || requestURI.endsWith(".ttf")
            || requestURI.endsWith(".map")) {
            return true;
        }

        if (!(handler instanceof HandlerMethod)) {
            return true;
        }

        IgnoreAuth annotation = ((HandlerMethod) handler).getMethodAnnotation(IgnoreAuth.class);
        if (annotation != null) {
            return true;
        }

        String token = resolveToken(request);
        TokenEntity tokenEntity = null;
        if (StringUtils.isNotBlank(token)) {
            tokenEntity = tokenService.getTokenEntity(token);
        }

        if (tokenEntity != null) {
            request.getSession().setAttribute("userId", tokenEntity.getUserid());
            request.getSession().setAttribute("role", tokenEntity.getRole());
            request.getSession().setAttribute("tableName", tokenEntity.getTablename());
            request.getSession().setAttribute("username", tokenEntity.getUsername());
            return true;
        }

        try (PrintWriter writer = response.getWriter()) {
            writer.print(JSONObject.toJSONString(R.error(401, "请先登录")));
        }
        return false;
    }

    private String resolveToken(HttpServletRequest request) {
        String token = request.getHeader(LOGIN_TOKEN_KEY);
        if (StringUtils.isBlank(token)) {
            token = request.getHeader("token");
        }
        if (StringUtils.isBlank(token)) {
            String authorization = request.getHeader("Authorization");
            if (StringUtils.isBlank(authorization)) {
                authorization = request.getHeader("authorization");
            }
            if (StringUtils.isNotBlank(authorization)) {
                if (authorization.toLowerCase().startsWith("bearer ")) {
                    token = authorization.substring(7).trim();
                } else {
                    token = authorization.trim();
                }
            }
        }
        return token;
    }
}
