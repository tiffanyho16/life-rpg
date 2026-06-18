export default function XpBar({ xpInto, xpRequired }) {
  const pct = Math.min(100, Math.round((xpInto / xpRequired) * 100))
  return (
    <div className="xp-bar-wrap">
      <div className="xp-bar-track">
        <div className="xp-bar-fill" style={{ width: `${pct}%` }} />
      </div>
      <span className="xp-label">{xpInto} / {xpRequired} XP</span>
    </div>
  )
}
