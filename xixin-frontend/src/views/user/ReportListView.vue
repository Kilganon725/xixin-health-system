<template>
  <UserLayout>
    <PageBanner
      title="我的体检报告"
      subtitle="查看已完成体检的详细报告"
      :breadcrumbs="[
        { label: '首页', path: '/' },
        { label: '体检报告' }
      ]"
    />
    <div class="page-container">
      <LoadingBlock v-if="loading" />
      <EmptyState v-else-if="!reports.length" title="暂无体检报告" description="完成体检并归档后可在此查看报告">
        <el-button @click="router.push('/orders')">查看我的预约</el-button>
      </EmptyState>
      <div v-else class="report-list">
        <div
          v-for="item in reports"
          :key="item.orderDetail?.order?.orderId"
          class="report-card card"
          @click="goDetail(item.orderDetail.order.orderId)"
        >
          <div class="report-header">
            <h3>{{ item.orderDetail?.setmeal?.name || '体检报告' }}</h3>
            <el-tag type="success">已归档</el-tag>
          </div>
          <p><strong>医院：</strong>{{ item.orderDetail?.hospital?.name || '--' }}</p>
          <p><strong>体检日期：</strong>{{ formatDate(item.orderDetail?.order?.orderDate) }}</p>
          <p><strong>体检人：</strong>{{ item.orderDetail?.user?.realName || '--' }}</p>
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
import { getUserReports } from '@/api/report'
import { getCurrentUser } from '@/utils/auth'
import { formatDate } from '@/utils/format'

const router = useRouter()
const reports = ref([])
const loading = ref(true)
const user = getCurrentUser()

onMounted(async () => {
  try {
    reports.value = await getUserReports(user.userId)
  } catch {
    reports.value = []
  } finally {
    loading.value = false
  }
})

function goDetail(orderId) {
  router.push(`/reports/${orderId}`)
}
</script>

<style scoped>
.report-list {
  display: grid;
  grid-template-columns: repeat(auto-fill, minmax(320px, 1fr));
  gap: 20px;
}

.report-card {
  padding: 20px;
  cursor: pointer;
}

.report-header {
  display: flex;
  justify-content: space-between;
  align-items: center;
  margin-bottom: 12px;
}

.report-header h3 {
  margin: 0;
}

.report-card p {
  margin: 0 0 6px;
  font-size: 14px;
  color: var(--color-text-secondary);
}
</style>
