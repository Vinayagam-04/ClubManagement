import React, { useEffect, useState } from 'react'
import { useParams } from 'react-router-dom'
import { ActivitiesApi, ClubsApi, MembershipApi } from '../api/client.js'
import { useAuth } from '../state/AuthContext.jsx'

export default function ClubDetails() {
  const { id } = useParams()
  const { role, userId } = useAuth()
  const [club, setClub] = useState(null)
  const [activities, setActivities] = useState([])
  const [error, setError] = useState('')

  const [newActivity, setNewActivity] = useState({ title: '', description: '', date: '' })

  useEffect(() => {
    let mounted = true
    Promise.all([ClubsApi.get(id), ActivitiesApi.listByClub(id)])
      .then(([clubData, activityData]) => {
        if (!mounted) return
        setClub(clubData)
        setActivities(activityData)
      })
      .catch((e) => setError(e.message))
    return () => (mounted = false)
  }, [id])

  const handleJoin = async () => {
    try {
      const uid = userId || prompt('Enter your userId (temporary until /api/me exists)')
      if (!uid) return
      await MembershipApi.join(uid, id)
      window.showToast(`Successfully joined ${club.name}!`, 'success')
      // Refresh club data to update member count
      const refreshedClub = await ClubsApi.get(id)
      setClub(refreshedClub)
    } catch (e) {
      window.showToast(`Failed to join club: ${e.message}`, 'error')
    }
  }

  const handleLeave = async () => {
    try {
      const uid = userId || prompt('Enter your userId (temporary until /api/me exists)')
      if (!uid) return
      await MembershipApi.leave(uid, id)
      window.showToast(`Successfully left ${club.name}`, 'info')
      // Refresh club data to update member count
      const refreshedClub = await ClubsApi.get(id)
      setClub(refreshedClub)
    } catch (e) {
      window.showToast(`Failed to leave club: ${e.message}`, 'error')
    }
  }

  const createActivity = async (e) => {
    e.preventDefault()
    try {
      const payload = { ...newActivity }
      await ActivitiesApi.create(id, payload)
      window.showToast(`Activity "${newActivity.title}" created successfully!`, 'success')
      const refreshed = await ActivitiesApi.listByClub(id)
      setActivities(refreshed)
      setNewActivity({ title: '', description: '', date: '' })
    } catch (e) {
      window.showToast(`Failed to create activity: ${e.message}`, 'error')
    }
  }

  if (error) return <div className="error">{error}</div>
  if (!club) return <div>Loading...</div>

  return (
    <div>
      <h2>{club.name}</h2>
      <p>{club.description}</p>
      <div className="row">
        <button onClick={handleJoin}>Join</button>
        <button onClick={handleLeave} className="secondary">Leave</button>
      </div>

      <h3>Activities</h3>
      {activities.length === 0 ? (
        <p className="muted">No activities yet</p>
      ) : (
        <ul className="list">
          {activities.map((a) => (
            <li key={a.id}>
              <strong>{a.title}</strong> — {a.description} {a.date ? `(${new Date(a.date).toLocaleString()})` : ''}
            </li>
          ))}
        </ul>
      )}

      {role === 'CLUB_LEADER' || role === 'ADMIN' ? (
        <div className="card">
          <h4>Create Activity</h4>
          <form onSubmit={createActivity} className="form">
            <label>
              Title
              <input value={newActivity.title} onChange={(e) => setNewActivity({ ...newActivity, title: e.target.value })} required />
            </label>
            <label>
              Description
              <input value={newActivity.description} onChange={(e) => setNewActivity({ ...newActivity, description: e.target.value })} required />
            </label>
            <label>
              Date/Time
              <input type="datetime-local" value={newActivity.date} onChange={(e) => setNewActivity({ ...newActivity, date: e.target.value })} />
            </label>
            <button type="submit">Create</button>
          </form>
        </div>
      ) : null}
    </div>
  )
}

