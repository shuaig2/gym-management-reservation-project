<template>
  <header class="topbar" :class="{ 'topbar--guest': !authState.token }">
    <button class="brand-block brand-button" @click="goHome">
      <p class="eyebrow">FitReserve</p>
      <h1>Gym Club Reservation System</h1>
    </button>

    <nav class="nav-links">
      <button class="nav-link-button" @click="openProtected('/')">Dashboard</button>
      <button class="nav-link-button" @click="openProtected('/courses')">Classes</button>
      <button class="nav-link-button" @click="openProtected('/equipment')">Equipment</button>
      <button class="nav-link-button" @click="openProtected('/bookings')">My Bookings</button>
      <button class="nav-link-button" @click="openProtected('/announcements')">Announcements</button>
      <button v-if="isAdmin()" class="nav-link-button" @click="router.push('/admin')">Admin</button>
    </nav>

    <div class="user-box">
      <template v-if="authState.token">
        <div class="user-meta">
          <strong>{{ authState.user?.realName }}</strong>
          <span>{{ authState.user?.role === 'ADMIN' ? 'Administrator' : 'Member' }}</span>
        </div>
        <button class="secondary-btn" @click="logout">Sign Out</button>
      </template>
      <template v-else>
        <div class="user-meta">
          <strong>Guest Access</strong>
          <span>Sign in to create bookings</span>
        </div>
        <button class="secondary-btn" @click="router.push('/login')">Sign In</button>
      </template>
    </div>
  </header>
</template>

<script setup>
import { useRouter } from 'vue-router'
import http from '../api/http'
import { authState, clearSession, isAdmin } from '../stores/auth'
import { notify } from '../stores/ui'

const router = useRouter()

function goHome() {
  if (authState.token) {
    router.push('/')
    return
  }
  router.push('/login')
}

function openProtected(path) {
  if (!authState.token) {
    notify('Please sign in to continue.')
    router.push('/login')
    return
  }
  router.push(path)
}

async function logout() {
  try {
    await http.post('/auth/logout')
  } catch {
    // Intentionally ignore network failures during logout.
  }
  clearSession()
  router.push('/login')
}
</script>
