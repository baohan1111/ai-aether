<script setup lang="ts">
import { ref } from 'vue'

/**
 * 灵火编排设计器 (Aether Flow Designer)
 * 模拟可视化节点式工作流引擎
 * 用户可以像拼图一样编排多个 AI Agent
 */
interface WorkflowNode {
  id: string
  label: string
  type: 'trigger' | 'action' | 'condition'
  position: { x: number, y: number }
  status: 'idle' | 'executing' | 'completed'
}

const nodes = ref<WorkflowNode[]>([
  { id: '1', label: 'GitHub 代码变更触发', type: 'trigger', position: { x: 50, y: 100 }, status: 'completed' },
  { id: '2', label: 'ai-Pro 逻辑重构建议', type: 'action', position: { x: 300, y: 100 }, status: 'executing' },
  { id: '3', label: '代码缺陷判定?', type: 'condition', position: { x: 550, y: 100 }, status: 'idle' },
  { id: '4', label: '自动提交 Pull Request', type: 'action', position: { x: 800, y: 50 }, status: 'idle' },
  { id: '5', label: '启动 Debug Agent', type: 'action', position: { x: 800, y: 150 }, status: 'idle' }
])

const lines = [
  { from: '1', to: '2' },
  { from: '2', to: '3' },
  { from: '3', to: '4' },
  { from: '3', to: '5' }
]
</script>

<template>
  <div class="flow-designer glass-panel">
    <div class="toolbar">
      <el-button type="primary" plain size="small">保存工作流</el-button>
      <el-button type="success" plain size="small">立即发布</el-button>
    </div>
    
    <div class="canvas">
      <!-- 渲染连线 (简易模拟) -->
      <svg class="connections">
        <line v-for="(line, idx) in lines" :key="idx"
              x1="0" y1="0" x2="0" y2="0" 
              stroke="rgba(56, 189, 248, 0.3)" stroke-width="2" />
      </svg>

      <!-- 渲染节点 -->
      <div v-for="node in nodes" :key="node.id" 
           class="node glass-panel" 
           :class="[node.type, node.status]"
           :style="{ left: node.position.x + 'px', top: node.position.y + 'px' }">
        <div class="node-header">
          <span class="dot"></span>
          {{ node.label }}
        </div>
        <div class="node-status" v-if="node.status === 'executing'">
          <el-icon class="is-loading"><Loading /></el-icon> 正在运行...
        </div>
      </div>
    </div>
  </div>
</template>

<style scoped>
.flow-designer {
  width: 100%;
  height: 100%;
  position: relative;
  overflow: hidden;
  background: rgba(15, 23, 42, 0.4);
}

.toolbar {
  padding: 12px 20px;
  border-bottom: 1px solid var(--glass-border);
  display: flex;
  gap: 12px;
}

.canvas {
  width: 2000px;
  height: 2000px;
  position: relative;
}

.node {
  position: absolute;
  width: 180px;
  padding: 12px;
  cursor: grab;
  z-index: 5;
}

.node-header {
  font-size: 13px;
  font-weight: 600;
  display: flex;
  align-items: center;
  gap: 8px;
}

.dot {
  width: 6px;
  height: 6px;
  border-radius: 50%;
  background: var(--accent-blue);
}

.node.trigger .dot { background: #10b981; }
.node.condition .dot { background: #f59e0b; }

.node.executing {
  border-color: var(--accent-blue);
  box-shadow: 0 0 15px rgba(56, 189, 248, 0.4);
}

.node-status {
  font-size: 11px;
  color: var(--accent-blue);
  margin-top: 8px;
}

.connections {
  position: absolute;
  top: 0;
  left: 0;
  width: 100%;
  height: 100%;
  pointer-events: none;
}
</style>
