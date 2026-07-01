import request from './request'

export function getCalendar(params) {
  return request.get('/calendar', { params })
}
