const BASE = '/api'

async function request(path, options = {}) {
  const res = await fetch(`${BASE}${path}`, {
    headers: { 'Content-Type': 'application/json' },
    ...options,
  })
  if (!res.ok) throw new Error(await res.text())
  return res.json()
}

export const api = {
  getCharacter: () => request('/character'),
  createCharacter: (data) => request('/character', { method: 'POST', body: JSON.stringify(data) }),

  getActivities: () => request('/activities'),
  getActivityConfigs: () => request('/activities/config'),
  logActivity: (data) => request('/activities', { method: 'POST', body: JSON.stringify(data) }),

  getDailyQuests: () => request('/quests/today'),
  getWeeklyQuests: () => request('/quests/weekly'),
  getMilestones: () => request('/quests/milestones'),
  completeQuest: (id) => request(`/quests/${id}/complete`, { method: 'POST', body: JSON.stringify({}) }),

  resetProgress: () => request('/admin/reset-progress', { method: 'POST' }),
  resetAll: () => request('/admin/reset-all', { method: 'POST' }),
}
