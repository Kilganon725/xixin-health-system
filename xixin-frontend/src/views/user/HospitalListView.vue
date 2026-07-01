<template>
  <UserLayout>
    <PageBanner
      title="体检预约"
      subtitle="选择适合您的体检机构"
      :breadcrumbs="[{ label: '首页', path: '/' }, { label: '医院列表' }]"
    />
    <div class="page-container">
      <LoadingBlock v-if="loading" />
      <EmptyState v-else-if="!hospitals.length" title="暂无医院数据" description="请稍后再试或联系客服" />
      <div v-else class="hospital-grid">
        <div v-for="hospital in hospitals" :key="hospital.hpId" class="hospital-card card">
          <img :src="getHospitalImage(hospital.hpId, hospital.picture)" :alt="hospital.name" />
          <div class="card-body">
            <h3>{{ hospital.name }}</h3>
            <p><strong>地址：</strong>{{ hospital.address }}</p>
            <p><strong>电话：</strong>{{ hospital.telephone }}</p>
            <p><strong>营业时间：</strong>{{ hospital.businessHours }}</p>
            <p><strong>采血截止：</strong>{{ hospital.deadline }}</p>
            <div class="card-actions">
              <el-button @click="router.push(`/hospitals/${hospital.hpId}`)">查看详情</el-button>
              <el-button type="primary" class="btn-primary" @click="router.push(`/hospitals/${hospital.hpId}`)">
                立即预约
              </el-button>
            </div>
          </div>
        </div>
      </div>
    </div>
  </UserLayout>
</template>

<script setup>
import { onMounted, ref } from 'vue'
import { useRouter } from 'vue-router'
import UserLayout from '@/layouts/UserLayout.vue'
import PageBanner from '@/components/PageBanner.vue'
import LoadingBlock from '@/components/LoadingBlock.vue'
import EmptyState from '@/components/EmptyState.vue'
import { getHospitals } from '@/api/hospital'
import { getHospitalImage } from '@/utils/image'

const router = useRouter()
const hospitals = ref([])
const loading = ref(true)

onMounted(async () => {
  try {
    hospitals.value = await getHospitals({ state: 1 })
  } catch {
    hospitals.value = []
  } finally {
    loading.value = false
  }
})
</script>

<style scoped>
.hospital-grid {
  display: grid;
  grid-template-columns: repeat(auto-fill, minmax(340px, 1fr));
  gap: 24px;
}

.hospital-card {
  overflow: hidden;
}

.hospital-card img {
  width: 100%;
  height: 200px;
  object-fit: cover;
}

.card-body {
  padding: 20px;
}

.card-body h3 {
  margin: 0 0 12px;
}

.card-body p {
  margin: 0 0 8px;
  font-size: 14px;
  color: var(--color-text-secondary);
}

.card-actions {
  display: flex;
  gap: 10px;
  margin-top: 16px;
}
</style>
