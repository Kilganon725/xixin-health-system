import axios from 'axios'
import { ElMessage } from 'element-plus'
import router from '@/router'

const request = axios.create({
  baseURL: '/api',
  timeout: 15000,
  headers: {
    'Content-Type': 'application/json'
  }
})

request.interceptors.response.use(
  (response) => {
    const payload = response.data
    if (payload && typeof payload.code !== 'undefined') {
      if (payload.code === 200) {
        return payload.data
      }
      const message = payload.message || '请求失败'
      ElMessage.error(message)
      if (payload.code === 401) {
        const path = router.currentRoute.value.path
        if (path.startsWith('/doctor')) {
          router.push('/doctor/login')
        } else {
          router.push('/login')
        }
      }
      return Promise.reject(new Error(message))
    }
    return payload
  },
  (error) => {
    if (error.response?.data?.message) {
      ElMessage.error(error.response.data.message)
      if (error.response.status === 401) {
        const path = router.currentRoute.value.path
        router.push(path.startsWith('/doctor') ? '/doctor/login' : '/login')
      }
    } else {
      ElMessage.error('网络连接失败，请确认后端服务已启动')
    }
    return Promise.reject(error)
  }
)

export default request
