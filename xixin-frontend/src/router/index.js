import { createRouter, createWebHistory } from 'vue-router'
import { isDoctorLoggedIn, isUserLoggedIn } from '@/utils/auth'

const router = createRouter({
  history: createWebHistory(),
  scrollBehavior() {
    return { top: 0 }
  },
  routes: [
    {
      path: '/',
      name: 'home',
      component: () => import('@/views/common/HomeView.vue'),
      meta: { title: '首页' }
    },
    {
      path: '/login',
      name: 'user-login',
      component: () => import('@/views/user/UserLoginView.vue'),
      meta: { title: '用户登录', guestUser: true }
    },
    {
      path: '/register',
      name: 'user-register',
      component: () => import('@/views/user/UserRegisterView.vue'),
      meta: { title: '用户注册' }
    },
    {
      path: '/hospitals',
      name: 'hospitals',
      component: () => import('@/views/user/HospitalListView.vue'),
      meta: { title: '医院列表' }
    },
    {
      path: '/hospitals/:hpId',
      name: 'hospital-detail',
      component: () => import('@/views/user/HospitalDetailView.vue'),
      meta: { title: '医院详情' }
    },
    {
      path: '/setmeals',
      name: 'setmeals',
      component: () => import('@/views/user/SetmealListView.vue'),
      meta: { title: '套餐列表', requiresUser: true }
    },
    {
      path: '/setmeals/:smId',
      name: 'setmeal-detail',
      component: () => import('@/views/user/SetmealDetailView.vue'),
      meta: { title: '套餐详情', requiresUser: true }
    },
    {
      path: '/appointment',
      name: 'appointment',
      component: () => import('@/views/user/AppointmentView.vue'),
      meta: { title: '预约日期', requiresUser: true }
    },
    {
      path: '/order/confirm',
      name: 'order-confirm',
      component: () => import('@/views/user/OrderConfirmView.vue'),
      meta: { title: '订单确认', requiresUser: true }
    },
    {
      path: '/orders',
      name: 'orders',
      component: () => import('@/views/user/MyOrdersView.vue'),
      meta: { title: '我的预约', requiresUser: true }
    },
    {
      path: '/reports',
      name: 'reports',
      component: () => import('@/views/user/ReportListView.vue'),
      meta: { title: '体检报告', requiresUser: true }
    },
    {
      path: '/reports/:orderId',
      name: 'report-detail',
      component: () => import('@/views/user/ReportDetailView.vue'),
      meta: { title: '报告详情', requiresUser: true }
    },
    {
      path: '/doctor/login',
      name: 'doctor-login',
      component: () => import('@/views/doctor/DoctorLoginView.vue'),
      meta: { title: '医生登录', guestDoctor: true }
    },
    {
      path: '/doctor/orders',
      name: 'doctor-orders',
      component: () => import('@/views/doctor/DoctorOrdersView.vue'),
      meta: { title: '医生订单', requiresDoctor: true }
    },
    {
      path: '/doctor/reports/:orderId',
      name: 'doctor-report-edit',
      component: () => import('@/views/doctor/DoctorReportEditView.vue'),
      meta: { title: '录入体检报告', requiresDoctor: true }
    },
    {
      path: '/:pathMatch(.*)*',
      name: 'not-found',
      component: () => import('@/views/common/NotFoundView.vue'),
      meta: { title: '页面不存在' }
    }
  ]
})

router.beforeEach((to) => {
  document.title = to.meta.title
    ? `${to.meta.title} - 熙心健康体检系统`
    : '熙心健康体检系统'

  if (to.meta.requiresUser && !isUserLoggedIn()) {
    return { path: '/login', query: { redirect: to.fullPath } }
  }

  if (to.meta.requiresDoctor && !isDoctorLoggedIn()) {
    return { path: '/doctor/login', query: { redirect: to.fullPath } }
  }

  if (to.meta.guestUser && isUserLoggedIn()) {
    return { path: '/' }
  }

  if (to.meta.guestDoctor && isDoctorLoggedIn()) {
    return { path: '/doctor/orders' }
  }

  return true
})

export default router
