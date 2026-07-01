<template>
  <footer class="app-footer">
    <div class="page-container footer-inner">
      <div class="footer-brand">
        <h3>熙心健康体检系统</h3>
        <p>健康体检预约服务 · 专业 · 便捷 · 可信赖</p>
      </div>
      <div class="footer-info">
        <p>客服热线：400-000-0000（演示）</p>
        <p>服务邮箱：service@xixin-health.demo</p>
        <p>课程项目说明：本系统为企业级 Web 开发实训项目，仅供学习使用。</p>
      </div>
      <div class="footer-copy">© {{ year }} 熙心健康体检系统</div>
    </div>
  </footer>
</template>

<script setup>
const year = new Date().getFullYear()
</script>

<style scoped>
.app-footer {
  background: #1f2933;
  color: rgba(255, 255, 255, 0.85);
  margin-top: auto;
}

.footer-inner {
  padding-top: 40px;
  padding-bottom: 24px;
}

.footer-brand h3 {
  margin: 0 0 8px;
  color: #fff;
}

.footer-brand p,
.footer-info p {
  margin: 0 0 6px;
  font-size: 14px;
}

.footer-info {
  margin: 20px 0;
}

.footer-copy {
  padding-top: 16px;
  border-top: 1px solid rgba(255, 255, 255, 0.12);
  font-size: 13px;
  color: rgba(255, 255, 255, 0.6);
}
</style>
