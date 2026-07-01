<template>
  <UserLayout>
    <PageBanner
      title="确认预约信息"
      subtitle="请核对以下信息后提交预约"
      :breadcrumbs="[
        { label: '首页', path: '/' },
        { label: '订单确认' }
      ]"
    />
    <div class="page-container">
      <LoadingBlock v-if="loading" />
      <EmptyState v-else-if="!draft || !user || !hospital || !setmeal" title="预约信息不完整" description="请重新选择医院和套餐">
        <el-button type="primary" class="btn-primary" @click="router.push('/hospitals')">重新预约</el-button>
      </EmptyState>
      <div v-else class="confirm-card card">
        <el-descriptions title="预约确认" :column="1" border>
          <el-descriptions-item label="体检人">{{ user.realName }}</el-descriptions-item>
          <el-descriptions-item label="手机号">{{ user.userId }}</el-descriptions-item>
          <el-descriptions-item label="性别">{{ formatSex(user.sex) }}</el-descriptions-item>
          <el-descriptions-item label="医院">{{ hospital.name }}</el-descriptions-item>
          <el-descriptions-item label="套餐">{{ setmeal.name }}</el-descriptions-item>
          <el-descriptions-item label="套餐价格">{{ formatPrice(setmeal.price) }}</el-descriptions-item>
          <el-descriptions-item label="预约日期">{{ draft.orderDate }}</el-descriptions-item>
        </el-descriptions>

        <el-alert
          class="tips"
          title="温馨提示"
          type="info"
          :closable="false"
          description="请按预约时间准时到达，部分项目需空腹。如需改期请先取消预约后重新选择。"
        />

        <div class="actions">
          <el-button @click="router.back()">返回修改</el-button>
          <el-button type="primary" class="btn-primary" :loading="submitting" @click="submitOrder">
            确认提交预约
          </el-button>
        </div>
      </div>
    </div>
  </UserLayout>
</template>

<script setup>
import { onMounted, ref } from 'vue'
import { useRouter } from 'vue-router'
import { ElMessage } from 'element-plus'
import UserLayout from '@/layouts/UserLayout.vue'
import PageBanner from '@/components/PageBanner.vue'
import LoadingBlock from '@/components/LoadingBlock.vue'
import EmptyState from '@/components/EmptyState.vue'
import { getHospitalById } from '@/api/hospital'
import { createOrder } from '@/api/order'
import { getSetmealDetail } from '@/api/setmeal'
import { getCurrentUser } from '@/utils/auth'
import { formatPrice, formatSex } from '@/utils/format'
import { getBookingDraft, removeBookingDraft } from '@/utils/storage'

const router = useRouter()
const loading = ref(true)
const submitting = ref(false)
const draft = ref(null)
const user = ref(null)
const hospital = ref(null)
const setmeal = ref(null)

onMounted(async () => {
  draft.value = getBookingDraft()
  user.value = getCurrentUser()
  if (!draft.value || !user.value) {
    loading.value = false
    return
  }
  try {
    const [hospitalData, setmealData] = await Promise.all([
      getHospitalById(draft.value.hpId),
      getSetmealDetail(draft.value.smId)
    ])
    hospital.value = hospitalData
    setmeal.value = setmealData.setmeal
  } catch {
    hospital.value = null
    setmeal.value = null
  } finally {
    loading.value = false
  }
})

async function submitOrder() {
  if (submitting.value) return
  submitting.value = true
  try {
    await createOrder({
      orderDate: draft.value.orderDate,
      userId: user.value.userId,
      hpId: draft.value.hpId,
      smId: draft.value.smId
    })
    removeBookingDraft()
    ElMessage.success('预约成功')
    router.push('/orders')
  } finally {
    submitting.value = false
  }
}
</script>

<style scoped>
.confirm-card {
  padding: 28px;
  max-width: 720px;
  margin: 0 auto;
}

.tips {
  margin: 24px 0;
}

.actions {
  display: flex;
  justify-content: flex-end;
  gap: 12px;
}
</style>
