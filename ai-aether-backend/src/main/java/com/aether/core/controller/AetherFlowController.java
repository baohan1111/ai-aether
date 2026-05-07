package com.aether.core.controller;

import com.aether.core.entity.AetherAgentEntity;
import com.aether.core.service.AgentOrchestratorService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;
import java.util.List;
import java.util.Map;

/**
 * Aether Flow 编排引擎控制器
 * 提供 Agent 调度、状态监控等 Restful 接口
 *
 * @author Antigravity
 */
@RestController
@RequestMapping("/api/v1/aether/flow")
@RequiredArgsConstructor
public class AetherFlowController {

    private final AgentOrchestratorService orchestratorService;

    /**
     * 触发自动化工作流
     * 
     * @param request 请求参数
     * @return 执行结果
     */
    @PostMapping("/execute")
    public Map<String, Object> execute(@RequestBody Map<String, Object> request) {
        String workflowId = (String) request.get("workflowId");
        return orchestratorService.executeWorkflow(workflowId, request);
    }

    /**
     * 获取正在运行的 Agent 监控数据
     * 
     * @return Agent 列表
     */
    @GetMapping("/monitor")
    public List<AetherAgentEntity> getMonitorData() {
        return orchestratorService.getActiveAgents();
    }

    /**
     * 更新 Agent 配置
     * 
     * @param id Agent ID
     * @param config 配置 JSON
     * @return 操作状态
     */
    @PutMapping("/agent/{id}/config")
    public String updateConfig(@PathVariable Long id, @RequestBody String config) {
        boolean success = orchestratorService.reconfigureAgent(id, config);
        return success ? "更新成功" : "更新失败";
    }
}
