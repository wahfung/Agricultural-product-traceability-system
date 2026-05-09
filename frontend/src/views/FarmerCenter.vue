<template>
  <div class="farmer-container">
    <div class="page-header">
      <h1>农户中心 - 我的商品</h1>
      <el-button type="primary" @click="dialogVisible = true">添加商品</el-button>
    </div>
    <div v-loading="loading" class="page-content">
      <el-table
        v-if="products.length > 0"
        :data="products"
        stripe
        border
        style="width: 100%"
      >
        <el-table-column prop="name" label="商品名称" min-width="120" />
        <el-table-column prop="category" label="分类" width="100" />
        <el-table-column prop="origin" label="产地" width="120" />
        <el-table-column prop="produceDate" label="生产日期" width="120" />
        <el-table-column prop="traceCode" label="溯源码" min-width="140" />
        <el-table-column label="热门" width="80" align="center">
          <template #default="{ row }">
            <el-tag v-if="row.isHot" type="danger" size="small">热门</el-tag>
            <span v-else>-</span>
          </template>
        </el-table-column>
        <el-table-column label="操作" width="100" align="center">
          <template #default="{ row }">
            <el-popconfirm title="确定删除该商品？" @confirm="handleDelete(row.id)">
              <template #reference>
                <el-button type="danger" text size="small">删除</el-button>
              </template>
            </el-popconfirm>
          </template>
        </el-table-column>
      </el-table>
      <el-empty v-else-if="!loading" description="暂无商品数据" />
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

    <el-dialog v-model="dialogVisible" title="添加商品" width="560px" @close="resetForm">
      <el-form ref="addFormRef" :model="addForm" :rules="addRules" label-width="90px">
        <el-form-item label="商品名称" prop="name">
          <el-input v-model="addForm.name" placeholder="请输入商品名称" />
        </el-form-item>
        <el-form-item label="分类" prop="category">
          <el-input v-model="addForm.category" placeholder="请输入分类" />
        </el-form-item>
        <el-form-item label="产地" prop="origin">
          <el-input v-model="addForm.origin" placeholder="请输入产地" />
        </el-form-item>
        <el-form-item label="生产日期" prop="produceDate">
          <el-date-picker
            v-model="addForm.produceDate"
            type="date"
            placeholder="请选择生产日期"
            value-format="YYYY-MM-DD"
            style="width: 100%"
          />
        </el-form-item>
        <el-form-item label="保质期" prop="shelfLife">
          <el-input v-model="addForm.shelfLife" placeholder="例如：30天" />
        </el-form-item>
        <el-form-item label="描述">
          <el-input v-model="addForm.description" type="textarea" :rows="3" placeholder="请输入商品描述" />
        </el-form-item>
        <el-form-item label="热门商品">
          <el-switch v-model="addForm.isHot" />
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
import { getFarmerProducts, addProduct, deleteProduct } from '../api/product'

const products = ref([])
const loading = ref(false)
const page = ref(1)
const pageSize = 10
const total = ref(0)
const dialogVisible = ref(false)
const submitting = ref(false)
const addFormRef = ref(null)

const addForm = reactive({
  name: '',
  category: '',
  origin: '',
  produceDate: '',
  shelfLife: '',
  description: '',
  isHot: false
})

const addRules = {
  name: [{ required: true, message: '请输入商品名称', trigger: 'blur' }],
  category: [{ required: true, message: '请输入分类', trigger: 'blur' }],
  origin: [{ required: true, message: '请输入产地', trigger: 'blur' }],
  produceDate: [{ required: true, message: '请选择生产日期', trigger: 'change' }],
  shelfLife: [{ required: true, message: '请输入保质期', trigger: 'blur' }]
}

async function fetchData() {
  loading.value = true
  try {
    const res = await getFarmerProducts(page.value, pageSize)
    products.value = [...(res.data || [])]
    total.value = res.total || 0
  } catch (error) {
    ElMessage.error('获取商品列表失败')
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
    await addProduct({ ...addForm })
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
    await deleteProduct(id)
    ElMessage.success('删除成功')
    fetchData()
  } catch (error) {
    ElMessage.error('删除失败')
  }
}

function resetForm() {
  Object.assign(addForm, {
    name: '',
    category: '',
    origin: '',
    produceDate: '',
    shelfLife: '',
    description: '',
    isHot: false
  })
  addFormRef.value?.resetFields()
}

onMounted(() => {
  fetchData()
})
</script>

<style scoped>
.farmer-container {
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
