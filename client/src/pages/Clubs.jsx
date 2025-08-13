import React, { useEffect, useState } from 'react'
import { Link } from 'react-router-dom'
import { ClubsApi } from '../api/client.js'
import { useAuth } from '../state/AuthContext.jsx'

export default function Clubs() {
  const { token } = useAuth()
  const [clubs, setClubs] = useState([])
  const [loading, setLoading] = useState(true)
  const [error, setError] = useState('')

  const getClubIcon = (memberCount) => {
    if (memberCount >= 10) return '🏛️' // Large club
    if (memberCount >= 5) return '🏢' // Medium club
    if (memberCount >= 1) return '🏠' // Small club
    return '🏢' // Empty club
  }

  const getMemberCountColor = (memberCount) => {
    if (memberCount >= 10) return 'var(--success)' // Green for large clubs
    if (memberCount >= 5) return 'var(--warning)' // Yellow for medium clubs
    if (memberCount >= 1) return 'var(--accent)' // Blue for small clubs
    return 'var(--muted)' // Gray for empty clubs
  }

  const getMemberCountStyle = (memberCount) => {
    const color = getMemberCountColor(memberCount)
    return {
      '--member-count-color': color
    }
  }

  useEffect(() => {
    let mounted = true
    
    // Don't make API call if user is not authenticated
    if (!token) {
      setLoading(false)
      return
    }
    
    setLoading(true)
    setError('')
    
    ClubsApi.list()
      .then((data) => mounted && setClubs(data))
      .catch((e) => mounted && setError(e.message))
      .finally(() => mounted && setLoading(false))
    return () => (mounted = false)
  }, [token])

  // Show login prompt if user is not authenticated
  if (!token) {
    return (
      <div className="auth-required">
        <div className="auth-required-icon">🔐</div>
        <h2>Authentication Required</h2>
        <p>Please log in to view and join clubs.</p>
        <Link to="/login" className="btn primary-btn">
          <span className="btn-icon">🔑</span>
          Go to Login
        </Link>
      </div>
    )
  }

  if (loading) {
    return (
      <div className="loading-container">
        <div className="loading-spinner"></div>
        <p className="loading-text">Discovering amazing clubs...</p>
      </div>
    )
  }

  if (error) {
    return (
      <div className="error-container">
        <div className="error-icon">⚠️</div>
        <h3>Oops! Something went wrong</h3>
        <p className="error">{error}</p>
        <button onClick={() => window.location.reload()} className="btn">
          <span className="btn-icon">🔄</span>
          Try Again
        </button>
      </div>
    )
  }

  return (
    <div className="clubs-page">
      <div className="page-header">
        <h1>🎯 Discover Clubs</h1>
        <p className="page-subtitle">
          Join exciting communities and connect with like-minded students
        </p>
      </div>
      
      {clubs.length === 0 ? (
        <div className="empty-state">
          <div className="empty-icon">🏢</div>
          <h3>No clubs available yet</h3>
          <p>Check back later for new clubs or contact an administrator to create one.</p>
        </div>
      ) : (
        <div className="grid">
          {clubs.map((club, index) => (
            <div key={club.id} className="card club-card" style={{ animationDelay: `${index * 0.1}s` }}>
              <div className="card-header">
                <div className="club-icon">{getClubIcon(club.memberCount || 0)}</div>
                <h3>{club.name}</h3>
                {(club.memberCount || 0) === 0 && (
                  <span className="club-badge new-badge">New</span>
                )}
                {(club.memberCount || 0) >= 5 && (
                  <span className="club-badge popular-badge">Popular</span>
                )}
              </div>
              
              <div className="card-content">
                <p className="club-description">{club.description}</p>
                
                <div className="club-stats">
                  <div className="stat">
                    <span className="stat-icon">👥</span>
                    <span className="stat-label">Members</span>
                    <span 
                      className="stat-value member-count"
                      style={getMemberCountStyle(club.memberCount || 0)}
                    >
                      {club.memberCount || 0}
                    </span>
                  </div>
                  <div className="stat">
                    <span className="stat-icon">📅</span>
                    <span className="stat-label">Created</span>
                    <span className="stat-value">Recently</span>
                  </div>
                </div>
              </div>
              
              <div className="card-actions">
                <Link className="btn primary-btn" to={`/clubs/${club.id}`}>
                  <span className="btn-icon">🔍</span>
                  View Details
                </Link>
                <Link className="btn secondary-btn" to={`/chat/${club.id}`}>
                  <span className="btn-icon">💬</span>
                  Join Chat
                </Link>
              </div>
            </div>
          ))}
        </div>
      )}
    </div>
  )
}

