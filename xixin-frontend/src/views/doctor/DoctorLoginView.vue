<template>
  <div class="doctor-login-page">
    <div class="login-card card">
      <div class="login-header">
        <img :src="images.logo" alt="logo" />
        <h2>医生登录</h2>
        <p>熙心健康体检系统 · 医生工作台</p>
      </div>
      <el-form ref="formRef" :model="form" :rules="rules" label-width="80px" @keyup.enter="handleLogin">
        <el-form-item label="账号" prop="docCode">
          <el-input v-model="form.docCode" placeholder="请输入医生账号" />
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
      <div class="login-links">
        <router-link to="/">返回用户端</router-link>
      </div>
    </div>
  </div>
</template>

<script setup>
import { reactive, ref } from 'vue'
import { useRoute, useRouter } from 'vue-router'
import { ElMessage } from 'element-plus'
import { loginDoctor } from '@/api/doctor'
import { setCurrentDoctor } from '@/utils/auth'
import { images } from '@/utils/image'

const route = useRoute()
const router = useRouter()
const formRef = ref()
const loading = ref(false)

const form = reactive({
  docCode: '',
  password: ''
})

const rules = {
  docCode: [{ required: true, message: '请输入医生账号', trigger: 'blur' }],
  password: [{ required: true, message: '请输入密码', trigger: 'blur' }]
}

async function handleLogin() {
  await formRef.value.validate()
  loading.value = true
  try {
    const doctor = await loginDoctor(form)
    setCurrentDoctor(doctor)
    ElMessage.success('登录成功')
    router.replace(route.query.redirect || '/doctor/orders')
  } finally {
    loading.value = false
  }
}
</script>

<style scoped>
.doctor-login-page {
  min-height: 100vh;
  display: flex;
  align-items: center;
  justify-content: center;
  padding: 40px 20px;
  background: linear-gradient(135deg, #1aab8a, #4a9fd4);
}

.login-card {
  width: 100%;
  max-width: 420px;
  padding: 36px 32px;
}

.login-header {
  text-align: center;
  margin-bottom: 28px;
}

.login-header img {
  width: 56px;
  height: 56px;
  object-fit: contain;
}

.login-header h2 {
  margin: 12px 0 6px;
}

.login-header p {
  margin: 0;
  color: var(--color-text-secondary);
  font-size: 14px;
}

.full-btn {
  width: 100%;
}

.login-links {
  text-align: center;
  margin-top: 16px;
  font-size: 14px;
}

.login-links a {
  color: var(--color-primary);
}
</style>
