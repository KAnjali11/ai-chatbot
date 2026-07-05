import "../styles/sidebar.css";

function Sidebar() {
  return (
    <aside className="sidebar">

      <div className="logo-section">
        <div className="logo-icon">🤖</div>

        <div>
          <h2>AI Chatbot</h2>
          <p>Your Intelligent Assistant</p>
        </div>
      </div>

      <button className="new-chat-btn">
        ＋ New Chat
      </button>

      <div className="recent-section">

        <h3>Recent Chats</h3>

        <div className="history-item active">
          <span>💬</span>
          <div>
            <h4>What is Java?</h4>
            <small>10:30 AM</small>
          </div>
        </div>

        <div className="history-item">
          <span>💬</span>
          <div>
            <h4>What is React?</h4>
            <small>09:45 AM</small>
          </div>
        </div>

        <div className="history-item">
          <span>💬</span>
          <div>
            <h4>Explain AI</h4>
            <small>Yesterday</small>
          </div>
        </div>

        <div className="history-item">
          <span>💬</span>
          <div>
            <h4>Spring Boot</h4>
            <small>Yesterday</small>
          </div>
        </div>

        <div className="history-item">
          <span>💬</span>
          <div>
            <h4>Difference SQL</h4>
            <small>2 days ago</small>
          </div>
        </div>

      </div>

      <button className="logout-btn">
        Logout
      </button>

    </aside>
  );
}

export default Sidebar;