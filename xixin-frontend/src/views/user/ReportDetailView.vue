<template>
  <UserLayout>
    <PageBanner
      title="体检报告详情"
      subtitle="查看各项检查结果与健康建议"
      :breadcrumbs="[
        { label: '首页', path: '/' },
        { label: '体检报告', path: '/reports' },
        { label: '报告详情' }
      ]"
    />
    <div class="page-container">
      <LoadingBlock v-if="loading" />
      <EmptyState v-else-if="!report" title="报告不存在" description="该订单报告尚未生成或尚未归档">
        <el-button @click="router.push('/reports')">返回报告列表</el-button>
      </EmptyState>
      <div v-else>
        <div class="summary card">
          <el-descriptions title="基本信息" :column="2" border>
            <el-descriptions-item label="体检人">{{ report.orderDetail?.user?.realName }}</el-descriptions-item>
            <el-descriptions-item label="手机号">{{ report.orderDetail?.user?.userId }}</el-descriptions-item>
            <el-descriptions-item label="性别">{{ formatSex(report.orderDetail?.user?.sex) }}</el-descriptions-item>
            <el-descriptions-item label="体检日期">{{ formatDate(report.orderDetail?.order?.orderDate) }}</el-descriptions-item>
            <el-descriptions-item label="医院">{{ report.orderDetail?.hospital?.name }}</el-descriptions-item>
            <el-descriptions-item label="套餐">{{ report.orderDetail?.setmeal?.name }}</el-descriptions-item>
          </el-descriptions>
        </div>

        <div v-for="group in report.items" :key="group.report.cirId" class="check-group card">
          <h3>{{ group.report.ciName }}</h3>
          <el-table :data="group.details" stripe>
            <el-table-column prop="name" label="检查项目" min-width="140" />
            <el-table-column label="检查结果" min-width="120">
              <template #default="{ row }">
                <span :class="resultClass(row.isError)">{{ row.value || '未检测' }}</span>
              </template>
            </el-table-column>
            <el-table-column prop="unit" label="单位" width="80" />
            <el-table-column label="正常范围" min-width="160">
              <template #default="{ row }">
                {{ formatRange(row.minrange, row.maxrange, row.unit, row.normalValue, row.normalValueString) }}
              </template>
            </el-table-column>
            <el-table-column label="状态" width="100">
              <template #default="{ row }">
                <el-tag v-if="isNormal(row.isError)" type="success">正常</el-tag>
                <el-tag v-else-if="isAbnormal(row.isError)" type="danger">异常</el-tag>
                <el-tag v-else type="info">--</el-tag>
              </template>
            </el-table-column>
          </el-table>
        </div>

        <div v-if="report.overallResults?.length" class="overall card">
          <h3>总检结论与健康建议</h3>
          <div v-for="item in report.overallResults" :key="item.orId" class="overall-item">
            <h4>{{ item.title }}</h4>
            <p>{{ item.content || '暂无内容' }}</p>
          </div>
        </div>
        <EmptyState v-else title="暂无总检结论" description="医生尚未填写总检结论" />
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
import { getReportByOrderId } from '@/api/report'
import { formatDate, formatRange, formatSex, isAbnormal, isNormal } from '@/utils/format'

const route = useRoute()
const router = useRouter()
const report = ref(null)
const loading = ref(true)

onMounted(async () => {
  try {
    report.value = await getReportByOrderId(Number(route.params.orderId))
  } catch {
    report.value = null
  } finally {
    loading.value = false
  }
})

function resultClass(isError) {
  if (isAbnormal(isError)) return 'text-danger'
  if (isNormal(isError)) return 'text-success'
  return ''
}
</script>

<style scoped>
.summary,
.check-group,
.overall {
  padding: 24px;
  margin-bottom: 20px;
}

.check-group h3,
.overall h3 {
  margin: 0 0 16px;
  color: var(--color-primary);
}

.overall-item {
  padding: 12px 0;
  border-bottom: 1px solid var(--color-border);
}

.overall-item:last-child {
  border-bottom: none;
}

.overall-item h4 {
  margin: 0 0 6px;
}

.overall-item p {
  margin: 0;
  color: var(--color-text-secondary);
}
</style>
