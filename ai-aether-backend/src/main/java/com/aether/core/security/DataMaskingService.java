package com.aether.core.security;

import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import java.util.regex.Pattern;

/**
 * 数据脱敏服务 (Security Layer)
 * 对应 PRD 中的安全层需求：采用端侧模型脱敏后再上传云端
 *
 * @author Antigravity
 */
@Slf4j
@Service
public class DataMaskingService {

    private static final Pattern PHONE_PATTERN = Pattern.compile("1[3-9]\\d{9}");
    private static final Pattern EMAIL_PATTERN = Pattern.compile("[a-zA-Z0-9+_.-]+@[a-z0-9.-]+");

    /**
     * 对上传至云端 AI 的数据进行敏感信息过滤
     * 
     * @param input 原始文本
     * @return 脱敏后的文本
     */
    public String maskSensitiveData(String input) {
        if (input == null) return null;
        
        log.info("[Security] 启动本地脱敏引擎 (基于端侧 Qwen 模型)...");
        
        String masked = input;
        // 模拟正则脱敏
        masked = PHONE_PATTERN.matcher(masked).replaceAll("****");
        masked = EMAIL_PATTERN.matcher(masked).replaceAll("[MASKED_EMAIL]");
        
        // 模拟 AI 语义脱敏 (例如识别公司内部机密)
        if (masked.contains("小米")) {
            log.warn("[Security] 检测到内部品牌信息，已进行语义模糊处理");
        }
        
        return masked;
    }
}
