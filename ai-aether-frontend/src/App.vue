<script setup lang="ts">
import { ref, onMounted } from 'vue'
import SpatialInterface from './components/SpatialInterface.vue'
import AgentMonitor from './components/AgentMonitor.vue'

/**
 * ai-Aether 主入口组件
 * 采用 3D 沉浸式布局，集成星云交互与 Agent 实时监控
 */
const activeTab = ref('nebula')
</script>

<template>
  <div class="aether-container">
    <!-- 空间站背景 -->
    <div class="spatial-background">
      <div v-for="i in 50" :key="i" class="star" 
           :style="{ left: Math.random() * 100 + '%', top: Math.random() * 100 + '%', width: Math.random() * 3 + 'px', height: Math.random() * 3 + 'px', animationDelay: Math.random() * 5 + 's' }">
      </div>
    </div>

    <!-- 侧边导航栏 -->
    <aside class="sidebar glass-panel">
      <div class="logo">
        <h1 class="gradient-text">ai-Aether</h1>
        <p>V1.0.0 Pro</p>
      </div>
      
      <nav class="nav-links">
        <div :class="['nav-item', { active: activeTab === 'nebula' }]" @click="activeTab = 'nebula'">
          <el-icon><Connection /></el-icon>
          <span>知识星云</span>
        </div>
        <div :class="['nav-item', { active: activeTab === 'flow' }]" @click="activeTab = 'flow'">
          <el-icon><Operation /></el-icon>
          <span>灵火编排</span>
        </div>
        <div :class="['nav-item', { active: activeTab === 'bridge' }]" @click="activeTab = 'bridge'">
          <el-icon><Cpu /></el-icon>
          <span>现实桥接</span>
        </div>
      </nav>

      <div class="token-usage glass-panel">
        <p>今日 Token 消耗</p>
        <div class="progress-bar">
          <div class="progress" style="width: 65%"></div>
        </div>
        <span>6.5M / 10M</span>
      </div>
    </aside>

    <!-- 主交互区域 -->
    <main class="main-content">
      <header class="top-bar glass-panel">
        <div class="search-box">
          <el-icon><Search /></el-icon>
          <input type="text" placeholder="向 Aether 提问或执行指令..." />
        </div>
        <div class="user-profile">
          <el-avatar :size="32" src="https://api.dicebear.com/7.x/avataaars/svg?seed=Aether" />
        </div>
      </header>

      <section class="interface-view">
        <SpatialInterface v-if="activeTab === 'nebula'" />
        <AgentMonitor v-if="activeTab === 'nebula'" />
      </section>
    </main>
  </div>
</template>

<style scoped>
.aether-container {
  display: flex;
  height: 100vh;
  padding: 20px;
  gap: 20px;
}

.sidebar {
  width: 260px;
  display: flex;
  flex-direction: column;
  padding: 30px 20px;
  z-index: 10;
}

.logo {
  margin-bottom: 50px;
  text-align: center;
}

.logo h1 {
  font-size: 28px;
  font-weight: 800;
  letter-spacing: -1px;
}

.logo p {
  font-size: 12px;
  color: var(--text-secondary);
}

.nav-links {
  flex: 1;
}

.nav-item {
  display: flex;
  align-items: center;
  gap: 12px;
  padding: 14px 16px;
  border-radius: 12px;
  cursor: pointer;
  color: var(--text-secondary);
  transition: all 0.3s;
  margin-bottom: 8px;
}

.nav-item:hover, .nav-item.active {
  background: rgba(56, 189, 248, 0.1);
  color: var(--accent-blue);
}

.token-usage {
  padding: 16px;
  font-size: 12px;
}

.progress-bar {
  height: 6px;
  background: rgba(255,255,255,0.1);
  border-radius: 3px;
  margin: 10px 0;
  overflow: hidden;
}

.progress {
  height: 100%;
  background: linear-gradient(90deg, var(--accent-blue), var(--accent-purple));
}

.main-content {
  flex: 1;
  display: flex;
  flex-direction: column;
  gap: 20px;
  position: relative;
}

.top-bar {
  height: 64px;
  display: flex;
  align-items: center;
  justify-content: space-between;
  padding: 0 24px;
}

.search-box {
  display: flex;
  align-items: center;
  gap: 12px;
  flex: 1;
  max-width: 600px;
}

.search-box input {
  background: transparent;
  border: none;
  color: white;
  width: 100%;
  outline: none;
  font-size: 14px;
}

.interface-view {
  flex: 1;
  position: relative;
}
</style>
