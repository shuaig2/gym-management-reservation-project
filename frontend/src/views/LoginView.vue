<template>
  <section class="auth-stage">
    <div class="auth-backdrop"></div>
    <div class="auth-overlay"></div>

    <div class="auth-panel">
      <header class="auth-header">
        <h1>Gym Club Reservation System</h1>
        <p class="auth-subtitle">Book classes, reserve equipment, and manage your fitness schedule with one account.</p>
      </header>

      <div class="auth-card card-surface">
        <div class="switcher">
          <button :class="{ active: tab === 'login' }" @click="tab = 'login'">Sign In</button>
          <button :class="{ active: tab === 'register' }" @click="tab = 'register'">Register</button>
        </div>

        <form v-if="tab === 'login'" class="form-grid" @submit.prevent="handleLogin">
          <label>
            Username
            <input v-model.trim="loginForm.username" placeholder="Enter your username" />
          </label>
          <label>
            Password
            <input v-model="loginForm.password" type="password" placeholder="Enter your password" />
          </label>
          <button class="primary-btn full-width" :disabled="submitting">
            {{ submitting ? 'Signing in...' : 'Sign In' }}
          </button>
        </form>

        <form v-else class="form-grid" @submit.prevent="handleRegister">
          <label>
            Username
            <input v-model.trim="registerForm.username" placeholder="4 to 30 characters" />
          </label>
          <label>
            Password
            <input v-model="registerForm.password" type="password" placeholder="At least 6 characters" />
          </label>
          <label>
            Full Name
            <input v-model.trim="registerForm.realName" placeholder="Enter your full name" />
          </label>
          <label>
            Phone Number
            <input v-model.trim="registerForm.phone" placeholder="11-digit mobile number" />
          </label>
          <button class="primary-btn full-width" :disabled="submitting">
            {{ submitting ? 'Creating account...' : 'Create Account' }}
          </button>
        </form>

        <p v-if="message" class="form-message">{{ message }}</p>
      </div>
    </div>
  </section>
</template>

<script setup>
import { reactive, ref } from 'vue'
import { useRouter } from 'vue-router'
import http from '../api/http'
import { saveSession } from '../stores/auth'

const router = useRouter()
const tab = ref('login')
const submitting = ref(false)
const message = ref('')

const loginForm = reactive({
  username: '',
  password: ''
})

const registerForm = reactive({
  username: '',
  password: '',
  realName: '',
  phone: ''
})

async function handleLogin() {
  submitting.value = true
  message.value = ''
  try {
    const res = await http.post('/auth/login', loginForm)
    saveSession(res.data)
    router.push('/')
  } catch (error) {
    message.value = error
  } finally {
    submitting.value = false
  }
}

async function handleRegister() {
  submitting.value = true
  message.value = ''
  try {
    await http.post('/auth/register', registerForm)
    message.value = 'Account created. You can now sign in.'
    tab.value = 'login'
    loginForm.username = registerForm.username
    loginForm.password = ''
    registerForm.username = ''
    registerForm.password = ''
    registerForm.realName = ''
    registerForm.phone = ''
  } catch (error) {
    message.value = error
  } finally {
    submitting.value = false
  }
}
</script>
