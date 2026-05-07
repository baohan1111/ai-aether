<script setup lang="ts">
import { ref } from 'vue'

/**
 * Agent 实时监控组件
 * 展示当前活动的 AI 代理及其任务进度
 */
const agents = ref([
  { id: 1, name: '逻辑推理 Pro', type: 'Logic', status: 'Working', progress: 85, task: '正在分析重构建议...' },
  { id: 2, name: '极速代码生成', type: 'Code', status: 'Idle', progress: 100, task: '等待指令' },
  { id: 3, name: '视觉感知单元', type: 'Vision', status: 'Error', progress: 0, task: '摄像头连接中断' }
])
</script>

<template>
  <div class="agent-monitor-panel glass-panel">
    <h3>Agent 实时监控</h3>
    <div class="agent-list">
      <div v-for="agent in agents" :key="agent.id" class="agent-card">
        <div class="agent-info">
          <div class="status-indicator" :class="agent.status.toLowerCase()"></div>
          <span class="name">{{ agent.name }}</span>
          <span class="type">{{ agent.type }}</span>
        </div>
        <p class="current-task">{{ agent.task }}</p>
        <div class="progress-container">
          <div class="progress-bar" :style="{ width: agent.progress + '%' }"></div>
        </div>
      </div>
    </div>
  </div>
</template>

<style scoped>
.agent-monitor-panel {
  position: absolute;
  bottom: 40px;
  right: 40px;
  width: 320px;
  padding: 20px;
  z-index: 20;
}

h3 {
  font-size: 16px;
  margin-bottom: 16px;
  color: var(--accent-blue);
}

.agent-list {
  display: flex;
  flex-direction: column;
  gap: 16px;
}

.agent-card {
  padding-bottom: 12px;
  border-bottom: 1px solid rgba(255,255,255,0.05);
}

.agent-info {
  display: flex;
  align-items: center;
  gap: 8px;
  margin-bottom: 8px;
}

.status-indicator {
  width: 8px;
  height: 8px;
  border-radius: 50%;
}

.status-indicator.working { background: #10b981; box-shadow: 0 0 8px #10b981; }
.status-indicator.idle { background: #94a3b8; }
.status-indicator.error { background: #ef4444; box-shadow: 0 0 8px #ef4444; }

.name { font-size: 14px; font-weight: 600; }
.type { font-size: 10px; background: rgba(255,255,255,0.1); padding: 2px 6px; border-radius: 4px; }

.current-task {
  font-size: 12px;
  color: var(--text-secondary);
  margin-bottom: 8px;
}

.progress-container {
  height: 4px;
  background: rgba(255,255,255,0.1);
  border-radius: 2px;
}

.progress-bar {
  height: 100%;
  background: var(--accent-blue);
  transition: width 0.5s ease;
}
</style>
