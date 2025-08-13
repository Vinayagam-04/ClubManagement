import React, { useState, useEffect } from 'react'
import { ClubsApi, apiFetch, AdminApi } from '../api/client.js'
import { useAuth } from '../state/AuthContext.jsx'

export default function Admin() {
  const { role } = useAuth()
  const [userForm, setUserForm] = useState({ username: '', password: '', email: '', role: 'STUDENT' })
  const [clubForm, setClubForm] = useState({ name: '', description: '', leaderId: '' })
  const [users, setUsers] = useState([])
  const [clubs, setClubs] = useState([])
  const [loading, setLoading] = useState(false)
  const [activeTab, setActiveTab] = useState('create')

  const isAdmin = role === 'ADMIN'

  // Load existing users and clubs
  useEffect(() => {
    if (isAdmin) {
      loadUsers()
      loadClubs()
    }
  }, [isAdmin])

  const loadUsers = async () => {
    try {
      const response = await apiFetch('/api/admin/users')
      setUsers(response || [])
    } catch (error) {
      window.showToast(`Failed to load users: ${error.message}`, 'error')
    }
  }

  const loadClubs = async () => {
    try {
      const response = await ClubsApi.list(0, 100) // Load more clubs for admin view
      setClubs(response || [])
    } catch (error) {
      window.showToast(`Failed to load clubs: ${error.message}`, 'error')
    }
  }

  const createUser = async (e) => {
    e.preventDefault()
    setLoading(true)
    try {
      const res = await apiFetch('/api/admin/users', { method: 'POST', body: userForm })
      window.showToast(`User "${userForm.username}" created successfully!`, 'success')
      setUserForm({ username: '', password: '', email: '', role: 'STUDENT' })
      loadUsers() // Refresh the list
    } catch (error) {
      window.showToast(`Failed to create user: ${error.message}`, 'error')
    } finally {
      setLoading(false)
    }
  }

  const createClub = async (e) => {
    e.preventDefault()
    setLoading(true)
    try {
      const payload = { ...clubForm, leaderId: clubForm.leaderId ? Number(clubForm.leaderId) : null }
      const res = await ClubsApi.create(payload)
      window.showToast(`Club "${clubForm.name}" created successfully!`, 'success')
      setClubForm({ name: '', description: '', leaderId: '' })
      loadClubs() // Refresh the list
    } catch (error) {
      window.showToast(`Failed to create club: ${error.message}`, 'error')
    } finally {
      setLoading(false)
    }
  }

  const deleteUser = async (id, username) => {
    if (!confirm(`Are you sure you want to delete user "${username}"?`)) return
    
    try {
      await apiFetch(`/api/admin/users/${id}`, { method: 'DELETE' })
      window.showToast(`User "${username}" deleted successfully!`, 'success')
      loadUsers() // Refresh the list
    } catch (error) {
      window.showToast(`Failed to delete user: ${error.message}`, 'error')
    }
  }

  const deleteClub = async (id, name) => {
    if (!confirm(`Are you sure you want to delete club "${name}"?`)) return
    
    try {
      await apiFetch(`/api/admin/clubs/${id}`, { method: 'DELETE' })
      window.showToast(`Club "${name}" deleted successfully!`, 'success')
      loadClubs() // Refresh the list
    } catch (error) {
      window.showToast(`Failed to delete club: ${error.message}`, 'error')
    }
  }

  const updateUser = async (user) => {
    try {
      const updatedUser = { ...user }
      delete updatedUser.password // Don't send password in update
      await apiFetch(`/api/admin/users/${user.id}`, { method: 'PUT', body: updatedUser })
      window.showToast(`User "${user.username}" updated successfully!`, 'success')
      loadUsers() // Refresh the list
    } catch (error) {
      window.showToast(`Failed to update user: ${error.message}`, 'error')
    }
  }

  const updateClub = async (club) => {
    try {
      const clubDTO = {
        name: club.name,
        description: club.description,
        leaderId: club.leader?.id || null
      }
      await AdminApi.updateClub(club.id, clubDTO)
      window.showToast(`Club "${club.name}" updated successfully!`, 'success')
      loadClubs() // Refresh the list
    } catch (error) {
      window.showToast(`Failed to update club: ${error.message}`, 'error')
    }
  }

  if (!isAdmin) return <div className="error">Admin only</div>

  return (
    <div className="admin-page">
      <h2>Admin Dashboard</h2>
      
      {/* Tab Navigation */}
      <div className="admin-tabs">
        <button 
          className={`tab-btn ${activeTab === 'create' ? 'active' : ''}`}
          onClick={() => setActiveTab('create')}
        >
          Create
        </button>
        <button 
          className={`tab-btn ${activeTab === 'manage' ? 'active' : ''}`}
          onClick={() => setActiveTab('manage')}
        >
          Manage
        </button>
      </div>

      {activeTab === 'create' && (
        <div className="grid">
          <div className="card">
            <h3>Create User</h3>
            <form onSubmit={createUser} className="form">
              <label>
                Username
                <input 
                  value={userForm.username} 
                  onChange={(e) => setUserForm({ ...userForm, username: e.target.value })} 
                  required 
                  disabled={loading}
                />
              </label>
              <label>
                Password
                <input 
                  type="password" 
                  value={userForm.password} 
                  onChange={(e) => setUserForm({ ...userForm, password: e.target.value })} 
                  required 
                  disabled={loading}
                />
              </label>
              <label>
                Email
                <input 
                  type="email" 
                  value={userForm.email} 
                  onChange={(e) => setUserForm({ ...userForm, email: e.target.value })} 
                  required 
                  disabled={loading}
                />
              </label>
              <label>
                Role
                <select 
                  value={userForm.role} 
                  onChange={(e) => setUserForm({ ...userForm, role: e.target.value })}
                  disabled={loading}
                >
                  <option value="STUDENT">STUDENT</option>
                  <option value="CLUB_LEADER">CLUB_LEADER</option>
                  <option value="ADMIN">ADMIN</option>
                </select>
              </label>
              <button type="submit" disabled={loading}>
                {loading ? 'Creating...' : 'Create User'}
              </button>
            </form>
          </div>

          <div className="card">
            <h3>Create Club</h3>
            <form onSubmit={createClub} className="form">
              <label>
                Club Name
                <input 
                  value={clubForm.name} 
                  onChange={(e) => setClubForm({ ...clubForm, name: e.target.value })} 
                  required 
                  disabled={loading}
                />
              </label>
              <label>
                Description
                <textarea 
                  value={clubForm.description} 
                  onChange={(e) => setClubForm({ ...clubForm, description: e.target.value })} 
                  required 
                  disabled={loading}
                  rows="3"
                />
              </label>
              <label>
                Leader ID (optional)
                <input 
                  type="number"
                  value={clubForm.leaderId} 
                  onChange={(e) => setClubForm({ ...clubForm, leaderId: e.target.value })} 
                  placeholder="Leave empty to create without leader"
                  disabled={loading}
                />
              </label>
              <button type="submit" disabled={loading}>
                {loading ? 'Creating...' : 'Create Club'}
              </button>
            </form>
          </div>
        </div>
      )}

      {activeTab === 'manage' && (
        <div className="manage-section">
          <div className="card">
            <h3>Manage Users</h3>
            <div className="table-container">
              <table className="admin-table">
                <thead>
                  <tr>
                    <th>ID</th>
                    <th>Username</th>
                    <th>Email</th>
                    <th>Role</th>
                    <th>Actions</th>
                  </tr>
                </thead>
                <tbody>
                  {users.map(user => (
                    <tr key={user.id}>
                      <td>{user.id}</td>
                      <td>{user.username}</td>
                      <td>{user.email}</td>
                      <td>{user.role}</td>
                      <td>
                        <button 
                          className="btn-small secondary"
                          onClick={() => updateUser(user)}
                        >
                          Update
                        </button>
                        <button 
                          className="btn-small danger"
                          onClick={() => deleteUser(user.id, user.username)}
                        >
                          Delete
                        </button>
                      </td>
                    </tr>
                  ))}
                </tbody>
              </table>
            </div>
          </div>

          <div className="card">
            <h3>Manage Clubs</h3>
            <div className="table-container">
              <table className="admin-table">
                <thead>
                  <tr>
                    <th>ID</th>
                    <th>Name</th>
                    <th>Description</th>
                    <th>Leader</th>
                    <th>Actions</th>
                  </tr>
                </thead>
                <tbody>
                  {clubs.map(club => (
                    <tr key={club.id}>
                      <td>{club.id}</td>
                      <td>{club.name}</td>
                      <td>{club.description}</td>
                      <td>{club.leader?.username || 'No leader'}</td>
                      <td>
                        <button 
                          className="btn-small secondary"
                          onClick={() => updateClub(club)}
                        >
                          Update
                        </button>
                        <button 
                          className="btn-small danger"
                          onClick={() => deleteClub(club.id, club.name)}
                        >
                          Delete
                        </button>
                      </td>
                    </tr>
                  ))}
                </tbody>
              </table>
            </div>
          </div>
        </div>
      )}
    </div>
  )
}

