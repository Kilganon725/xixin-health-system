<template>
  <div class="loading-block">
    <el-icon class="loading-icon" :size="32"><Loading /></el-icon>
    <p>{{ text }}</p>
  </div>
</template>

<script setup>
import { Loading } from '@element-plus/icons-vue'

defineProps({
  text: { type: String, default: '加载中...' }
})
</script>

<style scoped>
.loading-block {
  display: flex;
  flex-direction: column;
  align-items: center;
  justify-content: center;
  padding: 64px 20px;
  color: var(--color-text-secondary);
}

.loading-icon {
  color: var(--color-primary);
  animation: spin 1s linear infinite;
  margin-bottom: 12px;
}

@keyframes spin {
  from { transform: rotate(0deg); }
  to { transform: rotate(360deg); }
}
</style>
