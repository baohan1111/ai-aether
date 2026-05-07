package com.aether.core.service;

import com.aether.core.entity.AetherAgentEntity;
import java.util.List;
import java.util.Map;

/**
 * Agent 编排核心服务接口
 * 负责调度不同维度的 AI 代理完成复杂工作流
 *
 * @author Antigravity
 */
public interface AgentOrchestratorService {

    /**
     * 初始化并执行工作流
     * 
     * @param workflowId 工作流唯一标识
     * @param inputData 输入参数
     * @return 执行结果
     */
    Map<String, Object> executeWorkflow(String workflowId, Map<String, Object> inputData);

    /**
     * 获取当前活动的 Agent 列表及其状态
     * 用于 3D 监控面板展示
     * 
     * @return Agent 列表
     */
    List<AetherAgentEntity> getActiveAgents();

    /**
     * 动态调整 Agent 配置
     * 
     * @param agentId Agent ID
     * @param newConfig 新配置
     * @return 是否成功
     */
    boolean reconfigureAgent(Long agentId, String newConfig);
}
