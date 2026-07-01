<template>
  <div class="doctor-layout">
    <header class="doctor-header">
      <div class="page-container header-inner">
        <router-link to="/doctor/orders" class="brand">
          <img :src="images.logo" alt="logo" />
          <span>医生工作台</span>
        </router-link>
        <div v-if="doctor" class="doctor-info">
          <span>{{ doctor.realName }} · {{ formatDept(doctor.deptno) }}</span>
          <el-button size="small" plain @click="handleLogout">退出</el-button>
        </div>
      </div>
    </header>
    <main class="doctor-main">
      <slot />
    </main>
  </div>
</template>

<script setup>
import { computed } from 'vue'
import { useRouter } from 'vue-router'
import { getCurrentDoctor, removeCurrentDoctor } from '@/utils/auth'
import { formatDept } from '@/utils/format'
import { images } from '@/utils/image'

const router = useRouter()
const doctor = computed(() => getCurrentDoctor())

function handleLogout() {
  removeCurrentDoctor()
  router.push('/doctor/login')
}
</script>

<style scoped>
.doctor-layout {
  min-height: 100vh;
  background: var(--color-bg);
}

.doctor-header {
  background: #fff;
  box-shadow: var(--shadow-sm);
}

.header-inner {
  display: flex;
  align-items: center;
  justify-content: space-between;
  padding-top: 14px;
  padding-bottom: 14px;
}

.brand {
  display: flex;
  align-items: center;
  gap: 10px;
  color: var(--color-text);
  font-weight: 600;
}

.brand img {
  width: 36px;
  height: 36px;
  object-fit: contain;
}

.doctor-info {
  display: flex;
  align-items: center;
  gap: 12px;
  font-size: 14px;
}

.doctor-main {
  padding-bottom: 40px;
}
</style>
