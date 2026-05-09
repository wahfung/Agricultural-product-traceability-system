<template>
  <div class="admin-container">
    <div class="page-header">
      <h1>用户管理</h1>
    </div>
    <div v-loading="loading" class="page-content">
      <el-table
        v-if="users.length > 0"
        :data="users"
        stripe
        border
        style="width: 100%"
      >
        <el-table-column prop="id" label="ID" width="80" />
        <el-table-column prop="username" label="用户名" min-width="120" />
        <el-table-column prop="nickname" label="昵称" min-width="120" />
        <el-table-column label="角色" width="120" align="center">
          <template #default="{ row }">
            <el-tag :type="roleTagType(row.role)" size="small">
              {{ roleLabel(row.role) }}
            </el-tag>
          </template>
        </el-table-column>
        <el-table-column prop="createdAt" label="创建时间" width="170" />
        <el-table-column label="操作" width="100" align="center">
          <template #default="{ row }">
            <el-popconfirm
              v-if="!isSelf(row.id)"
              title="确定删除该用户？"
              @confirm="handleDelete(row.id)"
            >
              <template #reference>
                <el-button type="danger" text size="small">删除</el-button>
              </template>
            </el-popconfirm>
            <span v-else class="self-label">当前用户</span>
          </template>
        </el-table-column>
      </el-table>
      <el-empty v-else-if="!loading" description="暂无用户数据" />
    </div>
    <div v-if="total > 0" class="page-pagination">
      <el-pagination
        v-model:current-page="page"
        :page-size="pageSize"
        :total="total"
        layout="prev, pager, next"
        background
        @current-change="fetchData"
      />
    </div>
  </div>
</template>

<script setup>
import { ref, onMounted } from 'vue'
import { ElMessage } from 'element-plus'
import { getUsers, deleteUser } from '../../api/admin'
import { useUserStore } from '../../store/user'

const userStore = useUserStore()
const users = ref([])
const loading = ref(false)
const page = ref(1)
const pageSize = 10
const total = ref(0)

const ROLE_TAG_MAP = {
  ADMIN: 'danger',
  FARMER: 'success',
  LOGISTICS: 'warning',
  USER: 'info'
}

const ROLE_LABEL_MAP = {
  ADMIN: '管理员',
  FARMER: '农户',
  LOGISTICS: '物流',
  USER: '普通用户'
}

function roleTagType(role) {
  return ROLE_TAG_MAP[role] || 'info'
}

function roleLabel(role) {
  return ROLE_LABEL_MAP[role] || role
}

function isSelf(id) {
  return userStore.user?.id === id
}

async function fetchData() {
  loading.value = true
  try {
    const res = await getUsers(page.value, pageSize)
    users.value = [...(res.data || [])]
    total.value = res.total || 0
  } catch (error) {
    ElMessage.error('获取用户列表失败')
  } finally {
    loading.value = false
  }
}

async function handleDelete(id) {
  try {
    await deleteUser(id)
    ElMessage.success('删除成功')
    fetchData()
  } catch (error) {
    ElMessage.error('删除失败')
  }
}

onMounted(() => {
  fetchData()
})
</script>

<style scoped>
.admin-container {
  max-width: 1200px;
  margin: 0 auto;
  padding: 20px;
}

.page-header {
  display: flex;
  align-items: center;
  justify-content: space-between;
  margin-bottom: 20px;
}

.page-header h1 {
  margin: 0;
  font-size: 22px;
  color: #303133;
}

.page-content {
  min-height: 300px;
}

.page-pagination {
  display: flex;
  justify-content: center;
  margin-top: 20px;
}

.self-label {
  font-size: 12px;
  color: #909399;
}
</style>
