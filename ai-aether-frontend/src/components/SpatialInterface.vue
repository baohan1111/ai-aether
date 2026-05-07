<script setup lang="ts">
import { onMounted, ref } from 'vue'
import * as THREE from 'three'

/**
 * 知识星云组件 (Spatial Interface)
 * 使用 Three.js 实现 3D 粒子系统，模拟文件与代码的关联性
 */
const container = ref<HTMLElement | null>(null)

onMounted(() => {
  if (!container.value) return

  // 1. 场景初始化
  const scene = new THREE.Scene()
  const camera = new THREE.PerspectiveCamera(75, container.value.clientWidth / container.value.clientHeight, 0.1, 1000)
  const renderer = new THREE.WebGLRenderer({ alpha: true, antialias: true })
  renderer.setSize(container.value.clientWidth, container.value.clientHeight)
  container.value.appendChild(renderer.domElement)

  // 2. 创建粒子 (模拟知识节点)
  const geometry = new THREE.BufferGeometry()
  const vertices = []
  for (let i = 0; i < 2000; i++) {
    vertices.push(THREE.MathUtils.randFloatSpread(500)) // x
    vertices.push(THREE.MathUtils.randFloatSpread(500)) // y
    vertices.push(THREE.MathUtils.randFloatSpread(500)) // z
  }
  geometry.setAttribute('position', new THREE.Float32BufferAttribute(vertices, 3))
  
  const material = new THREE.PointsMaterial({ 
    color: 0x38bdf8, 
    size: 2, 
    transparent: true, 
    opacity: 0.6,
    blending: THREE.AdditiveBlending 
  })
  const points = new THREE.Points(geometry, material)
  scene.add(points)

  camera.position.z = 300

  // 3. 动画循环
  const animate = () => {
    requestAnimationFrame(animate)
    points.rotation.y += 0.001
    points.rotation.x += 0.0005
    renderer.render(scene, camera)
  }
  animate()

  // 响应窗口大小变化
  window.addEventListener('resize', () => {
    if (!container.value) return
    camera.aspect = container.value.clientWidth / container.value.clientHeight
    camera.updateProjectionMatrix()
    renderer.setSize(container.value.clientWidth, container.value.clientHeight)
  })
})
</script>

<template>
  <div class="spatial-viewport" ref="container">
    <div class="viewport-overlay">
      <h2>知识星云 (Hyper-Context Vault)</h2>
      <p>正在分析 128,492 个数据节点...</p>
    </div>
  </div>
</template>

<style scoped>
.spatial-viewport {
  width: 100%;
  height: 100%;
  border-radius: 20px;
  overflow: hidden;
  position: relative;
  background: rgba(0,0,0,0.2);
}

.viewport-overlay {
  position: absolute;
  top: 40px;
  left: 40px;
  pointer-events: none;
}

.viewport-overlay h2 {
  font-size: 24px;
  margin-bottom: 8px;
  color: var(--accent-blue);
  text-shadow: 0 0 10px rgba(56, 189, 248, 0.5);
}

.viewport-overlay p {
  font-size: 14px;
  color: var(--text-secondary);
}
</style>
