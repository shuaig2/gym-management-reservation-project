<template>
  <section class="content-stack">
    <div class="section-intro">
      <div>
        <p class="eyebrow">Announcements</p>
        <h2>Operational updates, service notices, and scheduling alerts.</h2>
      </div>
    </div>

    <div class="notice-list">
      <article v-for="item in announcements" :key="item.id" class="notice-item card-surface">
        <div>
          <h4>{{ item.title }}</h4>
          <p>{{ item.content }}</p>
        </div>
        <time>{{ formatDateTime(item.publishTime) }}</time>
      </article>
      <p v-if="!announcements.length" class="empty-text">No announcements published yet.</p>
    </div>
  </section>
</template>

<script setup>
import { onMounted, ref } from 'vue'
import http from '../api/http'

const announcements = ref([])

function formatDateTime(value) {
  return value ? value.replace('T', ' ') : ''
}

async function loadAnnouncements() {
  const res = await http.get('/announcements')
  announcements.value = res.data
}

onMounted(loadAnnouncements)
</script>
