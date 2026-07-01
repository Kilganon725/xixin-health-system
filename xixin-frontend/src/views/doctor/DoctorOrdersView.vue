<template>
  <DoctorLayout>
    <div class="page-container">
      <h1 class="page-title">订单管理</h1>
      <p class="page-subtitle">查看待处理订单并录入体检报告</p>

      <div class="toolbar card">
        <el-select v-model="stateFilter" placeholder="全部状态" clearable style="width: 140px" @change="loadOrders">
          <el-option label="待体检" :value="1" />
          <el-option label="已完成" :value="2" />
        </el-select>
        <el-input
          v-model="keyword"
          placeholder="搜索用户姓名或手机号"
          clearable
          style="width: 240px"
          @keyup.enter="loadOrders"
        />
        <el-button type="primary" class="btn-primary" @click="loadOrders">搜索</el-button>
        <el-button :icon="Refresh" @click="loadOrders">刷新</el-button>
      </div>

      <LoadingBlock v-if="loading" />
      <EmptyState v-else-if="!orders.length" title="暂无订单" />
      <div v-else class="table-card card">
        <el-table :data="orders" stripe>
          <el-table-column label="订单号" width="100">
            <template #default="{ row }">{{ row.order?.orderId }}</template>
          </el-table-column>
          <el-table-column label="用户姓名" width="120">
            <template #default="{ row }">{{ row.user?.realName }}</template>
          </el-table-column>
          <el-table-column label="手机号" width="130">
            <template #default="{ row }">{{ row.user?.userId }}</template>
          </el-table-column>
          <el-table-column label="医院" min-width="140">
            <template #default="{ row }">{{ row.hospital?.name }}</template>
          </el-table-column>
          <el-table-column label="套餐" min-width="140">
            <template #default="{ row }">{{ row.setmeal?.name }}</template>
          </el-table-column>
          <el-table-column label="日期" width="120">
            <template #default="{ row }">{{ formatDate(row.order?.orderDate) }}</template>
          </el-table-column>
          <el-table-column label="状态" width="100">
            <template #default="{ row }">
              <el-tag :type="row.order?.state === 1 ? 'warning' : 'success'">
                {{ formatOrderState(row.order?.state) }}
              </el-tag>
            </template>
          </el-table-column>
          <el-table-column label="操作" width="160" fixed="right">
            <template #default="{ row }">
              <el-button
                v-if="row.order?.state === 1"
                type="primary"
                link
                @click="router.push(`/doctor/reports/${row.order.orderId}`)"
              >
                录入报告
              </el-button>
              <el-button v-else type="info" link disabled>已归档</el-button>
            </template>
          </el-table-column>
        </el-table>
      </div>
    </div>
  </DoctorLayout>
</template>

<script setup>
import { onMounted, ref } from 'vue'
import { useRouter } from 'vue-router'
import { Refresh } from '@element-plus/icons-vue'
import DoctorLayout from '@/layouts/DoctorLayout.vue'
import LoadingBlock from '@/components/LoadingBlock.vue'
import EmptyState from '@/components/EmptyState.vue'
import { getDoctorOrders } from '@/api/doctor'
import { formatDate, formatOrderState } from '@/utils/format'

const router = useRouter()
const orders = ref([])
const loading = ref(true)
const stateFilter = ref(null)
const keyword = ref('')

onMounted(loadOrders)

async function loadOrders() {
  loading.value = true
  try {
    const params = {}
    if (stateFilter.value != null) params.state = stateFilter.value
    if (keyword.value.trim()) params.keyword = keyword.value.trim()
    orders.value = await getDoctorOrders(params)
  } catch {
    orders.value = []
  } finally {
    loading.value = false
  }
}
</script>

<style scoped>
.toolbar {
  display: flex;
  flex-wrap: wrap;
  gap: 12px;
  padding: 16px;
  margin-bottom: 20px;
}

.table-card {
  padding: 16px;
  overflow-x: auto;
}
</style>
