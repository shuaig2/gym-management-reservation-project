import { createRouter, createWebHashHistory } from 'vue-router'
import { authState, isAdmin } from '../stores/auth'
import LoginView from '../views/LoginView.vue'
import HomeView from '../views/HomeView.vue'
import CoursesView from '../views/CoursesView.vue'
import EquipmentView from '../views/EquipmentView.vue'
import ReservationsView from '../views/ReservationsView.vue'
import AnnouncementsView from '../views/AnnouncementsView.vue'
import AdminView from '../views/AdminView.vue'

const router = createRouter({
  history: createWebHashHistory(),
  routes: [
    { path: '/login', component: LoginView, meta: { guestOnly: true } },
    { path: '/', component: HomeView, meta: { requiresAuth: true } },
    { path: '/courses', component: CoursesView, meta: { requiresAuth: true } },
    { path: '/equipment', component: EquipmentView, meta: { requiresAuth: true } },
    { path: '/bookings', component: ReservationsView, meta: { requiresAuth: true } },
    { path: '/announcements', component: AnnouncementsView, meta: { requiresAuth: true } },
    { path: '/admin', component: AdminView, meta: { requiresAuth: true, adminOnly: true } }
  ]
})

router.beforeEach((to) => {
  if (to.meta.requiresAuth && !authState.token) {
    return '/login'
  }
  if (to.meta.guestOnly && authState.token) {
    return '/'
  }
  if (to.meta.adminOnly && !isAdmin()) {
    return '/'
  }
  return true
})

export default router
