<template>
  <div class="logistics-container">
    <div class="page-header">
      <h1>物流中心 - 物流记录</h1>
      <el-button type="primary" @click="dialogVisible = true">添加物流</el-button>
    </div>
    <div v-loading="loading" class="page-content">
      <el-table
        v-if="records.length > 0"
        :data="records"
        stripe
        border
        style="width: 100%"
      >
        <el-table-column prop="traceCode" label="溯源码" min-width="140" />
        <el-table-column prop="company" label="物流公司" width="140" />
        <el-table-column label="状态" width="100" align="center">
          <template #default="{ row }">
            <el-tag :type="statusTagType(row.status)" size="small">{{ row.status }}</el-tag>
          </template>
        </el-table-column>
        <el-table-column prop="location" label="地点" min-width="140" />
        <el-table-column prop="description" label="描述" min-width="140" show-overflow-tooltip />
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
      <el-empty v-else-if="!loading" description="暂无物流记录" />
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

    <el-dialog v-model="dialogVisible" title="添加物流" width="560px" @close="resetForm">
      <el-form ref="addFormRef" :model="addForm" :rules="addRules" label-width="90px">
        <el-form-item label="溯源码" prop="traceCode">
          <el-input v-model="addForm.traceCode" placeholder="请输入溯源码" />
        </el-form-item>
        <el-form-item label="物流公司" prop="company">
          <el-input v-model="addForm.company" placeholder="请输入物流公司" />
        </el-form-item>
        <el-form-item label="状态" prop="status">
          <el-select v-model="addForm.status" placeholder="请选择状态" style="width: 100%">
            <el-option label="已发货" value="已发货" />
            <el-option label="运输中" value="运输中" />
            <el-option label="已送达" value="已送达" />
          </el-select>
        </el-form-item>
        <el-form-item label="地点" prop="location">
          <el-input v-model="addForm.location" placeholder="请输入地点" />
        </el-form-item>
        <el-form-item label="描述">
          <el-input v-model="addForm.description" type="textarea" :rows="3" placeholder="请输入描述" />
        </el-form-item>
      </el-form>
      <template #footer>
        <el-button @click="dialogVisible = false">取消</el-button>
        <el-button type="primary" :loading="submitting" @click="handleAdd">确定</el-button>
      </template>
    </el-dialog>
  </div>
</template>

<script setup>
import { ref, reactive, onMounted } from 'vue'
import { ElMessage } from 'element-plus'
import { getLogisticsList, addLogistics, deleteLogistics } from '../api/logistics'

const records = ref([])
const loading = ref(false)
const page = ref(1)
const pageSize = 10
const total = ref(0)
const dialogVisible = ref(false)
const submitting = ref(false)
const addFormRef = ref(null)

const addForm = reactive({
  traceCode: '',
  company: '',
  status: '',
  location: '',
  description: ''
})

const addRules = {
  traceCode: [{ required: true, message: '请输入溯源码', trigger: 'blur' }],
  company: [{ required: true, message: '请输入物流公司', trigger: 'blur' }],
  status: [{ required: true, message: '请选择状态', trigger: 'change' }],
  location: [{ required: true, message: '请输入地点', trigger: 'blur' }]
}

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
    const res = await getLogisticsList(page.value, pageSize)
    records.value = [...(res.data || [])]
    total.value = res.total || 0
  } catch (error) {
    ElMessage.error('获取物流列表失败')
  } finally {
    loading.value = false
  }
}

async function handleAdd() {
  try {
    await addFormRef.value.validate()
  } catch {
    return
  }

  submitting.value = true
  try {
    await addLogistics({ ...addForm })
    ElMessage.success('添加成功')
    dialogVisible.value = false
    fetchData()
  } catch (error) {
    ElMessage.error(error.message || '添加失败')
  } finally {
    submitting.value = false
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

function resetForm() {
  Object.assign(addForm, {
    traceCode: '',
    company: '',
    status: '',
    location: '',
    description: ''
  })
  addFormRef.value?.resetFields()
}

onMounted(() => {
  fetchData()
})
</script>

<style scoped>
.logistics-container {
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
