<template>
  <section class="content-stack">
    <div class="section-intro">
      <div>
        <p class="eyebrow">Admin Console</p>
        <h2>Manage classes, equipment, announcements, and every booking stream.</h2>
      </div>
      <p class="muted-copy">The control center is organized the way high-volume scheduling products do it: one dashboard, multiple operational tabs.</p>
    </div>

    <div class="stats-grid">
      <article class="stat-card card-surface">
        <span>Members</span>
        <strong>{{ stats.totalUsers }}</strong>
      </article>
      <article class="stat-card card-surface">
        <span>Classes</span>
        <strong>{{ stats.totalCourses }}</strong>
      </article>
      <article class="stat-card card-surface">
        <span>Equipment</span>
        <strong>{{ stats.totalEquipments }}</strong>
      </article>
      <article class="stat-card card-surface">
        <span>Equipment bookings</span>
        <strong>{{ stats.totalEquipmentReservations }}</strong>
      </article>
    </div>

    <div class="switcher">
      <button :class="{ active: activeTab === 'classes' }" @click="activeTab = 'classes'">Classes</button>
      <button :class="{ active: activeTab === 'equipment' }" @click="activeTab = 'equipment'">Equipment</button>
      <button :class="{ active: activeTab === 'announcements' }" @click="activeTab = 'announcements'">Announcements</button>
      <button :class="{ active: activeTab === 'members' }" @click="activeTab = 'members'">Members</button>
      <button :class="{ active: activeTab === 'classBookings' }" @click="activeTab = 'classBookings'">Class bookings</button>
      <button :class="{ active: activeTab === 'equipmentBookings' }" @click="activeTab = 'equipmentBookings'">Equipment bookings</button>
    </div>

    <div v-if="activeTab === 'classes'" class="dual-panel">
      <section class="card-surface panel-block">
        <div class="panel-head">
          <h3>{{ editingCourseId ? 'Edit class' : 'Create class' }}</h3>
          <button v-if="editingCourseId" class="secondary-btn" @click="resetCourseForm">Reset</button>
        </div>
        <form class="form-grid" @submit.prevent="submitCourse">
          <label>Class name<input v-model.trim="courseForm.name" /></label>
          <label>Coach<input v-model.trim="courseForm.coachName" /></label>
          <label>Date<input v-model="courseForm.courseDate" type="date" /></label>
          <label>Start time<input v-model="courseForm.startTime" type="time" /></label>
          <label>End time<input v-model="courseForm.endTime" type="time" /></label>
          <label>Capacity<input v-model.number="courseForm.capacity" type="number" min="1" /></label>
          <label>Location<input v-model.trim="courseForm.location" /></label>
          <label>Status
            <select v-model="courseForm.status">
              <option value="OPEN">OPEN</option>
              <option value="CLOSED">CLOSED</option>
            </select>
          </label>
          <label class="full-width">Description<textarea v-model.trim="courseForm.description" rows="4"></textarea></label>
          <button class="primary-btn full-width">{{ editingCourseId ? 'Save class changes' : 'Publish class' }}</button>
        </form>
      </section>

      <section class="card-surface panel-block">
        <div class="panel-head">
          <h3>Class inventory</h3>
        </div>
        <div class="table-shell">
          <table>
            <thead>
              <tr>
                <th>Name</th>
                <th>Date</th>
                <th>Time</th>
                <th>Capacity</th>
                <th>Status</th>
                <th>Action</th>
              </tr>
            </thead>
            <tbody>
              <tr v-for="item in courses" :key="item.id">
                <td>{{ item.name }}</td>
                <td>{{ item.courseDate }}</td>
                <td>{{ formatTime(item.startTime) }} - {{ formatTime(item.endTime) }}</td>
                <td>{{ item.reservedCount }}/{{ item.capacity }}</td>
                <td>{{ item.status }}</td>
                <td class="action-inline">
                  <button class="secondary-btn" @click="editCourse(item)">Edit</button>
                  <button class="danger-btn" @click="removeCourse(item.id)">Delete</button>
                </td>
              </tr>
            </tbody>
          </table>
        </div>
      </section>
    </div>

    <div v-if="activeTab === 'equipment'" class="dual-panel">
      <section class="card-surface panel-block">
        <div class="panel-head">
          <h3>{{ editingEquipmentId ? 'Edit equipment' : 'Create equipment' }}</h3>
          <button v-if="editingEquipmentId" class="secondary-btn" @click="resetEquipmentForm">Reset</button>
        </div>
        <form class="form-grid" @submit.prevent="submitEquipment">
          <label>Name<input v-model.trim="equipmentForm.name" /></label>
          <label>Category<input v-model.trim="equipmentForm.category" /></label>
          <label>Image path<input v-model.trim="equipmentForm.imageUrl" placeholder="/equipment-images/bench-press-rack.png" /></label>
          <label>Location<input v-model.trim="equipmentForm.location" /></label>
          <label>Availability window<input v-model.trim="equipmentForm.availabilityWindow" placeholder="06:00-22:00" /></label>
          <label>Quantity<input v-model.number="equipmentForm.quantity" type="number" min="1" /></label>
          <label>Status
            <select v-model="equipmentForm.status">
              <option value="ACTIVE">ACTIVE</option>
              <option value="INACTIVE">INACTIVE</option>
            </select>
          </label>
          <label class="full-width">Description<textarea v-model.trim="equipmentForm.description" rows="4"></textarea></label>
          <button class="primary-btn full-width">{{ editingEquipmentId ? 'Save equipment changes' : 'Publish equipment' }}</button>
        </form>
      </section>

      <section class="card-surface panel-block">
        <div class="panel-head">
          <h3>Equipment inventory</h3>
        </div>
        <div class="table-shell">
          <table>
            <thead>
              <tr>
                <th>Name</th>
                <th>Category</th>
                <th>Location</th>
                <th>Quantity</th>
                <th>Status</th>
                <th>Action</th>
              </tr>
            </thead>
            <tbody>
              <tr v-for="item in equipment" :key="item.id">
                <td>{{ item.name }}</td>
                <td>{{ item.category }}</td>
                <td>{{ item.location }}</td>
                <td>{{ item.quantity }}</td>
                <td>{{ item.status }}</td>
                <td class="action-inline">
                  <button class="secondary-btn" @click="editEquipment(item)">Edit</button>
                  <button class="danger-btn" @click="removeEquipment(item.id)">Delete</button>
                </td>
              </tr>
            </tbody>
          </table>
        </div>
      </section>
    </div>

    <div v-if="activeTab === 'announcements'" class="dual-panel">
      <section class="card-surface panel-block">
        <div class="panel-head">
          <h3>Publish announcement</h3>
        </div>
        <form class="form-grid" @submit.prevent="submitAnnouncement">
          <label>Title<input v-model.trim="announcementForm.title" /></label>
          <label class="full-width">Content<textarea v-model.trim="announcementForm.content" rows="6"></textarea></label>
          <button class="primary-btn full-width">Publish announcement</button>
        </form>
      </section>

      <section class="card-surface panel-block">
        <div class="panel-head">
          <h3>Announcement feed</h3>
        </div>
        <div class="notice-list">
          <article v-for="item in announcements" :key="item.id" class="notice-item card-surface card-surface--nested">
            <div>
              <h4>{{ item.title }}</h4>
              <p>{{ item.content }}</p>
            </div>
            <div class="stack-actions">
              <time>{{ formatDateTime(item.publishTime) }}</time>
              <button class="danger-btn" @click="removeAnnouncement(item.id)">Delete</button>
            </div>
          </article>
        </div>
      </section>
    </div>

    <div v-if="activeTab === 'members'" class="card-surface panel-block">
      <div class="panel-head">
        <h3>Member accounts</h3>
      </div>
      <div class="table-shell">
        <table>
          <thead>
            <tr>
              <th>Username</th>
              <th>Name</th>
              <th>Phone</th>
              <th>Role</th>
              <th>Status</th>
              <th>Created at</th>
              <th>Action</th>
            </tr>
          </thead>
          <tbody>
            <tr v-for="user in users" :key="user.id">
              <td>{{ user.username }}</td>
              <td>{{ user.realName }}</td>
              <td>{{ user.phone }}</td>
              <td>{{ user.role }}</td>
              <td>{{ user.enabled ? 'ENABLED' : 'DISABLED' }}</td>
              <td>{{ formatDateTime(user.createTime) }}</td>
              <td>
                <button class="secondary-btn" :disabled="user.username === 'admin'" @click="toggleUser(user)">
                  {{ user.enabled ? 'Disable' : 'Enable' }}
                </button>
              </td>
            </tr>
          </tbody>
        </table>
      </div>
    </div>

    <div v-if="activeTab === 'classBookings'" class="card-surface panel-block">
      <div class="panel-head">
        <h3>Class booking ledger</h3>
      </div>
      <div class="table-shell">
        <table>
          <thead>
            <tr>
              <th>Member</th>
              <th>Class</th>
              <th>Coach</th>
              <th>Schedule</th>
              <th>Status</th>
              <th>Booked at</th>
            </tr>
          </thead>
          <tbody>
            <tr v-for="item in classReservations" :key="item.id">
              <td>{{ item.realName }} ({{ item.username }})</td>
              <td>{{ item.courseName }}</td>
              <td>{{ item.coachName }}</td>
              <td>{{ item.courseDate }} / {{ formatTime(item.startTime) }} - {{ formatTime(item.endTime) }}</td>
              <td>{{ item.status }}</td>
              <td>{{ formatDateTime(item.createTime) }}</td>
            </tr>
          </tbody>
        </table>
      </div>
    </div>

    <div v-if="activeTab === 'equipmentBookings'" class="card-surface panel-block">
      <div class="panel-head">
        <h3>Equipment booking ledger</h3>
      </div>
      <div class="table-shell">
        <table>
          <thead>
            <tr>
              <th>Member</th>
              <th>Equipment</th>
              <th>Category</th>
              <th>Slot</th>
              <th>Status</th>
              <th>Notes</th>
            </tr>
          </thead>
          <tbody>
            <tr v-for="item in equipmentReservations" :key="item.id">
              <td>{{ item.realName }} ({{ item.username }})</td>
              <td>{{ item.equipmentName }}</td>
              <td>{{ item.category }}</td>
              <td>{{ item.reservationDate }} / {{ formatTime(item.startTime) }} - {{ formatTime(item.endTime) }}</td>
              <td>{{ item.status }}</td>
              <td>{{ item.notes || 'None' }}</td>
            </tr>
          </tbody>
        </table>
      </div>
    </div>
  </section>
</template>

<script setup>
import { onMounted, reactive, ref } from 'vue'
import http from '../api/http'
import { confirmAction, notify } from '../stores/ui'

const activeTab = ref('classes')
const editingCourseId = ref(null)
const editingEquipmentId = ref(null)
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
const users = ref([])
const classReservations = ref([])
const equipmentReservations = ref([])

function createCourseForm() {
  return {
    name: '',
    coachName: '',
    description: '',
    courseDate: '',
    startTime: '',
    endTime: '',
    capacity: 20,
    location: '',
    status: 'OPEN'
  }
}

function createEquipmentForm() {
  return {
    name: '',
    category: '',
    description: '',
    imageUrl: '',
    location: '',
    availabilityWindow: '',
    quantity: 1,
    status: 'ACTIVE'
  }
}

const courseForm = reactive(createCourseForm())
const equipmentForm = reactive(createEquipmentForm())
const announcementForm = reactive({
  title: '',
  content: ''
})

function formatTime(value) {
  return value?.slice(0, 5) || ''
}

function formatDateTime(value) {
  return value ? value.replace('T', ' ') : ''
}

function normalizeTime(value) {
  if (!value) return value
  return value.length === 5 ? `${value}:00` : value
}

function resetCourseForm() {
  editingCourseId.value = null
  Object.assign(courseForm, createCourseForm())
}

function resetEquipmentForm() {
  editingEquipmentId.value = null
  Object.assign(equipmentForm, createEquipmentForm())
}

function editCourse(item) {
  editingCourseId.value = item.id
  Object.assign(courseForm, {
    name: item.name,
    coachName: item.coachName,
    description: item.description,
    courseDate: item.courseDate,
    startTime: formatTime(item.startTime),
    endTime: formatTime(item.endTime),
    capacity: item.capacity,
    location: item.location,
    status: item.status
  })
}

function editEquipment(item) {
  editingEquipmentId.value = item.id
  Object.assign(equipmentForm, {
    name: item.name,
    category: item.category,
    description: item.description,
    imageUrl: item.imageUrl || '',
    location: item.location,
    availabilityWindow: item.availabilityWindow,
    quantity: item.quantity,
    status: item.status
  })
}

async function loadDashboard() {
  const res = await http.get('/dashboard/admin')
  Object.assign(stats, res.data)
}

async function loadCourses() {
  const res = await http.get('/courses')
  courses.value = res.data
}

async function loadEquipment() {
  const res = await http.get('/equipment')
  equipment.value = res.data
}

async function loadAnnouncements() {
  const res = await http.get('/announcements')
  announcements.value = res.data
}

async function loadUsers() {
  const res = await http.get('/users')
  users.value = res.data
}

async function loadClassReservations() {
  const res = await http.get('/reservations/admin')
  classReservations.value = res.data
}

async function loadEquipmentReservations() {
  const res = await http.get('/equipment-reservations/admin')
  equipmentReservations.value = res.data
}

async function submitCourse() {
  try {
    const payload = {
      ...courseForm,
      startTime: normalizeTime(courseForm.startTime),
      endTime: normalizeTime(courseForm.endTime)
    }
    if (editingCourseId.value) {
      await http.put(`/courses/${editingCourseId.value}`, payload)
    } else {
      await http.post('/courses', payload)
    }
    resetCourseForm()
    await Promise.all([loadCourses(), loadDashboard(), loadClassReservations()])
  } catch (error) {
    notify(String(error))
  }
}

async function removeCourse(id) {
  const confirmed = await confirmAction('Delete this class?', {
    title: 'Class inventory',
    confirmLabel: 'Delete class'
  })
  if (!confirmed) return
  try {
    await http.delete(`/courses/${id}`)
    await Promise.all([loadCourses(), loadDashboard(), loadClassReservations()])
  } catch (error) {
    notify(String(error))
  }
}

async function submitEquipment() {
  try {
    if (editingEquipmentId.value) {
      await http.put(`/equipment/${editingEquipmentId.value}`, equipmentForm)
    } else {
      await http.post('/equipment', equipmentForm)
    }
    resetEquipmentForm()
    await Promise.all([loadEquipment(), loadDashboard(), loadEquipmentReservations()])
  } catch (error) {
    notify(String(error))
  }
}

async function removeEquipment(id) {
  const confirmed = await confirmAction('Delete this equipment item?', {
    title: 'Equipment inventory',
    confirmLabel: 'Delete item'
  })
  if (!confirmed) return
  try {
    await http.delete(`/equipment/${id}`)
    await Promise.all([loadEquipment(), loadDashboard(), loadEquipmentReservations()])
  } catch (error) {
    notify(String(error))
  }
}

async function submitAnnouncement() {
  try {
    await http.post('/announcements', announcementForm)
    announcementForm.title = ''
    announcementForm.content = ''
    await Promise.all([loadAnnouncements(), loadDashboard()])
  } catch (error) {
    notify(String(error))
  }
}

async function removeAnnouncement(id) {
  const confirmed = await confirmAction('Delete this announcement?', {
    title: 'Announcement feed',
    confirmLabel: 'Delete announcement'
  })
  if (!confirmed) return
  try {
    await http.delete(`/announcements/${id}`)
    await Promise.all([loadAnnouncements(), loadDashboard()])
  } catch (error) {
    notify(String(error))
  }
}

async function toggleUser(user) {
  try {
    await http.put(`/users/${user.id}/enabled`, { enabled: !user.enabled })
    await Promise.all([loadUsers(), loadDashboard()])
  } catch (error) {
    notify(String(error))
  }
}

onMounted(async () => {
  await Promise.all([
    loadDashboard(),
    loadCourses(),
    loadEquipment(),
    loadAnnouncements(),
    loadUsers(),
    loadClassReservations(),
    loadEquipmentReservations()
  ])
})
</script>
