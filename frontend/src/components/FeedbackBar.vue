<template>
  <Transition name="toast-fade">
    <div v-if="uiState.toastVisible" class="toast-bar">
      {{ uiState.toastMessage }}
    </div>
  </Transition>

  <Transition name="confirm-slide">
    <div v-if="uiState.confirmVisible" class="confirm-strip">
      <div class="confirm-strip__body">
        <strong>{{ uiState.confirmTitle }}</strong>
        <span>{{ uiState.confirmMessage }}</span>
      </div>
      <div class="confirm-strip__actions">
        <button class="secondary-btn" @click="resolveConfirm(false)">{{ uiState.cancelLabel }}</button>
        <button class="primary-btn" @click="resolveConfirm(true)">{{ uiState.confirmLabel }}</button>
      </div>
    </div>
  </Transition>
</template>

<script setup>
import { resolveConfirm, uiState } from '../stores/ui'
</script>
