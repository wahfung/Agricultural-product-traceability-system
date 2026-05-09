<template>
  <div class="admin-container">
    <div class="page-header">
      <h1>物流管理</h1>
    </div>
    <div v-loading="loading" class="page-content">
      <el-table
        v-if="records.length > 0"
        :data="records"
        stripe
        border
        style="width: 100%"
      >
        <el-table-column prop="id" label="ID" width="80" />
        <el-table-column prop="traceCode" label="溯源码" min-width="140" />
        <el-table-column prop="company" label="物流公司" width="140" />
        <el-table-column label="状态" width="100" align="center">
          <template #default="{ row }">
            <el-tag :type="statusTagType(row.status)" size="small">{{ row.status }}</el-tag>
          </template>
        </el-table-column>
        <el-table-column prop="location" label="地点" min-width="120" />
        <el-table-column prop="description" label="描述" min-width="140" show-overflow-tooltip />
        <el-table-column prop="operatorId" label="操作员ID" width="90" />
        <el-table-column prop="createdAt" label="创建时间" width="170" />
        <el-table-column label="操作" width="100" align="center">
          <template #default="{ row }">
            <el-popconfirm title="确定删除该记录？" @confirm="handleDelete(row.id)">
              <template #reference>
                <el-button type="danger" text size="small">删除</el-button>
              </template>
            </el-popconfirm>
          </template>
        </el-table-column>
      </el-table>
      <el-empty v-else-if="!loading" description="暂无物流数据" />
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
import { getLogistics, deleteLogistics } from '../../api/admin'

const records = ref([])
const loading = ref(false)
const page = ref(1)
const pageSize = 10
const total = ref(0)

const STATUS_TAG_MAP = {
  '已发货': 'info',
  '运输中': 'warning',
  '已送达': 'success'
}

function statusTagType(status) {
  return STATUS_TAG_MAP[status] || 'info'
}

async function fetchData() {
  loading.value = true
  try {
    const res = await getLogistics(page.value, pageSize)
    records.value = [...(res.data || [])]
    total.value = res.total || 0
  } catch (error) {
    ElMessage.error('获取物流列表失败')
  } finally {
    loading.value = false
  }
}

async function handleDelete(id) {
  try {
    await deleteLogistics(id)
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
</style>
