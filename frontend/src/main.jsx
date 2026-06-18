import React from 'react'
import ReactDOM from 'react-dom/client'
import { BrowserRouter, Routes, Route, Navigate } from 'react-router-dom'
import App from './App'
import Dashboard from './pages/Dashboard'
import LogActivity from './pages/LogActivity'
import Quests from './pages/Quests'
import History from './pages/History'
import Setup from './pages/Setup'
import Settings from './pages/Settings'
import './styles.css'

ReactDOM.createRoot(document.getElementById('root')).render(
  <React.StrictMode>
    <BrowserRouter>
      <Routes>
        <Route path="/" element={<App />}>
          <Route index element={<Dashboard />} />
          <Route path="log" element={<LogActivity />} />
          <Route path="quests" element={<Quests />} />
          <Route path="history" element={<History />} />
          <Route path="setup" element={<Setup />} />
          <Route path="settings" element={<Settings />} />
        </Route>
      </Routes>
    </BrowserRouter>
  </React.StrictMode>
)
