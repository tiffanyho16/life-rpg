import { useEffect, useState } from 'react'
import { api } from '../api/client'
import QuestCard from '../components/QuestCard'

export default function Quests() {
  const [daily, setDaily] = useState([])
  const [weekly, setWeekly] = useState([])
  const [milestones, setMilestones] = useState([])
  const [loading, setLoading] = useState(true)

  async function load() {
    const [d, w, m] = await Promise.all([
      api.getDailyQuests(),
      api.getWeeklyQuests(),
      api.getMilestones(),
    ])
    setDaily(d)
    setWeekly(w)
    setMilestones(m)
    setLoading(false)
  }

  useEffect(() => { load() }, [])

  async function handleComplete(questId) {
    await api.completeQuest(questId)
    load()
  }

  if (loading) return <p className="loading">Loading quests...</p>

  return (
    <div className="quests-page">
      <h1 className="rune-title">Quests</h1>

      <section className="quest-section">
        <h2 className="section-title">Daily Quests</h2>
        <p className="section-hint">Resets at midnight. New ones tomorrow.</p>
        <div className="quest-list">
          {daily.map(q => <QuestCard key={q.quest.id} {...q} onComplete={handleComplete} />)}
        </div>
      </section>

      <section className="quest-section">
        <h2 className="section-title">Weekly Challenge</h2>
        <p className="section-hint">Progress tracks automatically from your activity log.</p>
        <div className="quest-list">
          {weekly.length === 0 && <p className="empty">No weekly challenge this week.</p>}
          {weekly.map(q => <QuestCard key={q.quest.id} {...q} onComplete={handleComplete} />)}
        </div>
      </section>

      <section className="quest-section">
        <h2 className="section-title">Milestone Chains</h2>
        <p className="section-hint">Long-term goals that unlock as you progress.</p>
        <div className="quest-list">
          {milestones.map(q => <QuestCard key={q.quest.id} {...q} onComplete={handleComplete} />)}
        </div>
      </section>
    </div>
  )
}
