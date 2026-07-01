<template>
  <UserLayout>
    <div class="auth-page">
      <div class="auth-card card">
        <h2>用户注册</h2>
        <p class="subtitle">创建账号，开启健康管理之旅</p>
        <el-form ref="formRef" :model="form" :rules="rules" label-width="90px">
          <el-form-item label="手机号" prop="userId">
            <el-input v-model="form.userId" maxlength="11" placeholder="11位手机号" />
          </el-form-item>
          <el-form-item label="密码" prop="password">
            <el-input v-model="form.password" type="password" show-password placeholder="请输入密码" />
          </el-form-item>
          <el-form-item label="确认密码" prop="confirmPassword">
            <el-input v-model="form.confirmPassword" type="password" show-password placeholder="再次输入密码" />
          </el-form-item>
          <el-form-item label="真实姓名" prop="realName">
            <el-input v-model="form.realName" placeholder="请输入真实姓名" />
          </el-form-item>
          <el-form-item label="性别" prop="sex">
            <el-radio-group v-model="form.sex">
              <el-radio :label="1">男</el-radio>
              <el-radio :label="0">女</el-radio>
            </el-radio-group>
          </el-form-item>
          <el-form-item label="身份证号" prop="identityCard">
            <el-input v-model="form.identityCard" maxlength="18" placeholder="18位身份证号" />
          </el-form-item>
          <el-form-item label="出生日期" prop="birthday">
            <el-date-picker
              v-model="form.birthday"
              type="date"
              value-format="YYYY-MM-DD"
              placeholder="选择出生日期"
              style="width: 100%"
            />
          </el-form-item>
          <el-form-item>
            <el-button type="primary" class="btn-primary full-btn" :loading="loading" @click="handleRegister">
              注册
            </el-button>
          </el-form-item>
        </el-form>
        <div class="auth-links">
          <router-link to="/login">已有账号？去登录</router-link>
        </div>
      </div>
    </div>
  </UserLayout>
</template>

<script setup>
import { reactive, ref } from 'vue'
import { useRouter } from 'vue-router'
import { ElMessage } from 'element-plus'
import UserLayout from '@/layouts/UserLayout.vue'
import { checkUserExists, registerUser } from '@/api/user'

const router = useRouter()
const formRef = ref()
const loading = ref(false)

const form = reactive({
  userId: '',
  password: '',
  confirmPassword: '',
  realName: '',
  sex: 1,
  identityCard: '',
  birthday: '',
  userType: 1
})

const validateConfirm = (_, value, callback) => {
  if (value !== form.password) callback(new Error('两次密码输入不一致'))
  else callback()
}

const rules = {
  userId: [
    { required: true, message: '请输入手机号', trigger: 'blur' },
    { pattern: /^\d{11}$/, message: '手机号必须为11位数字', trigger: 'blur' }
  ],
  password: [{ required: true, message: '请输入密码', trigger: 'blur' }],
  confirmPassword: [
    { required: true, message: '请确认密码', trigger: 'blur' },
    { validator: validateConfirm, trigger: 'blur' }
  ],
  realName: [{ required: true, message: '请输入真实姓名', trigger: 'blur' }],
  sex: [{ required: true, message: '请选择性别', trigger: 'change' }],
  identityCard: [
    { required: true, message: '请输入身份证号', trigger: 'blur' },
    { len: 18, message: '身份证号必须为18位', trigger: 'blur' }
  ],
  birthday: [{ required: true, message: '请选择出生日期', trigger: 'change' }]
}

async function handleRegister() {
  await formRef.value.validate()
  loading.value = true
  try {
    const exists = await checkUserExists(form.userId)
    if (exists) {
      ElMessage.warning('该手机号已被注册')
      return
    }
    await registerUser({
      userId: form.userId,
      password: form.password,
      realName: form.realName,
      sex: form.sex,
      identityCard: form.identityCard,
      birthday: form.birthday,
      userType: form.userType
    })
    ElMessage.success('注册成功，请登录')
    router.push('/login')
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
  max-width: 520px;
  padding: 36px 32px;
}

.auth-card h2 {
  margin: 0 0 8px;
  text-align: center;
}

.subtitle {
  margin: 0 0 24px;
  text-align: center;
  color: var(--color-text-secondary);
}

.full-btn {
  width: 100%;
}

.auth-links {
  text-align: center;
  margin-top: 12px;
  font-size: 14px;
}
</style>
