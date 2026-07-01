<template>
  <UserLayout>
    <PageBanner
      :title="hospital?.name || '医院详情'"
      subtitle="了解医院信息与预约规则"
      :breadcrumbs="[
        { label: '首页', path: '/' },
        { label: '医院列表', path: '/hospitals' },
        { label: hospital?.name || '详情' }
      ]"
    />
    <div class="page-container">
      <LoadingBlock v-if="loading" />
      <EmptyState v-else-if="!hospital" title="医院不存在" description="请返回医院列表重新选择">
        <el-button type="primary" class="btn-primary" @click="router.push('/hospitals')">返回列表</el-button>
      </EmptyState>
      <div v-else class="detail-card card">
        <div class="detail-top">
          <img :src="getHospitalImage(hospital.hpId, hospital.picture)" :alt="hospital.name" />
          <div class="detail-info">
            <h2>{{ hospital.name }}</h2>
            <el-descriptions :column="1" border>
              <el-descriptions-item label="地址">{{ hospital.address }}</el-descriptions-item>
              <el-descriptions-item label="电话">{{ hospital.telephone }}</el-descriptions-item>
              <el-descriptions-item label="营业时间">{{ hospital.businessHours }}</el-descriptions-item>
              <el-descriptions-item label="采血截止时间">{{ hospital.deadline }}</el-descriptions-item>
              <el-descriptions-item label="预约人数规则">{{ hospital.rule }}</el-descriptions-item>
              <el-descriptions-item label="状态">
                <el-tag :type="hospital.state === 1 ? 'success' : 'info'">
                  {{ hospital.state === 1 ? '正常营业' : '其他' }}
                </el-tag>
              </el-descriptions-item>
            </el-descriptions>
            <el-button type="primary" size="large" class="btn-primary select-btn" @click="selectHospital">
              选择该医院
            </el-button>
          </div>
        </div>
      </div>
    </div>
  </UserLayout>
</template>

<script setup>
import { onMounted, ref } from 'vue'
import { useRoute, useRouter } from 'vue-router'
import UserLayout from '@/layouts/UserLayout.vue'
import PageBanner from '@/components/PageBanner.vue'
import LoadingBlock from '@/components/LoadingBlock.vue'
import EmptyState from '@/components/EmptyState.vue'
import { getHospitalById } from '@/api/hospital'
import { getHospitalImage } from '@/utils/image'

const route = useRoute()
const router = useRouter()
const hospital = ref(null)
const loading = ref(true)

onMounted(async () => {
  const hpId = route.params.hpId
  if (!hpId) {
    loading.value = false
    return
  }
  try {
    hospital.value = await getHospitalById(Number(hpId))
  } catch {
    hospital.value = null
  } finally {
    loading.value = false
  }
})

function selectHospital() {
  router.push({ path: '/setmeals', query: { hpId: hospital.value.hpId } })
}
</script>

<style scoped>
.detail-card {
  padding: 24px;
}

.detail-top {
  display: grid;
  grid-template-columns: 360px 1fr;
  gap: 28px;
}

.detail-top img {
  width: 100%;
  height: 280px;
  object-fit: cover;
  border-radius: var(--radius-md);
}

.detail-info h2 {
  margin: 0 0 20px;
}

.select-btn {
  margin-top: 24px;
}

@media (max-width: 768px) {
  .detail-top {
    grid-template-columns: 1fr;
  }
}
</style>
