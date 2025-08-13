import React from 'react'
import { Link, useNavigate } from 'react-router-dom'
import { useAuth } from '../state/AuthContext.jsx'

export default function Navbar() {
  const navigate = useNavigate()
  const { token, username, role, userId, setUserId, logout } = useAuth()

  const handleLogout = () => {
    logout()
    navigate('/login')
  }

  const getRoleColor = (role) => {
    switch (role?.toLowerCase()) {
      case 'admin':
        return 'var(--danger)'
      case 'student':
        return 'var(--success)'
      default:
        return 'var(--accent)'
    }
  }

  const getInitials = (name) => {
    return name
      ?.split(' ')
      .map(word => word[0])
      .join('')
      .toUpperCase()
      .slice(0, 2) || 'U'
  }

  return (
    <nav className="nav">
      <div className="nav-left">
        <div className="brand">
          <span className="brand-icon">🎓</span>
          Club Portal
        </div>
      </div>
      
      <div className="nav-center">
        <div className="links">
          {token && (
            <>
              <Link to="/" className="nav-link">
                <span className="nav-icon">🏠</span>
                Clubs
              </Link>
              {role?.toLowerCase() === 'admin' && (
                <Link to="/admin" className="nav-link">
                  <span className="nav-icon">⚙️</span>
                  Admin
                </Link>
              )}
            </>
          )}
        </div>
      </div>
      
      <div className="nav-right">
        <div className="auth">
          {token ? (
            <>
              <div className="user-info">
                <div 
                  className="user-avatar"
                  style={{ background: getRoleColor(role) }}
                  title={`Role: ${role}`}
                >
                  {getInitials(username)}
                </div>
                <div className="user-details">
                  <span className="username">{username}</span>
                  <span className="user-role">{role}</span>
                </div>
              </div>
              
              <div className="userid-section">
                <label htmlFor="userId" className="userid-label">User ID</label>
                <input
                  id="userId"
                  className="userid-input"
                  placeholder="Enter user ID"
                  value={userId}
                  onChange={(e) => setUserId(e.target.value)}
                />
              </div>
              
              <button onClick={handleLogout} className="logout-btn">
                <span className="btn-icon">🚪</span>
                Logout
              </button>
            </>
          ) : (
            <Link to="/login" className="login-link">
              <span className="btn-icon">🔑</span>
              Login
            </Link>
          )}
        </div>
      </div>
    </nav>
  )
}

