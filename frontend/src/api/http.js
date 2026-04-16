import axios from 'axios'
import { authState, clearSession } from '../stores/auth'

const http = axios.create({
  baseURL: '/api',
  timeout: 10000
})

http.interceptors.request.use((config) => {
  if (authState.token) {
    config.headers.Authorization = `Bearer ${authState.token}`
  }
  return config
})

http.interceptors.response.use(
  (response) => response.data,
  (error) => {
    if (error.response?.status === 401) {
      clearSession()
      window.location.hash = '#/login'
    }
    return Promise.reject(error.response?.data?.message || error.message || '请求失败')
  }
)

export default http
