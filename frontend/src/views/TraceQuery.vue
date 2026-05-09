<template>
  <div class="trace-container">
    <div class="trace-header">
      <h1>溯源查询</h1>
      <p>输入溯源码查询农产品全链路信息</p>
    </div>
    <div class="trace-search">
      <el-input
        v-model="traceCode"
        placeholder="请输入溯源码"
        size="large"
        clearable
        class="trace-input"
        @keyup.enter="handleSearch"
      >
        <template #append>
          <el-button :loading="loading" @click="handleSearch">查询</el-button>
        </template>
      </el-input>
    </div>
    <div v-loading="loading" class="trace-result">
      <template v-if="result">
        <el-card class="result-card" shadow="never">
          <template #header>
            <span class="result-card-title">商品信息</span>
          </template>
          <el-descriptions :column="2" border>
            <el-descriptions-item label="商品名称">{{ result.product?.name }}</el-descriptions-item>
            <el-descriptions-item label="分类">{{ result.product?.category }}</el-descriptions-item>
            <el-descriptions-item label="产地">{{ result.product?.origin }}</el-descriptions-item>
            <el-descriptions-item label="生产日期">{{ result.product?.produceDate }}</el-descriptions-item>
            <el-descriptions-item label="保质期">{{ result.product?.shelfLife }}</el-descriptions-item>
            <el-descriptions-item label="溯源码">{{ result.product?.traceCode }}</el-descriptions-item>
            <el-descriptions-item label="描述" :span="2">{{ result.product?.description || '暂无' }}</el-descriptions-item>
          </el-descriptions>
        </el-card>

        <el-card class="result-card" shadow="never">
          <template #header>
            <span class="result-card-title">物流轨迹</span>
          </template>
          <el-timeline v-if="logisticsList.length > 0">
            <el-timeline-item
              v-for="item in logisticsList"
              :key="item.id"
              :timestamp="item.createdAt"
              placement="top"
            >
              <el-card shadow="hover">
                <p><strong>{{ item.company }}</strong></p>
                <p>状态：{{ item.status }}</p>
                <p>地点：{{ item.location }}</p>
                <p v-if="item.description">备注：{{ item.description }}</p>
              </el-card>
            </el-timeline-item>
          </el-timeline>
          <el-empty v-else description="暂无物流记录" />
        </el-card>
      </template>
      <el-empty v-else-if="searched && !loading" description="未找到相关溯源信息" />
    </div>
  </div>
</template>

<script setup>
import { ref, computed } from 'vue'
import { ElMessage } from 'element-plus'
import { traceProduct } from '../api/product'

const traceCode = ref('')
const result = ref(null)
const loading = ref(false)
const searched = ref(false)

const logisticsList = computed(() => {
  return [...(result.value?.logisticsList || [])]
})

async function handleSearch() {
  const code = traceCode.value.trim()
  if (!code) {
    ElMessage.warning('请输入溯源码')
    return
  }

  loading.value = true
  searched.value = true
  try {
    const res = await traceProduct(code)
    result.value = res.data ? { ...res.data } : null
  } catch (error) {
    result.value = null
    ElMessage.error('查询失败，请检查溯源码是否正确')
  } finally {
    loading.value = false
  }
}
</script>

<style scoped>
.trace-container {
  max-width: 900px;
  margin: 0 auto;
  padding: 20px;
}

.trace-header {
  text-align: center;
  margin-bottom: 30px;
}

.trace-header h1 {
  margin: 0 0 8px 0;
  font-size: 28px;
  color: #303133;
}

.trace-header p {
  margin: 0;
  color: #909399;
  font-size: 14px;
}

.trace-search {
  max-width: 600px;
  margin: 0 auto 30px auto;
}

.trace-input {
  width: 100%;
}

.result-card {
  margin-bottom: 20px;
}

.result-card-title {
  font-size: 16px;
  font-weight: 600;
  color: #303133;
}

.trace-result p {
  margin: 4px 0;
  font-size: 14px;
  color: #606266;
}
</style>
