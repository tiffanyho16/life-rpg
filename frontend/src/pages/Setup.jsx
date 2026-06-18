import { useState } from 'react'
import { useNavigate } from 'react-router-dom'
import { api } from '../api/client'

const CLASSES = ['Wanderer', 'Scholar', 'Athlete', 'Artisan', 'Sage']

export default function Setup() {
  const [name, setName] = useState('')
  const [charClass, setCharClass] = useState('Wanderer')
  const [error, setError] = useState('')
  const navigate = useNavigate()

  async function handleSubmit(e) {
    e.preventDefault()
    if (!name.trim()) return setError('Choose a name for your character.')
    try {
      await api.createCharacter({ name: name.trim(), characterClass: charClass })
      navigate('/')
    } catch (err) {
      setError(err.message)
    }
  }

  return (
    <div className="setup-page">
      <h1 className="rune-title">Create Your Character</h1>
      <p className="setup-subtitle">Your adventure begins here.</p>
      <form onSubmit={handleSubmit} className="setup-form">
        <label>
          <span>Character Name</span>
          <input
            value={name}
            onChange={e => setName(e.target.value)}
            placeholder="e.g. Tiffany the Bold"
            autoFocus
          />
        </label>
        <label>
          <span>Starting Class</span>
          <select value={charClass} onChange={e => setCharClass(e.target.value)}>
            {CLASSES.map(c => <option key={c}>{c}</option>)}
          </select>
        </label>
        {error && <p className="error">{error}</p>}
        <button type="submit" className="btn-primary">Begin Adventure</button>
      </form>
    </div>
  )
}
