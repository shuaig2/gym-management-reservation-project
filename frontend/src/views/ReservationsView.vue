<template>
  <section class="content-stack">
    <div class="section-intro">
      <div>
        <p class="eyebrow">My Bookings</p>
        <h2>Track every class and equipment reservation in one timeline.</h2>
      </div>
    </div>

    <div class="switcher">
      <button :class="{ active: activeTab === 'classes' }" @click="activeTab = 'classes'">Class bookings</button>
      <button :class="{ active: activeTab === 'equipment' }" @click="activeTab = 'equipment'">Equipment bookings</button>
    </div>

    <div v-if="activeTab === 'classes'" class="card-surface panel-block">
      <div class="table-shell">
        <table>
          <thead>
            <tr>
              <th>Class</th>
              <th>Coach</th>
              <th>Schedule</th>
              <th>Location</th>
              <th>Status</th>
              <th>Booked at</th>
              <th>Action</th>
            </tr>
          </thead>
          <tbody>
            <tr v-for="item in classReservations" :key="item.id">
              <td>{{ item.courseName }}</td>
              <td>{{ item.coachName }}</td>
              <td>{{ item.courseDate }} / {{ formatTime(item.startTime) }} - {{ formatTime(item.endTime) }}</td>
              <td>{{ item.location }}</td>
              <td>{{ item.status }}</td>
              <td>{{ formatDateTime(item.createTime) }}</td>
              <td>
                <button class="secondary-btn" :disabled="item.status !== 'BOOKED'" @click="cancelClassBooking(item.id)">
                  Cancel
                </button>
              </td>
            </tr>
          </tbody>
        </table>
        <p v-if="!classReservations.length" class="empty-text">No class bookings yet.</p>
      </div>
    </div>

    <div v-else class="card-surface panel-block">
      <div class="table-shell">
        <table>
          <thead>
            <tr>
              <th>Equipment</th>
              <th>Category</th>
              <th>Slot</th>
              <th>Location</th>
              <th>Notes</th>
              <th>Status</th>
              <th>Action</th>
            </tr>
          </thead>
          <tbody>
            <tr v-for="item in equipmentReservations" :key="item.id">
              <td>{{ item.equipmentName }}</td>
              <td>{{ item.category }}</td>
              <td>{{ item.reservationDate }} / {{ formatTime(item.startTime) }} - {{ formatTime(item.endTime) }}</td>
              <td>{{ item.location }}</td>
              <td>{{ item.notes || 'None' }}</td>
              <td>{{ item.status }}</td>
              <td>
                <button class="secondary-btn" :disabled="item.status !== 'BOOKED'" @click="cancelEquipmentBooking(item.id)">
                  Cancel
                </button>
              </td>
            </tr>
          </tbody>
        </table>
        <p v-if="!equipmentReservations.length" class="empty-text">No equipment bookings yet.</p>
      </div>
    </div>
  </section>
</template>

<script setup>
import { onMounted, ref } from 'vue'
import http from '../api/http'
import { confirmAction, notify } from '../stores/ui'

const activeTab = ref('classes')
const classReservations = ref([])
const equipmentReservations = ref([])

function formatTime(value) {
  return value?.slice(0, 5) || ''
}

function formatDateTime(value) {
  return value ? value.replace('T', ' ') : ''
}

async function loadReservations() {
  const [classRes, equipmentRes] = await Promise.all([
    http.get('/reservations/mine'),
    http.get('/equipment-reservations/mine')
  ])
  classReservations.value = classRes.data
  equipmentReservations.value = equipmentRes.data
}

async function cancelClassBooking(id) {
  const confirmed = await confirmAction('Cancel this class booking?', {
    title: 'Class booking',
    confirmLabel: 'Cancel booking'
  })
  if (!confirmed) return
  try {
    await http.put(`/reservations/${id}/cancel`)
    await loadReservations()
  } catch (error) {
    notify(String(error))
  }
}

async function cancelEquipmentBooking(id) {
  const confirmed = await confirmAction('Cancel this equipment booking?', {
    title: 'Equipment booking',
    confirmLabel: 'Cancel booking'
  })
  if (!confirmed) return
  try {
    await http.put(`/equipment-reservations/${id}/cancel`)
    await loadReservations()
  } catch (error) {
    notify(String(error))
  }
}

onMounted(loadReservations)
</script>
