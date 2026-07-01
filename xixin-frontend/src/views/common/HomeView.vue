<template>
  <UserLayout>
    <section class="hero">
      <img :src="images.yuyue" alt="体检预约" class="hero-bg" />
      <div class="hero-overlay">
        <div class="page-container hero-content">
          <h1>专业体检，从健康管理开始</h1>
          <p>熙心健康为您提供专业、便捷、可信赖的体检预约服务</p>
          <div class="hero-actions">
            <el-button type="primary" size="large" class="btn-primary" @click="router.push('/hospitals')">
              立即预约
            </el-button>
            <el-button size="large" plain @click="goOrders">查看我的预约</el-button>
          </div>
        </div>
      </div>
    </section>

    <section class="page-container section">
      <h2 class="section-title">快捷预约</h2>
      <div class="quick-grid">
        <div class="quick-card card" @click="router.push('/hospitals')">
          <img :src="images.benrenyuyue" alt="本人预约" />
          <h3>本人预约</h3>
          <p>选择医院与套餐，快速完成体检预约</p>
        </div>
        <div class="quick-card card" @click="showFamilyTip">
          <img :src="images.jiashuyuyue" alt="家属预约" />
          <h3>家属预约</h3>
          <p>为家人安排健康体检（课程版本暂未开放）</p>
        </div>
      </div>
    </section>

    <section class="page-container section">
      <h2 class="section-title">正常营业医院</h2>
      <LoadingBlock v-if="loadingHospitals" />
      <EmptyState v-else-if="!hospitals.length" title="暂无营业医院" />
      <div v-else class="hospital-grid">
        <div
          v-for="hospital in hospitals"
          :key="hospital.hpId"
          class="hospital-card card"
          @click="router.push(`/hospitals/${hospital.hpId}`)"
        >
          <img :src="getHospitalImage(hospital.hpId, hospital.picture)" :alt="hospital.name" />
          <div class="hospital-body">
            <h3>{{ hospital.name }}</h3>
            <p><el-icon><Location /></el-icon>{{ hospital.address }}</p>
            <p><el-icon><Phone /></el-icon>{{ hospital.telephone }}</p>
            <p><el-icon><Clock /></el-icon>{{ hospital.businessHours }}</p>
          </div>
        </div>
      </div>
    </section>

    <section id="assessment" class="page-container section">
      <h2 class="section-title">健康评估</h2>
      <div class="assess-grid">
        <div
          v-for="(img, index) in images.assess"
          :key="index"
          class="assess-card card"
          @click="showAssessTip"
        >
          <img :src="img" :alt="`健康评估${index + 1}`" />
        </div>
      </div>
    </section>

    <section class="page-container section">
      <h2 class="section-title">健康资讯</h2>
      <div class="info-grid">
        <div v-for="(item, index) in infoList" :key="index" class="info-card card">
          <img :src="item.image" :alt="item.title" />
          <div class="info-body">
            <h3>{{ item.title }}</h3>
            <p>{{ item.summary }}</p>
          </div>
        </div>
      </div>
    </section>

    <section class="page-container section">
      <h2 class="section-title">专业医师团队</h2>
      <div class="doctor-grid">
        <div v-for="(img, index) in images.doctors" :key="index" class="doctor-card card">
          <img :src="img" alt="专业体检医师" />
          <h4>专业体检医师</h4>
          <p>体检咨询 · 健康管理 · 报告解读</p>
        </div>
      </div>
    </section>

    <section class="report-banner" @click="goReports">
      <img :src="images.report" alt="报告服务" />
      <div class="report-overlay">
        <h2>在线查看体检报告</h2>
        <p>体检完成后，随时查看详细报告与健康建议</p>
      </div>
    </section>

    <section class="page-container section tips-section">
      <h2 class="section-title">温馨提示</h2>
      <div class="tips-card card">
        <img :src="images.tips" alt="温馨提示" />
        <ul>
          <li>体检前一天请保持清淡饮食，避免饮酒和剧烈运动。</li>
          <li>部分项目需空腹，建议体检当天早晨禁食禁水。</li>
          <li>请携带有效身份证件，按预约时间准时到达。</li>
          <li>如有特殊情况需改期，请提前取消并重新预约。</li>
        </ul>
      </div>
    </section>
  </UserLayout>
</template>

<script setup>
import { onMounted, ref } from 'vue'
import { useRouter } from 'vue-router'
import { ElMessage } from 'element-plus'
import { Location, Phone, Clock } from '@element-plus/icons-vue'
import UserLayout from '@/layouts/UserLayout.vue'
import LoadingBlock from '@/components/LoadingBlock.vue'
import EmptyState from '@/components/EmptyState.vue'
import { getHospitals } from '@/api/hospital'
import { isUserLoggedIn } from '@/utils/auth'
import { getHospitalImage, images } from '@/utils/image'

const router = useRouter()
const hospitals = ref([])
const loadingHospitals = ref(true)

const infoList = [
  {
    image: images.info[0],
    title: '定期体检，守护健康',
    summary: '建议成年人每年至少进行一次全面体检，及早发现潜在健康风险。'
  },
  {
    image: images.info[1],
    title: '科学饮食与运动',
    summary: '均衡膳食、适量运动是维持身体健康的重要基础，配合体检效果更佳。'
  }
]

onMounted(async () => {
  try {
    hospitals.value = await getHospitals({ state: 1 })
  } catch {
    hospitals.value = []
  } finally {
    loadingHospitals.value = false
  }
})

function goOrders() {
  router.push(isUserLoggedIn() ? '/orders' : '/login')
}

function goReports() {
  router.push(isUserLoggedIn() ? '/reports' : '/login')
}

function showFamilyTip() {
  ElMessage.info('当前课程版本暂未开放家属预约')
}

function showAssessTip() {
  ElMessage.info('该健康评估功能正在建设中')
}
</script>

<style scoped>
.hero {
  position: relative;
  min-height: 420px;
  overflow: hidden;
}

.hero-bg {
  width: 100%;
  height: 420px;
  object-fit: cover;
  display: block;
}

.hero-overlay {
  position: absolute;
  inset: 0;
  background: linear-gradient(90deg, rgba(26, 171, 138, 0.85), rgba(74, 159, 212, 0.55));
  display: flex;
  align-items: center;
}

.hero-content {
  color: #fff;
}

.hero-content h1 {
  margin: 0 0 12px;
  font-size: 40px;
}

.hero-content p {
  margin: 0 0 24px;
  font-size: 18px;
  opacity: 0.95;
}

.hero-actions {
  display: flex;
  gap: 12px;
  flex-wrap: wrap;
}

.section {
  padding-top: 48px;
  padding-bottom: 16px;
}

.section-title {
  margin: 0 0 24px;
  font-size: 26px;
  color: var(--color-text);
  text-align: center;
}

.quick-grid,
.hospital-grid,
.assess-grid,
.info-grid,
.doctor-grid {
  display: grid;
  gap: 20px;
}

.quick-grid {
  grid-template-columns: repeat(2, 1fr);
}

.quick-card {
  padding: 24px;
  text-align: center;
  cursor: pointer;
}

.quick-card img {
  width: 80px;
  height: 80px;
  object-fit: contain;
  margin-bottom: 12px;
}

.quick-card h3 {
  margin: 0 0 8px;
}

.quick-card p {
  margin: 0;
  color: var(--color-text-secondary);
  font-size: 14px;
}

.hospital-grid {
  grid-template-columns: repeat(auto-fill, minmax(320px, 1fr));
}

.hospital-card {
  overflow: hidden;
  cursor: pointer;
}

.hospital-card img {
  width: 100%;
  height: 180px;
  object-fit: cover;
}

.hospital-body {
  padding: 16px;
}

.hospital-body h3 {
  margin: 0 0 10px;
}

.hospital-body p {
  margin: 0 0 6px;
  font-size: 14px;
  color: var(--color-text-secondary);
  display: flex;
  align-items: center;
  gap: 6px;
}

.assess-grid {
  grid-template-columns: repeat(auto-fill, minmax(160px, 1fr));
}

.assess-card {
  overflow: hidden;
  cursor: pointer;
}

.assess-card img {
  width: 100%;
  height: 120px;
  object-fit: cover;
}

.info-grid {
  grid-template-columns: repeat(auto-fill, minmax(320px, 1fr));
}

.info-card {
  overflow: hidden;
}

.info-card img {
  width: 100%;
  height: 160px;
  object-fit: cover;
}

.info-body {
  padding: 16px;
}

.info-body h3 {
  margin: 0 0 8px;
}

.info-body p {
  margin: 0;
  color: var(--color-text-secondary);
  font-size: 14px;
}

.doctor-grid {
  grid-template-columns: repeat(auto-fill, minmax(140px, 1fr));
}

.doctor-card {
  padding: 16px;
  text-align: center;
}

.doctor-card img {
  width: 80px;
  height: 80px;
  border-radius: 50%;
  object-fit: cover;
  margin-bottom: 10px;
}

.doctor-card h4 {
  margin: 0 0 6px;
  font-size: 14px;
}

.doctor-card p {
  margin: 0;
  font-size: 12px;
  color: var(--color-text-secondary);
}

.report-banner {
  position: relative;
  margin: 48px 0 0;
  cursor: pointer;
  overflow: hidden;
}

.report-banner img {
  width: 100%;
  height: 220px;
  object-fit: cover;
  display: block;
}

.report-overlay {
  position: absolute;
  inset: 0;
  background: rgba(26, 171, 138, 0.72);
  color: #fff;
  display: flex;
  flex-direction: column;
  align-items: center;
  justify-content: center;
  text-align: center;
  padding: 20px;
}

.report-overlay h2 {
  margin: 0 0 8px;
}

.report-overlay p {
  margin: 0;
}

.tips-card {
  display: grid;
  grid-template-columns: 280px 1fr;
  gap: 24px;
  padding: 24px;
  align-items: center;
}

.tips-card img {
  width: 100%;
  max-height: 200px;
  object-fit: contain;
}

.tips-card ul {
  margin: 0;
  padding-left: 20px;
  color: var(--color-text-secondary);
}

.tips-card li {
  margin-bottom: 8px;
}

@media (max-width: 768px) {
  .hero-content h1 {
    font-size: 28px;
  }

  .quick-grid {
    grid-template-columns: 1fr;
  }

  .tips-card {
    grid-template-columns: 1fr;
  }
}
</style>
