<template>
  <div class="app-shell">
    <div class="ambient ambient-one"></div>
    <div class="ambient ambient-two"></div>
    <AppHeader />
    <FeedbackBar />
    <main class="page-shell" :class="{ 'page-shell--centered': !authState.token }">
      <router-view />
    </main>
  </div>
</template>

<script setup>
import AppHeader from './components/AppHeader.vue'
import FeedbackBar from './components/FeedbackBar.vue'
import { authState } from './stores/auth'
</script>
