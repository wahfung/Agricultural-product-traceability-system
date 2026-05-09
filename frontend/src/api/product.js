import request from './request'

export function getHotProducts(page, size) {
  return request.get('/product/hot', { params: { page, size } })
}

export function traceProduct(code) {
  return request.get(`/product/trace/${code}`)
}

export function getFarmerProducts(page, size) {
  return request.get('/farmer/products', { params: { page, size } })
}

export function addProduct(data) {
  return request.post('/farmer/products', data)
}

export function deleteProduct(id) {
  return request.delete(`/farmer/products/${id}`)
}
