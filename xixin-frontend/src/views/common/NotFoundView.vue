<template>
  <UserLayout>
    <div class="page-container not-found">
      <el-result icon="warning" title="404" sub-title="抱歉，您访问的页面不存在">
        <template #extra>
          <el-button type="primary" class="btn-primary" @click="router.push('/')">返回首页</el-button>
        </template>
      </el-result>
    </div>
  </UserLayout>
</template>

<script setup>
import { useRouter } from 'vue-router'
import UserLayout from '@/layouts/UserLayout.vue'

const router = useRouter()
</script>

<style scoped>
.not-found {
  padding: 80px 20px;
}
</style>
