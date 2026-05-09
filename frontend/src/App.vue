<template>
  <div id="app">
    <NavBar v-if="showNav" />
    <div :class="['main-content', { 'with-sidebar': showNav }]">
      <router-view />
    </div>
  </div>
</template>

<script setup>
import { computed } from 'vue'
import { useRoute } from 'vue-router'
import NavBar from './components/NavBar.vue'

const route = useRoute()
const hiddenNavRoutes = ['/login', '/register']
const showNav = computed(() => !hiddenNavRoutes.includes(route.path))
</script>

<style>
body {
  margin: 0;
  font-family: 'Helvetica Neue', Helvetica, 'PingFang SC', 'Hiragino Sans GB',
    'Microsoft YaHei', Arial, sans-serif;
  min-height: 100vh;
  background: #f5f7fa;
}

#app {
  min-height: 100vh;
}

.main-content {
  min-height: 100vh;
  transition: margin-left 0.3s;
}

.main-content.with-sidebar {
  margin-left: 220px;
}
</style>
