<template>
  <section class="content-stack">
    <div class="section-intro">
      <div>
        <p class="eyebrow">Equipment</p>
        <h2>Reserve high-demand equipment with structured time slots.</h2>
      </div>
    </div>

    <div class="card-grid">
      <article v-for="item in equipment" :key="item.id" class="booking-card card-surface">
        <div class="equipment-card-layout equipment-card-layout--stacked">
          <div class="equipment-visual equipment-visual--stacked">
            <img :src="resolveEquipmentImage(item)" :alt="item.name" @error="handleImageError" />
          </div>

          <div class="equipment-card-content">
            <div class="booking-card__header">
              <div>
                <p class="chip">{{ item.category }}</p>
                <h3>{{ item.name }}</h3>
              </div>
              <span class="capacity-pill">{{ item.quantity }} units</span>
            </div>

            <p class="muted-copy">{{ item.description || 'No equipment description available.' }}</p>

            <div class="meta-grid">
              <span><strong>Zone</strong>{{ item.location }}</span>
              <span><strong>Window</strong>{{ item.availabilityWindow }}</span>
              <span><strong>Status</strong>{{ item.status === 'ACTIVE' ? 'Available' : 'Unavailable' }}</span>
              <span><strong>Category</strong>{{ item.category }}</span>
            </div>

            <form class="inline-form inline-form--compact" @submit.prevent="submitEquipmentBooking(item.id)">
              <label>
                Reservation date
                <input v-model="bookingForms[item.id].reservationDate" type="date" />
              </label>
              <label>
                Start time
                <input v-model="bookingForms[item.id].startTime" type="time" />
              </label>
              <label>
                End time
                <input v-model="bookingForms[item.id].endTime" type="time" />
              </label>
              <label class="full-width">
                Session notes
                <input v-model.trim="bookingForms[item.id].notes" placeholder="Optional notes for this booking" />
              </label>
              <button class="primary-btn" :disabled="item.status !== 'ACTIVE'">Reserve equipment</button>
            </form>
          </div>
        </div>
      </article>
    </div>
  </section>
</template>

<script setup>
import { onMounted, reactive, ref } from 'vue'
import http from '../api/http'
import { notify } from '../stores/ui'

const fallbackImage = '/equipment-images/equipment-fallback.svg'
const equipment = ref([])
const bookingForms = reactive({})

function createBookingForm() {
  return {
    reservationDate: '',
    startTime: '',
    endTime: '',
    notes: ''
  }
}

function normalizeTime(value) {
  if (!value) return value
  return value.length === 5 ? `${value}:00` : value
}

function ensureForm(id) {
  if (!bookingForms[id]) {
    bookingForms[id] = createBookingForm()
  }
}

function resolveEquipmentImage(item) {
  return item.imageUrl || fallbackImage
}

function handleImageError(event) {
  if (event.target.src.endsWith(fallbackImage)) {
    return
  }
  event.target.src = fallbackImage
}

async function loadEquipment() {
  const res = await http.get('/equipment')
  equipment.value = res.data
  equipment.value.forEach((item) => ensureForm(item.id))
}

async function submitEquipmentBooking(equipmentId) {
  try {
    const form = bookingForms[equipmentId]
    await http.post('/equipment-reservations', {
      equipmentId,
      reservationDate: form.reservationDate,
      startTime: normalizeTime(form.startTime),
      endTime: normalizeTime(form.endTime),
      notes: form.notes
    })
    bookingForms[equipmentId] = createBookingForm()
    notify('Equipment booking confirmed.')
  } catch (error) {
    notify(String(error))
  }
}

onMounted(loadEquipment)
</script>
