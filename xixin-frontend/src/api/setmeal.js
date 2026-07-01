import request from './request'

export function getSetmeals(type) {
  return request.get('/setmeals', { params: { type } })
}

export function getSetmealDetail(smId) {
  return request.get(`/setmeals/${smId}`)
}
