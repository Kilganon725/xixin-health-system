import request from './request'

export function createOrder(data) {
  return request.post('/orders', data)
}

export function getOrders(params) {
  return request.get('/orders', { params })
}

export function getOrderById(orderId) {
  return request.get(`/orders/${orderId}`)
}

export function cancelOrder(orderId, userId) {
  return request.delete(`/orders/${orderId}`, { params: { userId } })
}
