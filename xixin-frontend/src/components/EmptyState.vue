<template>
  <div class="empty-state">
    <el-empty :description="description">
      <template #description>
        <h3>{{ title }}</h3>
        <p v-if="description">{{ description }}</p>
      </template>
      <slot />
    </el-empty>
  </div>
</template>

<script setup>
defineProps({
  title: { type: String, default: '暂无数据' },
  description: { type: String, default: '' }
})
</script>

<style scoped>
.empty-state h3 {
  margin: 0 0 8px;
  color: var(--color-text);
}

.empty-state p {
  margin: 0;
  color: var(--color-text-secondary);
}
</style>
