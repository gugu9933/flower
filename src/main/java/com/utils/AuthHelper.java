package com.utils;

import javax.servlet.http.HttpServletRequest;

import com.entity.TokenEntity;
import com.service.TokenService;
import org.apache.commons.lang3.StringUtils;

public final class AuthHelper {
    private AuthHelper() {
    }

    public static Long resolveUserId(HttpServletRequest request, TokenService tokenService) {
        Object userIdObj = request.getSession().getAttribute("userId");
        if (userIdObj instanceof Long) {
            return (Long) userIdObj;
        }
        if (userIdObj instanceof Integer) {
            return ((Integer) userIdObj).longValue();
        }
        String token = resolveToken(request);
        if (StringUtils.isBlank(token)) {
            return null;
        }
        TokenEntity tokenEntity = tokenService.getTokenEntity(token);
        if (tokenEntity == null || tokenEntity.getUserid() == null) {
            return null;
        }
        request.getSession().setAttribute("userId", tokenEntity.getUserid());
        request.getSession().setAttribute("role", tokenEntity.getRole());
        request.getSession().setAttribute("tableName", tokenEntity.getTablename());
        request.getSession().setAttribute("username", tokenEntity.getUsername());
        return tokenEntity.getUserid();
    }

    public static String resolveToken(HttpServletRequest request) {
        String token = request.getHeader("Token");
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
        return StringUtils.trimToEmpty(token);
    }
}
