<template>
  <div class="home-container">
    <div class="home-header">
      <h1>热门农产品</h1>
      <p>为您推荐优质溯源农产品</p>
    </div>
    <div v-loading="loading" class="home-content">
      <el-row v-if="products.length > 0" :gutter="20">
        <el-col
          v-for="item in products"
          :key="item.id"
          :xs="24"
          :sm="12"
          :md="8"
          :lg="6"
        >
          <ProductCard :product="item" />
        </el-col>
      </el-row>
      <el-empty v-else-if="!loading" description="暂无热门商品" />
    </div>
    <div v-if="total > 0" class="home-pagination">
      <el-pagination
        v-model:current-page="page"
        :page-size="pageSize"
        :total="total"
        layout="prev, pager, next"
        background
        @current-change="fetchProducts"
      />
    </div>
  </div>
</template>

<script setup>
import { ref, onMounted } from 'vue'
import { ElMessage } from 'element-plus'
import { getHotProducts } from '../api/product'
import ProductCard from '../components/ProductCard.vue'

const products = ref([])
const loading = ref(false)
const page = ref(1)
const pageSize = 12
const total = ref(0)

async function fetchProducts() {
  loading.value = true
  try {
    const res = await getHotProducts(page.value, pageSize)
    products.value = [...(res.data || [])]
    total.value = res.total || 0
  } catch (error) {
    ElMessage.error('获取热门商品失败')
  } finally {
    loading.value = false
  }
}

onMounted(() => {
  fetchProducts()
})
</script>

<style scoped>
.home-container {
  max-width: 1200px;
  margin: 0 auto;
  padding: 20px;
}

.home-header {
  text-align: center;
  margin-bottom: 30px;
}

.home-header h1 {
  margin: 0 0 8px 0;
  font-size: 28px;
  color: #303133;
}

.home-header p {
  margin: 0;
  color: #909399;
  font-size: 14px;
}

.home-content {
  min-height: 300px;
}

.home-pagination {
  display: flex;
  justify-content: center;
  margin-top: 30px;
}
</style>
