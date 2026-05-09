<template>
  <div class="admin-container">
    <div class="page-header">
      <h1>商品管理</h1>
    </div>
    <div v-loading="loading" class="page-content">
      <el-table
        v-if="products.length > 0"
        :data="products"
        stripe
        border
        style="width: 100%"
      >
        <el-table-column prop="id" label="ID" width="80" />
        <el-table-column prop="name" label="商品名称" min-width="120" />
        <el-table-column prop="category" label="分类" width="100" />
        <el-table-column prop="origin" label="产地" width="120" />
        <el-table-column prop="produceDate" label="生产日期" width="120" />
        <el-table-column prop="shelfLife" label="保质期" width="100" />
        <el-table-column prop="traceCode" label="溯源码" min-width="140" />
        <el-table-column label="热门" width="80" align="center">
          <template #default="{ row }">
            <el-tag v-if="row.isHot" type="danger" size="small">热门</el-tag>
            <span v-else>-</span>
          </template>
        </el-table-column>
        <el-table-column prop="farmerId" label="农户ID" width="80" />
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
  </div>
</template>

<script setup>
import { ref, onMounted } from 'vue'
import { ElMessage } from 'element-plus'
import { getProducts, deleteProduct } from '../../api/admin'

const products = ref([])
const loading = ref(false)
const page = ref(1)
const pageSize = 10
const total = ref(0)

async function fetchData() {
  loading.value = true
  try {
    const res = await getProducts(page.value, pageSize)
    products.value = [...(res.data || [])]
    total.value = res.total || 0
  } catch (error) {
    ElMessage.error('获取商品列表失败')
  } finally {
    loading.value = false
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
