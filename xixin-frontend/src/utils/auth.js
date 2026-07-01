const USER_KEY = 'xixin_user'
const DOCTOR_KEY = 'xixin_doctor'

function safeParse(key) {
  try {
    const raw = sessionStorage.getItem(key)
    return raw ? JSON.parse(raw) : null
  } catch {
    sessionStorage.removeItem(key)
    return null
  }
}

export function getCurrentUser() {
  return safeParse(USER_KEY)
}

export function setCurrentUser(user) {
  sessionStorage.setItem(USER_KEY, JSON.stringify(user))
}

export function removeCurrentUser() {
  sessionStorage.removeItem(USER_KEY)
}

export function isUserLoggedIn() {
  return !!getCurrentUser()
}

export function getCurrentDoctor() {
  return safeParse(DOCTOR_KEY)
}

export function setCurrentDoctor(doctor) {
  sessionStorage.setItem(DOCTOR_KEY, JSON.stringify(doctor))
}

export function removeCurrentDoctor() {
  sessionStorage.removeItem(DOCTOR_KEY)
}

export function isDoctorLoggedIn() {
  return !!getCurrentDoctor()
}
