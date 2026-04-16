<template>
  <section class="content-stack">
    <div class="section-intro">
      <div>
        <p class="eyebrow">Classes</p>
        <h2>Coach-led sessions with live capacity tracking.</h2>
      </div>
      <p class="muted-copy">Choose a class, confirm the time block, and reserve your spot before the schedule fills up.</p>
    </div>

    <div class="card-grid">
      <article v-for="course in courses" :key="course.id" class="booking-card card-surface">
        <div class="booking-card__header">
          <div>
            <p class="chip">{{ course.status === 'OPEN' ? 'Open for booking' : 'Closed' }}</p>
            <h3>{{ course.name }}</h3>
          </div>
          <span class="capacity-pill">{{ course.reservedCount }}/{{ course.capacity }}</span>
        </div>

        <p class="muted-copy">{{ course.description || 'No description provided yet.' }}</p>

        <div class="meta-grid">
          <span><strong>Coach</strong>{{ course.coachName }}</span>
          <span><strong>Date</strong>{{ course.courseDate }}</span>
          <span><strong>Time</strong>{{ formatTime(course.startTime) }} - {{ formatTime(course.endTime) }}</span>
          <span><strong>Location</strong>{{ course.location }}</span>
        </div>

        <button
          class="primary-btn"
          :disabled="course.reserved || course.status !== 'OPEN' || course.reservedCount >= course.capacity"
          @click="bookCourse(course.id)"
        >
          {{ course.reserved ? 'Already booked' : 'Reserve class' }}
        </button>
      </article>
    </div>
  </section>
</template>

<script setup>
import { onMounted, ref } from 'vue'
import http from '../api/http'
import { notify } from '../stores/ui'

const courses = ref([])

function formatTime(value) {
  return value?.slice(0, 5) || ''
}

async function loadCourses() {
  const res = await http.get('/courses')
  courses.value = res.data
}

async function bookCourse(courseId) {
  try {
    await http.post('/reservations', { courseId })
    await loadCourses()
    notify('Class booking confirmed.')
  } catch (error) {
    notify(String(error))
  }
}

onMounted(loadCourses)
</script>
