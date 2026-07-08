import axios from 'axios'

const api = axios.create({
  baseURL: '/api',
  timeout: 5000
})

export const bookApi = {
  getAllBooks: () => api.get('/books'),
  getBookById: (id) => api.get(`/books/${id}`),
  searchBooks: (keyword) => api.get('/books/search', { params: { keyword } }),
  addBook: (book) => api.post('/books', book),
  updateBook: (id, book) => api.put(`/books/${id}`, book),
  deleteBook: (id) => api.delete(`/books/${id}`)
}

export const borrowerApi = {
  getAllBorrowers: () => api.get('/borrowers'),
  getBorrowerById: (id) => api.get(`/borrowers/${id}`),
  addBorrower: (borrower) => api.post('/borrowers', borrower),
  updateBorrower: (id, borrower) => api.put(`/borrowers/${id}`, borrower),
  deleteBorrower: (id) => api.delete(`/borrowers/${id}`),
  getBorrowRecords: (id) => api.get(`/borrowers/${id}/records`)
}

export const borrowApi = {
  borrowBook: (bookNumber, borrowerNumber) => api.post('/borrow', { bookNumber, borrowerNumber }),
  returnBook: (recordId) => api.post(`/borrow/return/${recordId}`),
  getAllBorrowRecords: () => api.get('/borrow')
}

export default api