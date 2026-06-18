export default function QuestCard({ quest, completed, progress, onComplete }) {
  const showProgress = quest.targetCount > 1
  const pct = showProgress ? Math.min(100, Math.round((progress / quest.targetCount) * 100)) : 0

  return (
    <div className={`quest-card ${completed ? 'quest-done' : ''}`}>
      <div className="quest-header">
        <span className="quest-name">{quest.name}</span>
        <span className="quest-xp">+{quest.xpReward} XP</span>
      </div>
      <p className="quest-desc">{quest.description}</p>
      {showProgress && (
        <div className="quest-progress-wrap">
          <div className="quest-progress-track">
            <div className="quest-progress-fill" style={{ width: `${pct}%` }} />
          </div>
          <span className="quest-progress-label">{progress} / {quest.targetCount}</span>
        </div>
      )}
      {!completed && (
        <button className="btn-complete" onClick={() => onComplete(quest.id)}>
          Mark Complete
        </button>
      )}
      {completed && <span className="quest-complete-badge">✓ Completed</span>}
    </div>
  )
}
