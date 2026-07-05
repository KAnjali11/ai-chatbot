import "../styles/chat.css";

function ChatMessage({ messages }) {

  return (
    <div className="chat-area">

      <div className="today-divider">
        <span>Today</span>
      </div>

      {messages.map((msg, index) => (

        <div
          key={index}
          className={`message ${
            msg.sender === "user"
              ? "user-message"
              : "ai-message"
          }`}
        >

          {msg.sender === "bot" && (
            <div className="bot-avatar">
              🤖
            </div>
          )}

          <div>

            <div
              className={`message-content ${
                msg.sender === "user"
                  ? "user"
                  : "ai"
              }`}
            >
              {msg.text}
            </div>

            {msg.sender === "bot" && (

              <div className="message-actions">

                📋 👍 👎

              </div>

            )}

          </div>

        </div>

      ))}

    </div>
  );
}

export default ChatMessage;