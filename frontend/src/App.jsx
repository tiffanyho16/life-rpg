import { Outlet, NavLink, useNavigate } from 'react-router-dom'
import { useEffect, useState } from 'react'
import { api } from './api/client'

export default function App() {
  const [hasCharacter, setHasCharacter] = useState(null)
  const navigate = useNavigate()

  useEffect(() => {
    api.getCharacter()
      .then(() => setHasCharacter(true))
      .catch(() => {
        setHasCharacter(false)
        navigate('/setup')
      })
  }, [])

  return (
    <div className="app">
      <nav className="sidebar">
        <div className="sidebar-title">⚔ Life RPG</div>
        <NavLink to="/" end className={({ isActive }) => isActive ? 'nav-link active' : 'nav-link'}>Dashboard</NavLink>
        <NavLink to="/log" className={({ isActive }) => isActive ? 'nav-link active' : 'nav-link'}>Log Activity</NavLink>
        <NavLink to="/quests" className={({ isActive }) => isActive ? 'nav-link active' : 'nav-link'}>Quests</NavLink>
        <NavLink to="/history" className={({ isActive }) => isActive ? 'nav-link active' : 'nav-link'}>History</NavLink>
        <NavLink to="/settings" className={({ isActive }) => isActive ? 'nav-link active' : 'nav-link'}>Settings</NavLink>
      </nav>
      <main className="content">
        <Outlet />
      </main>
    </div>
  )
}
