<template>
  <UserLayout>
    <PageBanner
      title="选择体检套餐"
      subtitle="根据您的性别推荐适合的体检套餐"
      :breadcrumbs="[
        { label: '首页', path: '/' },
        { label: '医院列表', path: '/hospitals' },
        { label: '套餐列表' }
      ]"
    />
    <div class="page-container">
      <LoadingBlock v-if="loading" />
      <EmptyState v-else-if="!setmeals.length" title="暂无套餐" description="当前没有适合您的体检套餐">
        <el-button @click="router.push('/hospitals')">返回选择医院</el-button>
      </EmptyState>
      <div v-else>
        <p class="tip">当前推荐：{{ formatSetmealType(setmealType) }}（根据您的性别自动匹配）</p>
        <div class="setmeal-grid">
          <div v-for="item in setmeals" :key="item.smId" class="setmeal-card card">
            <div class="setmeal-header">
              <h3>{{ item.name }}</h3>
              <span class="price">{{ formatPrice(item.price) }}</span>
            </div>
            <p class="type">{{ formatSetmealType(item.type) }}</p>
            <p class="count">检查项目数量：{{ itemCheckCount[item.smId] ?? '加载中' }}</p>
            <div class="actions">
              <el-button @click="goDetail(item.smId)">查看详情</el-button>
              <el-button type="primary" class="btn-primary" @click="selectSetmeal(item.smId)">选择套餐</el-button>
            </div>
          </div>
        </div>
      </div>
    </div>
  </UserLayout>
</template>

<script setup>
import { computed, onMounted, ref } from 'vue'
import { useRoute, useRouter } from 'vue-router'
import { ElMessage } from 'element-plus'
import UserLayout from '@/layouts/UserLayout.vue'
import PageBanner from '@/components/PageBanner.vue'
import LoadingBlock from '@/components/LoadingBlock.vue'
import EmptyState from '@/components/EmptyState.vue'
import { getSetmealDetail, getSetmeals } from '@/api/setmeal'
import { getCurrentUser } from '@/utils/auth'
import { formatPrice, formatSetmealType, sexToSetmealType } from '@/utils/format'

const route = useRoute()
const router = useRouter()
const setmeals = ref([])
const itemCheckCount = ref({})
const loading = ref(true)
const hpId = computed(() => route.query.hpId)

const user = getCurrentUser()
const setmealType = computed(() => sexToSetmealType(user?.sex ?? 1))

onMounted(async () => {
  if (!hpId.value) {
    ElMessage.warning('请先选择医院')
    router.replace('/hospitals')
    return
  }
  try {
    setmeals.value = await getSetmeals(setmealType.value)
    await Promise.all(
      setmeals.value.map(async (item) => {
        try {
          const detail = await getSetmealDetail(item.smId)
          const count = detail.checkItems?.reduce((sum, ci) => sum + (ci.details?.length || 0), 0) || 0
          itemCheckCount.value[item.smId] = count
        } catch {
          itemCheckCount.value[item.smId] = '--'
        }
      })
    )
  } catch {
    setmeals.value = []
  } finally {
    loading.value = false
  }
})

function goDetail(smId) {
  router.push({ path: `/setmeals/${smId}`, query: { hpId: hpId.value } })
}

function selectSetmeal(smId) {
  router.push({ path: '/appointment', query: { hpId: hpId.value, smId } })
}
</script>

<style scoped>
.tip {
  margin: 0 0 20px;
  color: var(--color-text-secondary);
}

.setmeal-grid {
  display: grid;
  grid-template-columns: repeat(auto-fill, minmax(300px, 1fr));
  gap: 20px;
}

.setmeal-card {
  padding: 24px;
}

.setmeal-header {
  display: flex;
  justify-content: space-between;
  align-items: flex-start;
  gap: 12px;
}

.setmeal-header h3 {
  margin: 0;
}

.price {
  color: var(--color-primary);
  font-size: 20px;
  font-weight: 600;
  white-space: nowrap;
}

.type,
.count {
  margin: 10px 0 0;
  color: var(--color-text-secondary);
  font-size: 14px;
}

.actions {
  display: flex;
  gap: 10px;
  margin-top: 20px;
}
</style>
