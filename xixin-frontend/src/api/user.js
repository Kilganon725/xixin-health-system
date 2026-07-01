import request from './request'

export function loginUser(data) {
  return request.post('/users/login', data)
}

export function registerUser(data) {
  return request.post('/users/register', data)
}

export function checkUserExists(userId) {
  return request.get(`/users/exists/${userId}`)
}

export function getUserById(userId) {
  return request.get(`/users/${userId}`)
}
