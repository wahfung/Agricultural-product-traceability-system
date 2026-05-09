import request from './request'

export function getUsers(page, size) {
  return request.get('/admin/users', { params: { page, size } })
}

export function deleteUser(id) {
  return request.delete(`/admin/users/${id}`)
}

export function getProducts(page, size) {
  return request.get('/admin/products', { params: { page, size } })
}

export function deleteProduct(id) {
  return request.delete(`/admin/products/${id}`)
}

export function getLogistics(page, size) {
  return request.get('/admin/logistics', { params: { page, size } })
}

export function deleteLogistics(id) {
  return request.delete(`/admin/logistics/${id}`)
}
