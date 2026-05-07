package com.aether.core.entity;

import com.baomidou.mybatisplus.annotation.*;
import lombok.Data;
import java.time.LocalDateTime;

/**
 * AI 代理 (Agent) 基础实体类
 * 
 * @author Antigravity
 * @since 2026-05-07
 */
@Data
@TableName("aether_agent")
public class AetherAgentEntity {

    /**
     * 主键 ID
     */
    @TableId(type = IdType.ASSIGN_ID)
    private Long id;

    /**
     * Agent 名称 (例如: 代码重构器, 资讯脱水机)
     */
    private String name;

    /**
     * Agent 类型: LOGIC (逻辑推理), CODE (代码生成), VISION (图像识别)
     */
    private String type;

    /**
     * 模型级别: PRO, LITE
     */
    private String modelLevel;

    /**
     * 状态: IDLE (空闲), WORKING (执行中), ERROR (异常)
     */
    private String status;

    /**
     * 配置参数 (JSON 格式)
     */
    private String configJson;

    /**
     * 创建时间
     */
    @TableField(fill = FieldFill.INSERT)
    private LocalDateTime createTime;

    /**
     * 更新时间
     */
    @TableField(fill = FieldFill.INSERT_UPDATE)
    private LocalDateTime updateTime;

    /**
     * 逻辑删除标识 (0: 正常, 1: 已删除)
     */
    @TableLogic
    private Integer isDeleted;
}
