import { createRouter, createWebHistory } from 'vue-router'
import { getToken, getUser } from '../utils/auth'

const routes = [
  {
    path: '/',
    redirect: '/home'
  },
  {
    path: '/login',
    name: 'Login',
    component: () => import('../views/Login.vue')
  },
  {
    path: '/register',
    name: 'Register',
    component: () => import('../views/Register.vue')
  },
  {
    path: '/home',
    name: 'Home',
    component: () => import('../views/Home.vue')
  },
  {
    path: '/trace',
    name: 'TraceQuery',
    component: () => import('../views/TraceQuery.vue')
  },
  {
    path: '/farmer',
    name: 'FarmerCenter',
    component: () => import('../views/FarmerCenter.vue'),
    meta: { roles: ['FARMER', 'ADMIN'] }
  },
  {
    path: '/logistics',
    name: 'LogisticsCenter',
    component: () => import('../views/LogisticsCenter.vue'),
    meta: { roles: ['LOGISTICS', 'ADMIN'] }
  },
  {
    path: '/admin/users',
    name: 'UserManage',
    component: () => import('../views/admin/UserManage.vue'),
    meta: { roles: ['ADMIN'] }
  },
  {
    path: '/admin/products',
    name: 'ProductManage',
    component: () => import('../views/admin/ProductManage.vue'),
    meta: { roles: ['ADMIN'] }
  },
  {
    path: '/admin/logistics',
    name: 'LogisticsManage',
    component: () => import('../views/admin/LogisticsManage.vue'),
    meta: { roles: ['ADMIN'] }
  }
]

const router = createRouter({
  history: createWebHistory(),
  routes
})

const PUBLIC_PATHS = ['/login', '/register', '/home', '/trace']

router.beforeEach((to, from, next) => {
  if (PUBLIC_PATHS.includes(to.path)) {
    return next()
  }

  const token = getToken()
  if (!token) {
    return next('/login')
  }

  const { roles } = to.meta
  if (roles && roles.length > 0) {
    const user = getUser()
    const userRole = user?.role || ''
    if (!roles.includes(userRole)) {
      return next('/home')
    }
  }

  return next()
})

export default router
