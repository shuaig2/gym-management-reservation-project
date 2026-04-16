import { reactive } from 'vue'

export const uiState = reactive({
  toastVisible: false,
  toastMessage: '',
  confirmVisible: false,
  confirmMessage: '',
  confirmTitle: 'Please confirm',
  confirmLabel: 'Confirm',
  cancelLabel: 'Cancel',
  confirmResolver: null
})

let toastTimer = null

export function notify(message) {
  uiState.toastMessage = message
  uiState.toastVisible = true
  if (toastTimer) {
    clearTimeout(toastTimer)
  }
  toastTimer = setTimeout(() => {
    uiState.toastVisible = false
    uiState.toastMessage = ''
  }, 2600)
}

export function confirmAction(message, options = {}) {
  uiState.confirmTitle = options.title || 'Please confirm'
  uiState.confirmMessage = message
  uiState.confirmLabel = options.confirmLabel || 'Confirm'
  uiState.cancelLabel = options.cancelLabel || 'Cancel'
  uiState.confirmVisible = true

  return new Promise((resolve) => {
    uiState.confirmResolver = resolve
  })
}

export function resolveConfirm(result) {
  if (uiState.confirmResolver) {
    uiState.confirmResolver(result)
  }
  uiState.confirmVisible = false
  uiState.confirmMessage = ''
  uiState.confirmResolver = null
}
