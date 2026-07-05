import { useState } from "react";
import { sendMessage } from "../services/ChatService";
import "../styles/chat.css";

function ChatInput({ onReceiveMessage }) {

  const [message, setMessage] = useState("");
  const [loading, setLoading] = useState(false);

  const handleSend = async () => {

    if (message.trim() === "") return;

    const userMessage = message;

    onReceiveMessage({
      sender: "user",
      text: userMessage,
    });

    setMessage("");
    setLoading(true);

    try {

      const response = await sendMessage(userMessage);

      onReceiveMessage({
        sender: "bot",
        text: response.reply,
      });

    } catch (error) {

      console.error(error);

      onReceiveMessage({
        sender: "bot",
        text: "Unable to connect to AI.",
      });

    } finally {

      setLoading(false);

    }
  };

  return (

    <div className="chat-input-container">

      <div className="chat-input-box">

        <input
          type="text"
          placeholder="Ask anything..."
          value={message}
          onChange={(e) => setMessage(e.target.value)}
          onKeyDown={(e) => {
            if (e.key === "Enter") {
              handleSend();
            }
          }}
        />

        <div className="bottom-actions">

          <div className="left-actions">

            📎 ✨

            <select>
              <option>Gemini</option>
            </select>

          </div>

          <button
            onClick={handleSend}
            disabled={loading}
          >
            {loading ? "Sending..." : "➤ Send"}
          </button>

        </div>

      </div>

    </div>

  );
}

export default ChatInput;