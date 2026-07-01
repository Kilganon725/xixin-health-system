<template>
  <header class="app-header">
    <div class="header-inner page-container">
      <router-link to="/" class="logo-link">
        <img :src="images.logo" alt="熙心健康" class="logo" />
        <span class="brand-text">熙心健康体检系统</span>
      </router-link>

      <nav class="desktop-nav">
        <router-link v-for="item in navItems" :key="item.label" :to="item.to || item.path" class="nav-link">
          {{ item.label }}
        </router-link>
      </nav>

      <div class="header-actions desktop-actions">
        <template v-if="user">
          <div class="user-info">
            <img :src="images.user" alt="用户头像" class="avatar" />
            <span>{{ user.realName }}</span>
          </div>
          <el-button type="primary" plain size="small" @click="handleLogout">退出</el-button>
        </template>
        <template v-else>
          <router-link to="/login"><el-button size="small">登录</el-button></router-link>
          <router-link to="/register"><el-button type="primary" size="small" class="btn-primary">注册</el-button></router-link>
        </template>
      </div>

      <el-button class="mobile-toggle" :icon="Menu" circle @click="mobileOpen = !mobileOpen" />
    </div>

    <transition name="slide">
      <div v-if="mobileOpen" class="mobile-menu">
        <router-link
          v-for="item in navItems"
          :key="item.label"
          :to="item.to || item.path"
          class="mobile-link"
          @click="mobileOpen = false"
        >
          {{ item.label }}
        </router-link>
        <div class="mobile-actions">
          <template v-if="user">
            <span>{{ user.realName }}</span>
            <el-button type="primary" plain size="small" @click="handleLogout">退出</el-button>
          </template>
          <template v-else>
            <router-link to="/login" @click="mobileOpen = false">登录</router-link>
            <router-link to="/register" @click="mobileOpen = false">注册</router-link>
          </template>
        </div>
      </div>
    </transition>
  </header>
</template>

<script setup>
import { computed, ref } from 'vue'
import { useRouter } from 'vue-router'
import { Menu } from '@element-plus/icons-vue'
import { getCurrentUser, removeCurrentUser } from '@/utils/auth'
import { images } from '@/utils/image'

const router = useRouter()
const mobileOpen = ref(false)
const user = computed(() => getCurrentUser())

const navItems = [
  { label: '首页', path: '/' },
  { label: '体检预约', path: '/hospitals' },
  { label: '我的预约', path: '/orders' },
  { label: '体检报告', path: '/reports' },
  { label: '健康评估', to: { path: '/', hash: '#assessment' } },
  { label: '医生入口', path: '/doctor/login' }
]

function handleLogout() {
  removeCurrentUser()
  mobileOpen.value = false
  router.push('/login')
}
</script>

<style scoped>
.app-header {
  position: sticky;
  top: 0;
  z-index: 100;
  background: #fff;
  box-shadow: 0 2px 12px rgba(0, 0, 0, 0.06);
}

.header-inner {
  display: flex;
  align-items: center;
  justify-content: space-between;
  gap: 16px;
  padding-top: 12px;
  padding-bottom: 12px;
}

.logo-link {
  display: flex;
  align-items: center;
  gap: 10px;
  color: var(--color-text);
}

.logo {
  width: 42px;
  height: 42px;
  object-fit: contain;
}

.brand-text {
  font-weight: 600;
  font-size: 16px;
  white-space: nowrap;
}

.desktop-nav {
  display: flex;
  gap: 20px;
}

.nav-link {
  color: var(--color-text-secondary);
  font-size: 14px;
  padding: 6px 0;
  border-bottom: 2px solid transparent;
}

.nav-link.router-link-active {
  color: var(--color-primary);
  border-bottom-color: var(--color-primary);
}

.header-actions {
  display: flex;
  align-items: center;
  gap: 12px;
}

.user-info {
  display: flex;
  align-items: center;
  gap: 8px;
  font-size: 14px;
}

.avatar {
  width: 32px;
  height: 32px;
  border-radius: 50%;
  object-fit: cover;
}

.mobile-toggle {
  display: none;
}

.mobile-menu {
  display: none;
}

@media (max-width: 960px) {
  .desktop-nav,
  .desktop-actions {
    display: none;
  }

  .mobile-toggle {
    display: inline-flex;
  }

  .mobile-menu {
    display: block;
    background: #fff;
    border-top: 1px solid var(--color-border);
    padding: 12px 20px 20px;
  }

  .mobile-link {
    display: block;
    padding: 10px 0;
    color: var(--color-text);
    border-bottom: 1px solid var(--color-border);
  }

  .mobile-actions {
    display: flex;
    align-items: center;
    gap: 12px;
    padding-top: 16px;
  }

  .brand-text {
    display: none;
  }
}
</style>
