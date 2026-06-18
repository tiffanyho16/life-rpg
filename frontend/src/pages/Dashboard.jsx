import { useEffect, useState } from 'react'
import { api } from '../api/client'
import XpBar from '../components/XpBar'
import QuestCard from '../components/QuestCard'

export default function Dashboard() {
  const [status, setStatus] = useState(null)
  const [dailyQuests, setDailyQuests] = useState([])
  const [recentActivities, setRecentActivities] = useState([])
  const [error, setError] = useState('')

  async function load() {
    try {
      const [s, quests, activities] = await Promise.all([
        api.getCharacter(),
        api.getDailyQuests(),
        api.getActivities(),
      ])
      setStatus(s)
      setDailyQuests(quests)
      setRecentActivities([...activities].reverse().slice(0, 5))
    } catch (err) {
      setError(err.message)
    }
  }

  useEffect(() => { load() }, [])

  async function handleComplete(questId) {
    await api.completeQuest(questId)
    load()
  }

  if (error) return <p className="error">{error}</p>
  if (!status) return <p className="loading">Loading...</p>

  const { character, level, title, xpIntoCurrentLevel, xpRequiredForNextLevel } = status

  return (
    <div className="dashboard">
      <div className="character-card">
        <div className="char-avatar">⚔</div>
        <div className="char-info">
          <h2 className="char-name">{character.name}</h2>
          <p className="char-title">{title} · Level {level}</p>
          <XpBar xpInto={xpIntoCurrentLevel} xpRequired={xpRequiredForNextLevel} />
        </div>
      </div>

      <section className="dashboard-section">
        <h3 className="section-title">Today's Quests</h3>
        <div className="quest-list">
          {dailyQuests.length === 0 && <p className="empty">No quests available. Add some to quests_pool.csv!</p>}
          {dailyQuests.map(q => (
            <QuestCard key={q.quest.id} {...q} onComplete={handleComplete} />
          ))}
        </div>
      </section>

      <section className="dashboard-section">
        <h3 className="section-title">Recent Activity</h3>
        {recentActivities.length === 0 && <p className="empty">No activities logged yet.</p>}
        <ul className="activity-list">
          {recentActivities.map((a, i) => (
            <li key={i} className="activity-item">
              <span className="activity-name">{a.activityName}</span>
              <span className="activity-xp">+{a.xpEarned} XP</span>
              <span className="activity-date">{a.date}</span>
            </li>
          ))}
        </ul>
      </section>
    </div>
  )
}
