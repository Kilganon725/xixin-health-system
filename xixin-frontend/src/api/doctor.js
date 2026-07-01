import request from './request'

export function loginDoctor(data) {
  return request.post('/doctors/login', data)
}

export function getDoctorOrders(params) {
  return request.get('/doctors/orders', { params })
}
