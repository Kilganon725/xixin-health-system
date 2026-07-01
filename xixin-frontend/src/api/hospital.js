import request from './request'

export function getHospitals(params) {
  return request.get('/hospitals', { params })
}

export function getHospitalById(hpId) {
  return request.get(`/hospitals/${hpId}`)
}
