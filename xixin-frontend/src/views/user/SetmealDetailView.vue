<template>
  <UserLayout>
    <PageBanner
      :title="detail?.setmeal?.name || '套餐详情'"
      subtitle="查看检查项目与注意事项"
      :breadcrumbs="[
        { label: '首页', path: '/' },
        { label: '套餐列表', to: { path: '/setmeals', query: { hpId } } },
        { label: detail?.setmeal?.name || '详情' }
      ]"
    />
    <div class="page-container">
      <LoadingBlock v-if="loading" />
      <EmptyState v-else-if="!detail" title="套餐不存在">
        <el-button @click="router.back()">返回</el-button>
      </EmptyState>
      <div v-else>
        <div class="summary card">
          <div>
            <h2>{{ detail.setmeal.name }}</h2>
            <p>{{ formatSetmealType(detail.setmeal.type) }}</p>
          </div>
          <div class="price">{{ formatPrice(detail.setmeal.price) }}</div>
        </div>

        <div v-for="group in detail.checkItems" :key="group.checkItem.ciId" class="check-group card">
          <h3>{{ group.checkItem.ciName }}</h3>
          <p class="meaning"><strong>检查意义：</strong>{{ group.checkItem.meaning || '暂无' }}</p>
          <p class="content"><strong>检查内容：</strong>{{ group.checkItem.ciContent || '暂无' }}</p>
          <el-table :data="group.details" stripe>
            <el-table-column prop="name" label="检查明细" min-width="160" />
            <el-table-column label="正常范围" min-width="180">
              <template #default="{ row }">
                {{ formatRange(row.minrange, row.maxrange, row.unit, row.normalValue, row.normalValueString) }}
              </template>
            </el-table-column>
            <el-table-column prop="unit" label="单位" width="80" />
            <el-table-column prop="remarks" label="备注" min-width="120" />
          </el-table>
        </div>

        <div class="bottom-actions">
          <el-button @click="router.back()">返回</el-button>
          <el-button type="primary" size="large" class="btn-primary" @click="selectSetmeal">选择此套餐</el-button>
        </div>
      </div>
    </div>
  </UserLayout>
</template>

<script setup>
import { onMounted, ref } from 'vue'
import { useRoute, useRouter } from 'vue-router'
import { ElMessage } from 'element-plus'
import UserLayout from '@/layouts/UserLayout.vue'
import PageBanner from '@/components/PageBanner.vue'
import LoadingBlock from '@/components/LoadingBlock.vue'
import EmptyState from '@/components/EmptyState.vue'
import { getSetmealDetail } from '@/api/setmeal'
import { formatPrice, formatRange, formatSetmealType } from '@/utils/format'

const route = useRoute()
const router = useRouter()
const detail = ref(null)
const loading = ref(true)
const hpId = route.query.hpId

onMounted(async () => {
  if (!hpId) {
    ElMessage.warning('缺少医院信息')
    router.replace('/hospitals')
    return
  }
  try {
    detail.value = await getSetmealDetail(Number(route.params.smId))
  } catch {
    detail.value = null
  } finally {
    loading.value = false
  }
})

function selectSetmeal() {
  router.push({
    path: '/appointment',
    query: { hpId, smId: route.params.smId }
  })
}
</script>

<style scoped>
.summary {
  display: flex;
  justify-content: space-between;
  align-items: center;
  padding: 24px;
  margin-bottom: 20px;
}

.summary h2 {
  margin: 0 0 8px;
}

.summary p {
  margin: 0;
  color: var(--color-text-secondary);
}

.price {
  font-size: 28px;
  color: var(--color-primary);
  font-weight: 600;
}

.check-group {
  padding: 24px;
  margin-bottom: 20px;
}

.check-group h3 {
  margin: 0 0 12px;
  color: var(--color-primary);
}

.meaning,
.content {
  margin: 0 0 8px;
  font-size: 14px;
  color: var(--color-text-secondary);
}

.bottom-actions {
  display: flex;
  justify-content: flex-end;
  gap: 12px;
  margin-top: 24px;
}
</style>
