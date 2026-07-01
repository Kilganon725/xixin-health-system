<template>
  <UserLayout>
    <div class="auth-page">
      <div class="auth-card card">
        <h2>用户登录</h2>
        <p class="subtitle">欢迎回到熙心健康体检系统</p>
        <el-form ref="formRef" :model="form" :rules="rules" label-width="80px" @keyup.enter="handleLogin">
          <el-form-item label="手机号" prop="userId">
            <el-input v-model="form.userId" maxlength="11" placeholder="请输入11位手机号" />
          </el-form-item>
          <el-form-item label="密码" prop="password">
            <el-input v-model="form.password" type="password" show-password placeholder="请输入密码" />
          </el-form-item>
          <el-form-item>
            <el-button type="primary" class="btn-primary full-btn" :loading="loading" @click="handleLogin">
              登录
            </el-button>
          </el-form-item>
        </el-form>
        <div class="auth-links">
          <router-link to="/register">还没有账号？立即注册</router-link>
          <router-link to="/doctor/login">医生登录入口</router-link>
        </div>
      </div>
    </div>
  </UserLayout>
</template>

<script setup>
import { reactive, ref } from 'vue'
import { useRoute, useRouter } from 'vue-router'
import { ElMessage } from 'element-plus'
import UserLayout from '@/layouts/UserLayout.vue'
import { loginUser } from '@/api/user'
import { setCurrentUser } from '@/utils/auth'

const route = useRoute()
const router = useRouter()
const formRef = ref()
const loading = ref(false)

const form = reactive({
  userId: '',
  password: ''
})

const rules = {
  userId: [
    { required: true, message: '请输入手机号', trigger: 'blur' },
    { pattern: /^\d{11}$/, message: '手机号必须为11位数字', trigger: 'blur' }
  ],
  password: [{ required: true, message: '请输入密码', trigger: 'blur' }]
}

async function handleLogin() {
  await formRef.value.validate()
  loading.value = true
  try {
    const user = await loginUser({ userId: form.userId, password: form.password })
    setCurrentUser(user)
    ElMessage.success('登录成功')
    router.replace(route.query.redirect || '/')
  } finally {
    loading.value = false
  }
}
</script>

<style scoped>
.auth-page {
  min-height: calc(100vh - 160px);
  display: flex;
  align-items: center;
  justify-content: center;
  padding: 40px 20px;
  background: linear-gradient(135deg, #e8f8f3, #eef6fb);
}

.auth-card {
  width: 100%;
  max-width: 440px;
  padding: 36px 32px;
}

.auth-card h2 {
  margin: 0 0 8px;
  text-align: center;
}

.subtitle {
  margin: 0 0 28px;
  text-align: center;
  color: var(--color-text-secondary);
}

.full-btn {
  width: 100%;
}

.auth-links {
  display: flex;
  justify-content: space-between;
  margin-top: 16px;
  font-size: 14px;
}
</style>
