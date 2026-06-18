import { useEffect, useState } from 'react'
import { useNavigate } from 'react-router-dom'
import { api } from '../api/client'

const CATEGORIES = ['Health & Fitness', 'Creative', 'Learning', 'Adulting']

export default function LogActivity() {
  const [configs, setConfigs] = useState([])
  const [activityName, setActivityName] = useState('')
  const [category, setCategory] = useState(CATEGORIES[0])
  const [xp, setXp] = useState(20)
  const [notes, setNotes] = useState('')
  const [date, setDate] = useState(new Date().toISOString().split('T')[0])
  const [success, setSuccess] = useState(false)
  const navigate = useNavigate()

  useEffect(() => {
    api.getActivityConfigs().then(setConfigs).catch(() => {})
  }, [])

  function handlePresetChange(e) {
    const preset = configs.find(c => c.activityName === e.target.value)
    if (preset) {
      setActivityName(preset.activityName)
      setCategory(preset.category)
      setXp(preset.baseXp)
    }
  }

  async function handleSubmit(e) {
    e.preventDefault()
    await api.logActivity({ date, activityName, category, xpEarned: xp, notes })
    setSuccess(true)
    setTimeout(() => navigate('/'), 1200)
  }

  return (
    <div className="log-page">
      <h1 className="rune-title">Log Activity</h1>

      {configs.length > 0 && (
        <label className="preset-label">
          <span>Quick-fill from preset</span>
          <select onChange={handlePresetChange} defaultValue="">
            <option value="" disabled>Select a preset…</option>
            {configs.map(c => (
              <option key={c.activityName} value={c.activityName}>
                {c.activityName} ({c.category}, {c.baseXp} XP)
              </option>
            ))}
          </select>
        </label>
      )}

      <form onSubmit={handleSubmit} className="log-form">
        <label>
          <span>Activity Name</span>
          <input value={activityName} onChange={e => setActivityName(e.target.value)} required placeholder="What did you do?" />
        </label>
        <label>
          <span>Category</span>
          <select value={category} onChange={e => setCategory(e.target.value)}>
            {CATEGORIES.map(c => <option key={c}>{c}</option>)}
          </select>
        </label>
        <label>
          <span>XP Earned</span>
          <input type="number" value={xp} onChange={e => setXp(Number(e.target.value))} min={1} max={500} />
        </label>
        <label>
          <span>Date</span>
          <input type="date" value={date} onChange={e => setDate(e.target.value)} />
        </label>
        <label>
          <span>Notes (optional)</span>
          <textarea value={notes} onChange={e => setNotes(e.target.value)} rows={3} placeholder="How did it go?" />
        </label>
        {success && <p className="success">Activity logged! ✓</p>}
        <button type="submit" className="btn-primary">Log Activity</button>
      </form>
    </div>
  )
}
