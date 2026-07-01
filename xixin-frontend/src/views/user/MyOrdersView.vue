<template>
  <UserLayout>
    <PageBanner
      title="我的预约"
      subtitle="查看和管理您的体检预约"
      :breadcrumbs="[
        { label: '首页', path: '/' },
        { label: '我的预约' }
      ]"
    />
    <div class="page-container">
      <div class="toolbar">
        <el-select v-model="stateFilter" placeholder="全部状态" clearable style="width: 140px" @change="loadOrders">
          <el-option label="待体检" :value="1" />
          <el-option label="已完成" :value="2" />
        </el-select>
        <el-button :icon="Refresh" @click="loadOrders">刷新</el-button>
      </div>

      <LoadingBlock v-if="loading" />
      <EmptyState v-else-if="!orders.length" title="暂无预约记录" description="快去预约一次体检吧">
        <el-button type="primary" class="btn-primary" @click="router.push('/hospitals')">立即预约</el-button>
      </EmptyState>
      <div v-else class="order-list">
        <div v-for="item in orders" :key="item.order.orderId" class="order-card card">
          <div class="order-header">
            <span>订单号：{{ item.order.orderId }}</span>
            <el-tag :type="item.order.state === 1 ? 'warning' : 'success'">
              {{ formatOrderState(item.order.state) }}
            </el-tag>
          </div>
          <div class="order-body">
            <p><strong>医院：</strong>{{ item.hospital?.name || '--' }}</p>
            <p><strong>套餐：</strong>{{ item.setmeal?.name || '--' }}</p>
            <p><strong>预约日期：</strong>{{ formatDate(item.order.orderDate) }}</p>
            <p><strong>价格：</strong>{{ formatPrice(item.setmeal?.price) }}</p>
          </div>
          <div class="order-actions">
            <el-button
              v-if="item.order.state === 1"
              type="danger"
              plain
              @click="handleCancel(item.order.orderId)"
            >
              取消预约
            </el-button>
            <el-button
              v-if="item.order.state === 2"
              type="primary"
              class="btn-primary"
              @click="router.push(`/reports/${item.order.orderId}`)"
            >
              查看报告
            </el-button>
          </div>
        </div>
      </div>
    </div>
  </UserLayout>
</template>

<script setup>
import { onMounted, ref } from 'vue'
import { useRouter } from 'vue-router'
import { ElMessage, ElMessageBox } from 'element-plus'
import { Refresh } from '@element-plus/icons-vue'
import UserLayout from '@/layouts/UserLayout.vue'
import PageBanner from '@/components/PageBanner.vue'
import LoadingBlock from '@/components/LoadingBlock.vue'
import EmptyState from '@/components/EmptyState.vue'
import { cancelOrder, getOrders } from '@/api/order'
import { getCurrentUser } from '@/utils/auth'
import { formatDate, formatOrderState, formatPrice } from '@/utils/format'

const router = useRouter()
const orders = ref([])
const loading = ref(true)
const stateFilter = ref(null)
const user = getCurrentUser()

onMounted(loadOrders)

async function loadOrders() {
  loading.value = true
  try {
    const params = { userId: user.userId }
    if (stateFilter.value != null) params.state = stateFilter.value
    orders.value = await getOrders(params)
  } catch {
    orders.value = []
  } finally {
    loading.value = false
  }
}

async function handleCancel(orderId) {
  await ElMessageBox.confirm('确定要取消该预约吗？取消后名额将释放。', '取消预约', {
    type: 'warning',
    confirmButtonText: '确定取消',
    cancelButtonText: '再想想'
  })
  await cancelOrder(orderId, user.userId)
  ElMessage.success('预约已取消')
  await loadOrders()
}
</script>

<style scoped>
.toolbar {
  display: flex;
  gap: 12px;
  margin-bottom: 20px;
}

.order-list {
  display: grid;
  gap: 16px;
}

.order-card {
  padding: 20px;
}

.order-header {
  display: flex;
  justify-content: space-between;
  align-items: center;
  margin-bottom: 12px;
  font-weight: 600;
}

.order-body p {
  margin: 0 0 6px;
  font-size: 14px;
  color: var(--color-text-secondary);
}

.order-actions {
  display: flex;
  gap: 10px;
  margin-top: 16px;
}
</style>
