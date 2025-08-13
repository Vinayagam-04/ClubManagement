import React from 'react'
import { Routes, Route, Navigate } from 'react-router-dom'
import Navbar from './components/Navbar.jsx'
import ToastContainer from './components/ToastContainer.jsx'
import Login from './pages/Login.jsx'
import Clubs from './pages/Clubs.jsx'
import ClubDetails from './pages/ClubDetails.jsx'
import Chat from './pages/Chat.jsx'
import Admin from './pages/Admin.jsx'
import NotFound from './pages/NotFound.jsx'
import { useAuth } from './state/AuthContext.jsx'

function PrivateRoute({ children }) {
  const { token } = useAuth()
  return token ? children : <Navigate to="/login" replace />
}

export default function App() {
  return (
    <div className="app">
      <Navbar />
      <ToastContainer />
      <div className="container">
        <Routes>
          <Route path="/login" element={<Login />} />
          <Route
            path="/"
            element={
              <PrivateRoute>
                <Clubs />
              </PrivateRoute>
            }
          />
          <Route
            path="/clubs/:id"
            element={
              <PrivateRoute>
                <ClubDetails />
              </PrivateRoute>
            }
          />
          <Route
            path="/chat/:clubId"
            element={
              <PrivateRoute>
                <Chat />
              </PrivateRoute>
            }
          />
          <Route
            path="/admin"
            element={
              <PrivateRoute>
                <Admin />
              </PrivateRoute>
            }
          />
          <Route path="*" element={<NotFound />} />
        </Routes>
      </div>
    </div>
  )
}

