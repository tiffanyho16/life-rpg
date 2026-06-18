import { useEffect, useState } from 'react'
import { api } from '../api/client'

const CATEGORIES = ['All', 'Health & Fitness', 'Creative', 'Learning', 'Adulting']

export default function History() {
  const [activities, setActivities] = useState([])
  const [filter, setFilter] = useState('All')

  useEffect(() => {
    api.getActivities().then(a => setActivities([...a].reverse())).catch(() => {})
  }, [])

  const filtered = filter === 'All' ? activities : activities.filter(a => a.category === filter)
  const totalXp = filtered.reduce((sum, a) => sum + a.xpEarned, 0)

  return (
    <div className="history-page">
      <h1 className="rune-title">Activity History</h1>

      <div className="filter-row">
        {CATEGORIES.map(c => (
          <button
            key={c}
            className={`filter-btn ${filter === c ? 'active' : ''}`}
            onClick={() => setFilter(c)}
          >
            {c}
          </button>
        ))}
      </div>

      <p className="history-summary">{filtered.length} activities · {totalXp} XP total</p>

      {filtered.length === 0 && <p className="empty">No activities found.</p>}
      <table className="history-table">
        <thead>
          <tr><th>Date</th><th>Activity</th><th>Category</th><th>XP</th><th>Notes</th></tr>
        </thead>
        <tbody>
          {filtered.map((a, i) => (
            <tr key={i}>
              <td>{a.date}</td>
              <td>{a.activityName}</td>
              <td><span className={`cat-badge cat-${a.category?.replace(/\s+/g, '-').toLowerCase()}`}>{a.category}</span></td>
              <td>+{a.xpEarned}</td>
              <td className="notes-cell">{a.notes}</td>
            </tr>
          ))}
        </tbody>
      </table>
    </div>
  )
}
