<template>
  <section class="content-stack">
    <div class="hero-panel card-surface">
      <div class="hero-copy">
        <p class="eyebrow">Daily Operations</p>
        <h2>Build a smoother training schedule for every member visit.</h2>
        <p class="lede">
          Review class demand, equipment usage, and the latest operational announcements from one clean dashboard.
        </p>
        <div class="hero-actions">
          <RouterLink class="primary-btn" to="/courses">Browse Classes</RouterLink>
          <RouterLink class="primary-btn" to="/equipment">Reserve Equipment</RouterLink>
        </div>
      </div>
      <div class="hero-badges">
        <span>{{ authState.user?.realName }}</span>
        <span>{{ authState.user?.role === 'ADMIN' ? 'Administrator Access' : 'Member Access' }}</span>
      </div>
    </div>

    <div class="stats-grid">
      <article class="stat-card card-surface">
        <span>{{ isAdmin() ? 'Members' : 'Available classes' }}</span>
        <strong>{{ isAdmin() ? stats.totalUsers : stats.totalCourses }}</strong>
      </article>
      <article class="stat-card card-surface">
        <span>{{ isAdmin() ? 'Classes' : 'Equipment stations' }}</span>
        <strong>{{ isAdmin() ? stats.totalCourses : stats.totalEquipments }}</strong>
      </article>
      <article class="stat-card card-surface">
        <span>{{ isAdmin() ? 'Equipment' : 'My class bookings' }}</span>
        <strong>{{ isAdmin() ? stats.totalEquipments : stats.totalReservations }}</strong>
      </article>
      <article class="stat-card card-surface">
        <span>{{ isAdmin() ? 'Live bookings' : 'My equipment bookings' }}</span>
        <strong>{{ isAdmin() ? stats.totalReservations + stats.totalEquipmentReservations : stats.totalEquipmentReservations }}</strong>
      </article>
    </div>

    <div class="split-grid dashboard-panels">
      <div class="card-surface panel-block dashboard-panel dashboard-panel--classes">
        <div class="panel-head">
          <div>
            <p class="panel-kicker">Class Schedule</p>
            <h3>Featured Classes</h3>
          </div>
          <RouterLink class="text-link" to="/courses">See all</RouterLink>
        </div>
        <div class="mini-list">
          <article v-for="course in courses" :key="course.id" class="mini-card dashboard-item">
            <div class="dashboard-item__top">
              <strong>{{ course.name }}</strong>
              <span class="dashboard-badge">{{ course.courseDate }}</span>
            </div>
            <span>{{ formatTime(course.startTime) }} - {{ formatTime(course.endTime) }}</span>
            <small>{{ course.location }} / {{ course.reservedCount }}/{{ course.capacity }} booked</small>
          </article>
          <p v-if="!courses.length" class="empty-text">No classes are available yet.</p>
        </div>
      </div>

      <div class="card-surface panel-block dashboard-panel dashboard-panel--equipment">
        <div class="panel-head">
          <div>
            <p class="panel-kicker">Equipment Access</p>
            <h3>Equipment Highlights</h3>
          </div>
          <RouterLink class="text-link" to="/equipment">Open equipment</RouterLink>
        </div>
        <div class="mini-list">
          <article v-for="item in equipment" :key="item.id" class="mini-card dashboard-item">
            <div class="dashboard-item__top">
              <strong>{{ item.name }}</strong>
              <span class="dashboard-badge">{{ item.quantity }} units</span>
            </div>
            <span>{{ item.category }} / {{ item.location }}</span>
            <small>{{ item.availabilityWindow }}</small>
          </article>
          <p v-if="!equipment.length" class="empty-text">No equipment has been configured yet.</p>
        </div>
      </div>
    </div>

    <div class="card-surface panel-block">
      <div class="panel-head">
        <h3>Announcements</h3>
        <RouterLink class="text-link" to="/announcements">Announcement center</RouterLink>
      </div>
      <div class="notice-list">
        <article v-for="item in announcements" :key="item.id" class="notice-item">
          <div>
            <h4>{{ item.title }}</h4>
            <p>{{ item.content }}</p>
          </div>
          <time>{{ formatDateTime(item.publishTime) }}</time>
        </article>
      </div>
    </div>
  </section>
</template>

<script setup>
import { onMounted, reactive, ref } from 'vue'
import http from '../api/http'
import { authState, isAdmin } from '../stores/auth'

const stats = reactive({
  totalUsers: 0,
  totalCourses: 0,
  totalReservations: 0,
  todayCourses: 0,
  totalEquipments: 0,
  totalEquipmentReservations: 0
})

const courses = ref([])
const equipment = ref([])
const announcements = ref([])

function formatTime(value) {
  return value?.slice(0, 5) || ''
}

function formatDateTime(value) {
  return value ? value.replace('T', ' ') : ''
}

async function loadData() {
  const requests = [
    http.get('/courses'),
    http.get('/equipment'),
    http.get('/announcements'),
    http.get('/reservations/mine'),
    http.get('/equipment-reservations/mine')
  ]

  if (isAdmin()) {
    requests.unshift(http.get('/dashboard/admin'))
  }

  const responses = await Promise.all(requests)

  if (isAdmin()) {
    Object.assign(stats, responses[0].data)
    courses.value = responses[1].data.slice(0, 3)
    equipment.value = responses[2].data.slice(0, 3)
    announcements.value = responses[3].data.slice(0, 3)
  } else {
    courses.value = responses[0].data.slice(0, 3)
    equipment.value = responses[1].data.slice(0, 3)
    announcements.value = responses[2].data.slice(0, 3)
    stats.totalUsers = 1
    stats.totalCourses = responses[0].data.length
    stats.totalEquipments = responses[1].data.length
    stats.totalReservations = responses[3].data.filter((item) => item.status === 'BOOKED').length
    stats.totalEquipmentReservations = responses[4].data.filter((item) => item.status === 'BOOKED').length
  }
}

onMounted(loadData)
</script>
