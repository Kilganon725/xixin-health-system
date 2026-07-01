import request from './request'

export function initializeReport(orderId) {
  return request.post(`/reports/orders/${orderId}/initialize`)
}

export function getReportByOrderId(orderId) {
  return request.get(`/reports/orders/${orderId}`)
}

export function updateReportDetails(orderId, data) {
  return request.put(`/reports/orders/${orderId}/details`, data)
}

export function completeReport(orderId, data) {
  return request.post(`/reports/orders/${orderId}/complete`, data)
}

export function getUserReports(userId) {
  return request.get(`/reports/users/${userId}`)
}
