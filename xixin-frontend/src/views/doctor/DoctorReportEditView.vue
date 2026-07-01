<template>
  <DoctorLayout>
    <div class="page-container">
      <h1 class="page-title">录入体检报告</h1>
      <p class="page-subtitle">订单号：{{ orderId }}</p>

      <LoadingBlock v-if="loading" text="加载报告中..." />
      <EmptyState v-else-if="!report" title="无法加载报告" description="请确认订单状态后重试">
        <el-button @click="router.push('/doctor/orders')">返回订单列表</el-button>
      </EmptyState>
      <div v-else>
        <div class="summary card">
          <el-descriptions :column="3" border>
            <el-descriptions-item label="体检人">{{ report.orderDetail?.user?.realName }}</el-descriptions-item>
            <el-descriptions-item label="手机号">{{ report.orderDetail?.user?.userId }}</el-descriptions-item>
            <el-descriptions-item label="体检日期">{{ formatDate(report.orderDetail?.order?.orderDate) }}</el-descriptions-item>
            <el-descriptions-item label="医院">{{ report.orderDetail?.hospital?.name }}</el-descriptions-item>
            <el-descriptions-item label="套餐">{{ report.orderDetail?.setmeal?.name }}</el-descriptions-item>
          </el-descriptions>
        </div>

        <div v-for="group in report.items" :key="group.report.cirId" class="check-group card">
          <h3>{{ group.report.ciName }}</h3>
          <div v-for="detail in group.details" :key="detail.cidrId" class="detail-row">
            <div class="detail-label">
              <span>{{ detail.name }}</span>
              <small>
                正常范围：{{ formatRange(detail.minrange, detail.maxrange, detail.unit, detail.normalValue, detail.normalValueString) }}
                <template v-if="detail.unit"> · 单位：{{ detail.unit }}</template>
              </small>
            </div>
            <div class="detail-input">
              <el-input-number
                v-if="detail.type === 1"
                v-model="formMap[detail.cidrId].value"
                :controls="false"
                placeholder="请输入数值"
                style="width: 160px"
              />
              <el-input
                v-else-if="detail.type === 2 || detail.type === 3 || detail.type === 5"
                v-model="formMap[detail.cidrId].value"
                placeholder="请输入"
                style="width: 200px"
              />
              <el-input
                v-else-if="detail.type === 4"
                v-model="formMap[detail.cidrId].value"
                type="textarea"
                :rows="2"
                placeholder="请输入描述"
                style="width: 100%"
              />
              <el-input v-else v-model="formMap[detail.cidrId].value" placeholder="请输入" style="width: 200px" />

              <el-select
                v-if="detail.type === 5"
                v-model="formMap[detail.cidrId].isError"
                placeholder="结果"
                style="width: 100px; margin-left: 8px"
              >
                <el-option label="正常" :value="0" />
                <el-option label="异常" :value="1" />
              </el-select>

              <el-tag
                v-if="detail.type !== 5 && formMap[detail.cidrId].isError != null"
                :type="formMap[detail.cidrId].isError === 1 ? 'danger' : 'success'"
                style="margin-left: 8px"
              >
                {{ formMap[detail.cidrId].isError === 1 ? '异常' : '正常' }}
              </el-tag>
            </div>
          </div>
        </div>

        <div class="actions card">
          <el-button type="primary" class="btn-primary" :loading="saving" @click="saveDetails">保存检查数据</el-button>
        </div>

        <div class="complete-section card">
          <h3>总检结论</h3>
          <div v-for="(item, index) in overallForm" :key="index" class="overall-row">
            <el-input v-model="item.title" placeholder="标题，如：体检结论" style="margin-bottom: 8px" />
            <el-input v-model="item.content" type="textarea" :rows="3" placeholder="内容" />
            <el-button v-if="overallForm.length > 1" type="danger" link @click="overallForm.splice(index, 1)">
              删除
            </el-button>
          </div>
          <el-button link type="primary" @click="overallForm.push({ title: '', content: '' })">+ 添加结论</el-button>
          <div class="complete-actions">
            <el-button @click="router.push('/doctor/orders')">返回</el-button>
            <el-button type="success" :loading="completing" @click="handleComplete">完成报告并归档</el-button>
          </div>
        </div>
      </div>
    </div>
  </DoctorLayout>
</template>

<script setup>
import { onMounted, reactive, ref } from 'vue'
import { useRoute, useRouter } from 'vue-router'
import { ElMessage, ElMessageBox } from 'element-plus'
import DoctorLayout from '@/layouts/DoctorLayout.vue'
import LoadingBlock from '@/components/LoadingBlock.vue'
import EmptyState from '@/components/EmptyState.vue'
import { completeReport, getReportByOrderId, initializeReport, updateReportDetails } from '@/api/report'
import { formatDate, formatRange } from '@/utils/format'

const route = useRoute()
const router = useRouter()
const orderId = Number(route.params.orderId)
const loading = ref(true)
const saving = ref(false)
const completing = ref(false)
const report = ref(null)
const formMap = reactive({})
const overallForm = ref([{ title: '体检结论', content: '' }, { title: '健康建议', content: '' }])

onMounted(loadReport)

async function loadReport() {
  loading.value = true
  try {
    try {
      report.value = await initializeReport(orderId)
    } catch {
      report.value = await getReportByOrderId(orderId)
    }
    initFormMap()
    if (report.value.overallResults?.length) {
      overallForm.value = report.value.overallResults.map((item) => ({
        title: item.title,
        content: item.content || ''
      }))
    }
  } catch {
    report.value = null
  } finally {
    loading.value = false
  }
}

function initFormMap() {
  report.value?.items?.forEach((group) => {
    group.details?.forEach((detail) => {
      formMap[detail.cidrId] = {
        value: detail.value ?? '',
        isError: detail.isError ?? null
      }
    })
  })
}

function buildDetailPayload() {
  const details = []
  report.value.items.forEach((group) => {
    group.details.forEach((detail) => {
      const form = formMap[detail.cidrId]
      const payload = {
        cidrId: detail.cidrId,
        value: form.value != null ? String(form.value) : ''
      }
      if (detail.type === 5 && form.isError != null) {
        payload.isError = form.isError
      }
      details.push(payload)
    })
  })
  return details
}

async function saveDetails() {
  saving.value = true
  try {
    report.value = await updateReportDetails(orderId, { details: buildDetailPayload() })
    initFormMap()
    ElMessage.success('检查数据已保存')
  } finally {
    saving.value = false
  }
}

async function handleComplete() {
  const validResults = overallForm.value.filter((item) => item.title?.trim())
  if (!validResults.length) {
    ElMessage.warning('请至少填写一条总检结论')
    return
  }
  await ElMessageBox.confirm('完成后订单将归档，确认继续吗？', '完成报告', {
    type: 'warning',
    confirmButtonText: '确认完成',
    cancelButtonText: '取消'
  })
  completing.value = true
  try {
    report.value = await updateReportDetails(orderId, { details: buildDetailPayload() })
    initFormMap()
    await completeReport(orderId, {
      overallResults: validResults.map((item) => ({
        title: item.title.trim(),
        content: item.content || ''
      }))
    })
    ElMessage.success('报告已完成并归档')
    router.push('/doctor/orders')
  } finally {
    completing.value = false
  }
}
</script>

<style scoped>
.summary,
.check-group,
.actions,
.complete-section {
  padding: 24px;
  margin-bottom: 20px;
}

.check-group h3 {
  margin: 0 0 16px;
  color: var(--color-primary);
}

.detail-row {
  display: grid;
  grid-template-columns: 1fr 1.2fr;
  gap: 16px;
  padding: 14px 0;
  border-bottom: 1px solid var(--color-border);
  align-items: start;
}

.detail-row:last-child {
  border-bottom: none;
}

.detail-label {
  display: flex;
  flex-direction: column;
  gap: 4px;
}

.detail-label small {
  color: var(--color-text-secondary);
  font-size: 12px;
}

.detail-input {
  display: flex;
  align-items: center;
  flex-wrap: wrap;
  gap: 8px;
}

.overall-row {
  margin-bottom: 16px;
  padding-bottom: 12px;
  border-bottom: 1px dashed var(--color-border);
}

.complete-section h3 {
  margin: 0 0 16px;
}

.complete-actions {
  display: flex;
  justify-content: flex-end;
  gap: 12px;
  margin-top: 20px;
}

@media (max-width: 768px) {
  .detail-row {
    grid-template-columns: 1fr;
  }
}
</style>
