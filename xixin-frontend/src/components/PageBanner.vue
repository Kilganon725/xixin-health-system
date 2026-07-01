<template>
  <section class="page-banner" :style="{ backgroundImage: `url(${bg})` }">
    <div class="page-banner__overlay">
      <div class="page-banner__content page-container">
        <el-breadcrumb v-if="breadcrumbs.length" separator="/">
          <el-breadcrumb-item v-for="(item, index) in breadcrumbs" :key="index">
            <router-link v-if="item.to || item.path" :to="item.to || item.path">{{ item.label }}</router-link>
            <span v-else>{{ item.label }}</span>
          </el-breadcrumb-item>
        </el-breadcrumb>
        <h1>{{ title }}</h1>
        <p v-if="subtitle">{{ subtitle }}</p>
        <slot />
      </div>
    </div>
  </section>
</template>

<script setup>
import { images } from '@/utils/image'

defineProps({
  title: { type: String, required: true },
  subtitle: { type: String, default: '' },
  bg: { type: String, default: images.yuyue },
  breadcrumbs: { type: Array, default: () => [] }
})
</script>

<style scoped>
.page-banner {
  min-height: 220px;
  background-size: cover;
  background-position: center;
}

.page-banner__overlay {
  min-height: 220px;
  background: linear-gradient(135deg, rgba(26, 171, 138, 0.82), rgba(74, 159, 212, 0.72));
  display: flex;
  align-items: center;
}

.page-banner__content {
  color: #fff;
  width: 100%;
}

.page-banner__content h1 {
  margin: 12px 0 8px;
  font-size: 32px;
}

.page-banner__content p {
  margin: 0;
  opacity: 0.95;
}

:deep(.el-breadcrumb__inner),
:deep(.el-breadcrumb__separator) {
  color: rgba(255, 255, 255, 0.9) !important;
}

:deep(.el-breadcrumb__inner a) {
  color: #fff !important;
}
</style>
