<template>
  <UserLayout>
    <PageBanner
      title="选择预约日期"
      subtitle="请选择可预约的体检日期"
      :breadcrumbs="[
        { label: '首页', path: '/' },
        { label: '预约日期' }
      ]"
    />
    <div class="page-container">
      <LoadingBlock v-if="loading" text="加载日历中..." />
      <div v-else class="calendar-card card">
        <div class="calendar-header">
          <el-button :icon="ArrowLeft" circle @click="changeMonth(-1)" />
          <h2>{{ currentYear }} 年 {{ currentMonth }} 月</h2>
          <el-button :icon="ArrowRight" circle @click="changeMonth(1)" />
        </div>

        <div class="weekdays">
          <span v-for="day in weekDays" :key="day">{{ day }}</span>
        </div>

        <div class="calendar-grid">
          <div v-for="blank in leadingBlanks" :key="'b' + blank" class="day-cell empty" />
          <div
            v-for="day in calendarDays"
            :key="day.ymd"
            class="day-cell"
            :class="dayClass(day)"
            @click="selectDay(day)"
          >
            <span class="day-num">{{ day.dayNum }}</span>
            <span v-if="day.remainder != null" class="day-status">{{ dayStatusText(day) }}</span>
          </div>
        </div>

        <div class="legend">
          <span class="legend-item available">可预约</span>
          <span class="legend-item warning">名额紧张</span>
          <span class="legend-item full">已满</span>
          <span class="legend-item disabled">不可预约</span>
        </div>
      </div>
    </div>
  </UserLayout>
</template>

<script setup>
import { computed, onMounted, ref } from 'vue'
import { useRoute, useRouter } from 'vue-router'
import { ElMessage } from 'element-plus'
import { ArrowLeft, ArrowRight } from '@element-plus/icons-vue'
import UserLayout from '@/layouts/UserLayout.vue'
import PageBanner from '@/components/PageBanner.vue'
import LoadingBlock from '@/components/LoadingBlock.vue'
import { getCalendar } from '@/api/calendar'
import { setBookingDraft } from '@/utils/storage'

const route = useRoute()
const router = useRouter()
const loading = ref(true)
const calendarData = ref([])
const currentYear = ref(new Date().getFullYear())
const currentMonth = ref(new Date().getMonth() + 1)
const weekDays = ['日', '一', '二', '三', '四', '五', '六']

const hpId = computed(() => Number(route.query.hpId))
const smId = computed(() => Number(route.query.smId))

const calendarDays = computed(() =>
  calendarData.value.map((item) => ({
    ...item,
    dayNum: Number(item.ymd.split('-')[2])
  }))
)

const leadingBlanks = computed(() => {
  if (!calendarDays.value.length) return 0
  const first = calendarDays.value[0].ymd
  const date = new Date(first)
  return date.getDay()
})

onMounted(async () => {
  if (!hpId.value || !smId.value) {
    ElMessage.warning('缺少预约参数，请重新选择')
    router.replace('/hospitals')
    return
  }
  await loadCalendar()
})

async function loadCalendar() {
  loading.value = true
  try {
    calendarData.value = await getCalendar({
      hpId: hpId.value,
      year: currentYear.value,
      month: currentMonth.value
    })
  } catch {
    calendarData.value = []
  } finally {
    loading.value = false
  }
}

async function changeMonth(offset) {
  let month = currentMonth.value + offset
  let year = currentYear.value
  if (month < 1) {
    month = 12
    year -= 1
  } else if (month > 12) {
    month = 1
    year += 1
  }
  currentMonth.value = month
  currentYear.value = year
  await loadCalendar()
}

function dayClass(day) {
  if (!day.bookable) return 'disabled'
  if (day.remainder === 0) return 'full'
  if (day.remainder <= 3) return 'warning'
  return 'available'
}

function dayStatusText(day) {
  if (!day.bookable) return '不可预约'
  if (day.remainder === 0) return '已满'
  return `余${day.remainder}`
}

function selectDay(day) {
  if (!day.bookable) {
    ElMessage.warning('该日期不可预约')
    return
  }
  if (day.remainder === 0) {
    ElMessage.warning('该日期预约名额已满')
    return
  }
  setBookingDraft({
    hpId: hpId.value,
    smId: smId.value,
    orderDate: day.ymd
  })
  router.push('/order/confirm')
}
</script>

<style scoped>
.calendar-card {
  padding: 24px;
}

.calendar-header {
  display: flex;
  align-items: center;
  justify-content: center;
  gap: 20px;
  margin-bottom: 24px;
}

.calendar-header h2 {
  margin: 0;
  min-width: 180px;
  text-align: center;
}

.weekdays,
.calendar-grid {
  display: grid;
  grid-template-columns: repeat(7, 1fr);
  gap: 8px;
}

.weekdays {
  margin-bottom: 8px;
  text-align: center;
  font-weight: 600;
  color: var(--color-text-secondary);
}

.day-cell {
  min-height: 88px;
  border: 1px solid var(--color-border);
  border-radius: 10px;
  padding: 8px;
  display: flex;
  flex-direction: column;
  align-items: center;
  justify-content: center;
  cursor: pointer;
  transition: all 0.2s;
}

.day-cell.empty {
  border: none;
  cursor: default;
}

.day-cell.available {
  background: #f0faf6;
  border-color: #b7e4d4;
}

.day-cell.warning {
  background: #fdf6ec;
  border-color: #f3d19e;
}

.day-cell.full {
  background: #fef0f0;
  border-color: #fab6b6;
  cursor: not-allowed;
}

.day-cell.disabled {
  background: #f5f7fa;
  color: #c0c4cc;
  cursor: not-allowed;
}

.day-cell.available:hover,
.day-cell.warning:hover {
  transform: translateY(-2px);
  box-shadow: var(--shadow-sm);
}

.day-num {
  font-size: 18px;
  font-weight: 600;
}

.day-status {
  font-size: 12px;
  margin-top: 4px;
}

.legend {
  display: flex;
  gap: 16px;
  margin-top: 20px;
  flex-wrap: wrap;
}

.legend-item {
  font-size: 13px;
  padding-left: 16px;
  position: relative;
}

.legend-item::before {
  content: '';
  position: absolute;
  left: 0;
  top: 50%;
  transform: translateY(-50%);
  width: 10px;
  height: 10px;
  border-radius: 50%;
}

.legend-item.available::before { background: var(--color-success); }
.legend-item.warning::before { background: var(--color-warning); }
.legend-item.full::before { background: var(--color-danger); }
.legend-item.disabled::before { background: #c0c4cc; }

@media (max-width: 768px) {
  .day-cell {
    min-height: 64px;
    padding: 4px;
  }

  .day-num {
    font-size: 14px;
  }
}
</style>
