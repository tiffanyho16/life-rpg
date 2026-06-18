import { useState } from 'react'
import { useNavigate } from 'react-router-dom'
import { api } from '../api/client'

export default function Settings() {
  const [confirm, setConfirm] = useState(null) // 'progress' | 'all'
  const [message, setMessage] = useState('')
  const navigate = useNavigate()

  async function handleReset() {
    try {
      if (confirm === 'progress') {
        await api.resetProgress()
        setMessage('Progress wiped. Your character is intact.')
      } else {
        await api.resetAll()
        setMessage('Full reset done. Redirecting to setup…')
        setTimeout(() => navigate('/setup'), 1500)
      }
    } catch (err) {
      setMessage('Error: ' + err.message)
    }
    setConfirm(null)
  }

  return (
    <div className="settings-page">
      <h1 className="rune-title">Settings</h1>

      <section className="settings-section">
        <h2 className="section-title">Danger Zone</h2>

        <div className="danger-card">
          <div className="danger-row">
            <div>
              <strong>Reset Progress</strong>
              <p className="danger-desc">Wipes all activity logs and quest completions. Your character name and class are kept.</p>
            </div>
            <button className="btn-danger" onClick={() => setConfirm('progress')}>Reset Progress</button>
          </div>

          <div className="danger-row">
            <div>
              <strong>Full Reset</strong>
              <p className="danger-desc">Deletes everything including your character. You'll start from scratch.</p>
            </div>
            <button className="btn-danger btn-danger-full" onClick={() => setConfirm('all')}>Full Reset</button>
          </div>
        </div>

        {confirm && (
          <div className="confirm-dialog">
            <p>
              {confirm === 'progress'
                ? 'Wipe all activities and quest logs? This cannot be undone.'
                : 'Delete everything including your character? This cannot be undone.'}
            </p>
            <div className="confirm-actions">
              <button className="btn-danger" onClick={handleReset}>Yes, do it</button>
              <button className="btn-secondary" onClick={() => setConfirm(null)}>Cancel</button>
            </div>
          </div>
        )}

        {message && <p className="success" style={{ marginTop: 16 }}>{message}</p>}
      </section>
    </div>
  )
}
