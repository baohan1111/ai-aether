package com.aether.core.exception;

import lombok.Getter;

/**
 * ai-Aether 业务自定义异常
 *
 * @author Antigravity
 */
@Getter
public class AetherBusinessException extends RuntimeException {

    private final String errorCode;

    public AetherBusinessException(String errorCode, String message) {
        super(message);
        this.errorCode = errorCode;
    }

    public AetherBusinessException(String message) {
        super(message);
        this.errorCode = "ERR_AETHER_GENERAL";
    }
}
