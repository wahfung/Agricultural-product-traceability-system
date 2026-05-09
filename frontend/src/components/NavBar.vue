<template>
  <div class="sidebar">
    <div class="sidebar-logo">
      <span class="logo-text">农产品溯源</span>
    </div>
    <el-menu
      :default-active="activeIndex"
      class="sidebar-menu"
      background-color="#1d1e1f"
      text-color="#bfcbd9"
      active-text-color="#409eff"
      router
    >
      <el-menu-item index="/home">
        <el-icon><HomeFilled /></el-icon>
        <span>首页</span>
      </el-menu-item>
      <el-menu-item index="/trace">
        <el-icon><Search /></el-icon>
        <span>溯源查询</span>
      </el-menu-item>
      <el-menu-item v-if="showFarmer" index="/farmer">
        <el-icon><Crop /></el-icon>
        <span>农户中心</span>
      </el-menu-item>
      <el-menu-item v-if="showLogistics" index="/logistics">
        <el-icon><Van /></el-icon>
        <span>物流中心</span>
      </el-menu-item>
      <el-sub-menu v-if="isAdmin" index="admin">
        <template #title>
          <el-icon><Setting /></el-icon>
          <span>系统管理</span>
        </template>
        <el-menu-item index="/admin/users">用户管理</el-menu-item>
        <el-menu-item index="/admin/products">商品管理</el-menu-item>
        <el-menu-item index="/admin/logistics">物流管理</el-menu-item>
      </el-sub-menu>
    </el-menu>
    <div class="sidebar-footer">
      <template v-if="userStore.isLoggedIn">
        <div class="user-info">
          <el-icon><User /></el-icon>
          <span class="nickname">{{ userStore.user?.nickname || userStore.username }}</span>
        </div>
        <el-button type="danger" text size="small" @click="handleLogout">退出</el-button>
      </template>
      <template v-else>
        <el-button type="primary" text @click="$router.push('/login')">登录</el-button>
      </template>
    </div>
  </div>
</template>

<script setup>
import { computed } from 'vue'
import { useRoute, useRouter } from 'vue-router'
import { HomeFilled, Search, Crop, Van, Setting, User } from '@element-plus/icons-vue'
import { useUserStore } from '../store/user'

const route = useRoute()
const router = useRouter()
const userStore = useUserStore()

const activeIndex = computed(() => route.path)
const userRole = computed(() => userStore.role)

const showFarmer = computed(() =>
  ['FARMER', 'ADMIN'].includes(userRole.value)
)

const showLogistics = computed(() =>
  ['LOGISTICS', 'ADMIN'].includes(userRole.value)
)

const isAdmin = computed(() => userRole.value === 'ADMIN')

function handleLogout() {
  userStore.logout()
  router.push('/login')
}
</script>

<style scoped>
.sidebar {
  position: fixed;
  top: 0;
  left: 0;
  bottom: 0;
  width: 220px;
  background-color: #1d1e1f;
  display: flex;
  flex-direction: column;
  z-index: 100;
}

.sidebar-logo {
  height: 60px;
  display: flex;
  align-items: center;
  justify-content: center;
  border-bottom: 1px solid #333;
}

.logo-text {
  font-size: 18px;
  font-weight: 700;
  color: #409eff;
  letter-spacing: 2px;
}

.sidebar-menu {
  flex: 1;
  border-right: none;
  overflow-y: auto;
}

.sidebar-footer {
  padding: 12px 16px;
  border-top: 1px solid #333;
  display: flex;
  align-items: center;
  justify-content: space-between;
}

.user-info {
  display: flex;
  align-items: center;
  gap: 6px;
  color: #bfcbd9;
  font-size: 13px;
  overflow: hidden;
}

.nickname {
  overflow: hidden;
  text-overflow: ellipsis;
  white-space: nowrap;
}
</style>
