<template>
  <el-card shadow="hover" class="product-card">
    <div class="card-image">
      <span class="card-image-text">{{ product.name }}</span>
      <el-tag v-if="product.isHot" type="danger" class="hot-badge">热门</el-tag>
    </div>
    <div class="card-body">
      <h3 class="card-title">{{ product.name }}</h3>
      <div class="card-info">
        <p><span class="label">分类：</span>{{ product.category }}</p>
        <p><span class="label">产地：</span>{{ product.origin }}</p>
        <p><span class="label">生产日期：</span>{{ product.produceDate }}</p>
        <p><span class="label">溯源码：</span>{{ product.traceCode }}</p>
      </div>
      <p v-if="product.description" class="card-desc">{{ product.description }}</p>
    </div>
  </el-card>
</template>

<script setup>
defineProps({
  product: {
    type: Object,
    required: true
  }
})
</script>

<style scoped>
.product-card {
  margin-bottom: 20px;
  border-radius: 8px;
  overflow: hidden;
  transition: transform 0.3s;
}

.product-card:hover {
  transform: translateY(-4px);
}

.card-image {
  position: relative;
  height: 160px;
  background: linear-gradient(135deg, #43a047, #66bb6a);
  display: flex;
  align-items: center;
  justify-content: center;
  margin: -20px -20px 16px -20px;
}

.card-image-text {
  font-size: 28px;
  color: rgba(255, 255, 255, 0.9);
  font-weight: 700;
  letter-spacing: 2px;
}

.hot-badge {
  position: absolute;
  top: 10px;
  right: 10px;
}

.card-body {
  padding: 4px 0 0 0;
}

.card-title {
  margin: 0 0 10px 0;
  font-size: 16px;
  color: #303133;
}

.card-info p {
  margin: 4px 0;
  font-size: 13px;
  color: #606266;
}

.label {
  color: #909399;
}

.card-desc {
  margin: 10px 0 0 0;
  font-size: 13px;
  color: #909399;
  line-height: 1.5;
  overflow: hidden;
  text-overflow: ellipsis;
  display: -webkit-box;
  -webkit-line-clamp: 2;
  -webkit-box-orient: vertical;
}
</style>
