import React, { useEffect, useRef, useState } from 'react'
import { useParams } from 'react-router-dom'
import SockJS from 'sockjs-client'
import { Client } from '@stomp/stompjs'
import { ChatApi } from '../api/client.js'
import { useAuth } from '../state/AuthContext.jsx'

export default function Chat() {
  const { clubId } = useParams()
  const { username } = useAuth()
  const [messages, setMessages] = useState([])
  const [content, setContent] = useState('')
  const clientRef = useRef(null)

  useEffect(() => {
    let subscribed = true
    ChatApi.history(clubId).then((hist) => {
      if (subscribed) setMessages(hist)
    })

    const client = new Client({
      webSocketFactory: () => new SockJS('/ws/chat'),
      reconnectDelay: 5000,
    })

    client.onConnect = () => {
      client.subscribe(`/topic/club.${clubId}`, (msg) => {
        const body = JSON.parse(msg.body)
        setMessages((prev) => [...prev, body])
      })
    }

    clientRef.current = client
    client.activate()

    return () => {
      subscribed = false
      try { client.deactivate() } catch {}
    }
  }, [clubId])

  const send = () => {
    const message = { sender: username, content, clubId: Number(clubId) }
    clientRef.current?.publish({ destination: '/app/chat.send', body: JSON.stringify(message) })
    setContent('')
  }

  return (
    <div>
      <h2>Club Chat #{clubId}</h2>
      <div className="chat-box">
        {messages.map((m, idx) => (
          <div key={idx} className="chat-line">
            <strong>{m.sender}:</strong> {m.content}
          </div>
        ))}
      </div>
      <div className="row">
        <input value={content} onChange={(e) => setContent(e.target.value)} placeholder="Type a message" onKeyDown={(e) => e.key === 'Enter' && send()} />
        <button onClick={send} disabled={!content.trim()}>Send</button>
      </div>
    </div>
  )
}

