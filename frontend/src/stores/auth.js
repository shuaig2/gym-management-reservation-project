import { reactive } from 'vue'

const STORAGE_KEY = 'gym-appointment-session'

function loadSession() {
  const raw = localStorage.getItem(STORAGE_KEY)
  if (!raw) {
    return { token: '', user: null }
  }
  try {
    return JSON.parse(raw)
  } catch {
    return { token: '', user: null }
  }
}

export const authState = reactive(loadSession())

export function saveSession(payload) {
  authState.token = payload.token
  authState.user = payload.user
  localStorage.setItem(STORAGE_KEY, JSON.stringify(payload))
}

export function clearSession() {
  authState.token = ''
  authState.user = null
  localStorage.removeItem(STORAGE_KEY)
}

export function isAdmin() {
  return authState.user?.role === 'ADMIN'
}
