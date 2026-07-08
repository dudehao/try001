import { createRouter, createWebHistory } from 'vue-router'
import BookManagement from './views/BookManagement.vue'
import BorrowerManagement from './views/BorrowerManagement.vue'
import BorrowManagement from './views/BorrowManagement.vue'

const routes = [
  { path: '/', redirect: '/books' },
  { path: '/books', name: 'BookManagement', component: BookManagement },
  { path: '/borrowers', name: 'BorrowerManagement', component: BorrowerManagement },
  { path: '/borrow', name: 'BorrowManagement', component: BorrowManagement }
]

const router = createRouter({
  history: createWebHistory(),
  routes
})

export default router