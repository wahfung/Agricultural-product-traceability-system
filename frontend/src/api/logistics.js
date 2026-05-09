import request from './request'

export function getLogisticsList(page, size) {
  return request.get('/logistics/list', { params: { page, size } })
}

export function addLogistics(data) {
  return request.post('/logistics', data)
}

export function deleteLogistics(id) {
  return request.delete(`/logistics/${id}`)
}
