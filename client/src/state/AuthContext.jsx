import React, { createContext, useContext, useEffect, useMemo, useState } from 'react'

const AuthContext = createContext(null)

export function AuthProvider({ children }) {
  const [token, setToken] = useState(() => localStorage.getItem('token') || '')
  const [username, setUsername] = useState(() => localStorage.getItem('username') || '')
  const [role, setRole] = useState(() => localStorage.getItem('role') || '')
  const [userId, setUserId] = useState(() => localStorage.getItem('userId') || '')

  useEffect(() => {
    if (token) localStorage.setItem('token', token); else localStorage.removeItem('token')
  }, [token])
  useEffect(() => {
    if (username) localStorage.setItem('username', username); else localStorage.removeItem('username')
  }, [username])
  useEffect(() => {
    if (role) localStorage.setItem('role', role); else localStorage.removeItem('role')
  }, [role])
  useEffect(() => {
    if (userId) localStorage.setItem('userId', userId); else localStorage.removeItem('userId')
  }, [userId])

  const login = ({ token, username, role }) => {
    setToken(token)
    setUsername(username)
    setRole(role)
  }

  const logout = () => {
    setToken('')
    setUsername('')
    setRole('')
  }

  const value = useMemo(() => ({ token, username, role, userId, setUserId, login, logout }), [token, username, role, userId])
  return <AuthContext.Provider value={value}>{children}</AuthContext.Provider>
}

export function useAuth() {
  const ctx = useContext(AuthContext)
  if (!ctx) throw new Error('useAuth must be used within AuthProvider')
  return ctx
}

