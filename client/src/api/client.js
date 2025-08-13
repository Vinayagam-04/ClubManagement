// Simple fetch wrapper that injects JWT from localStorage and handles JSON

export async function apiFetch(path, { method = 'GET', headers = {}, body } = {}) {
  const token = localStorage.getItem('token')
  const finalHeaders = {
    'Content-Type': 'application/json',
    ...headers,
  }
  if (token) finalHeaders['Authorization'] = `Bearer ${token}`

  const res = await fetch(path, {
    method,
    headers: finalHeaders,
    body: body ? JSON.stringify(body) : undefined,
  })

  if (!res.ok) {
    const text = await res.text().catch(() => '')
    throw new Error(text || `Request failed: ${res.status}`)
  }

  const contentType = res.headers.get('Content-Type') || ''
  if (contentType.includes('application/json')) return res.json()
  return res.text()
}

export const AuthApi = {
  login: (username, password) => apiFetch('/api/auth/login', { method: 'POST', body: { username, password } }),
}

export const ClubsApi = {
  list: (page = 0, size = 10) => apiFetch(`/api/clubs?page=${page}&size=${size}`),
  get: (id) => apiFetch(`/api/clubs/${id}`),
  create: (payload) => apiFetch('/api/clubs', { method: 'POST', body: payload }),
  update: (id, payload) => apiFetch(`/api/clubs/${id}`, { method: 'PUT', body: payload }),
  delete: (id) => apiFetch(`/api/clubs/${id}`, { method: 'DELETE' }),
}

export const AdminApi = {
  // User management
  listUsers: () => apiFetch('/api/admin/users'),
  createUser: (user) => apiFetch('/api/admin/users', { method: 'POST', body: user }),
  updateUser: (id, user) => apiFetch(`/api/admin/users/${id}`, { method: 'PUT', body: user }),
  deleteUser: (id) => apiFetch(`/api/admin/users/${id}`, { method: 'DELETE' }),
  
  // Club management
  createClub: (club) => apiFetch('/api/admin/clubs', { method: 'POST', body: club }),
  updateClub: (id, club) => apiFetch(`/api/admin/clubs/${id}`, { method: 'PUT', body: club }),
  deleteClub: (id) => apiFetch(`/api/admin/clubs/${id}`, { method: 'DELETE' }),
}

export const ActivitiesApi = {
  listByClub: (clubId, page = 0, size = 10) => apiFetch(`/api/activities/club/${clubId}?page=${page}&size=${size}`),
  create: (clubId, payload) => apiFetch(`/api/activities/club/${clubId}`, { method: 'POST', body: payload }),
}

export const MembershipApi = {
  join: (userId, clubId) => apiFetch(`/api/memberships?userId=${userId}&clubId=${clubId}`, { method: 'POST' }),
  leave: (userId, clubId) => apiFetch(`/api/memberships?userId=${userId}&clubId=${clubId}`, { method: 'DELETE' }),
}

export const ChatApi = {
  history: (clubId) => apiFetch(`/api/chat/club/${clubId}`),
}

