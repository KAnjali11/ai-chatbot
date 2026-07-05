import { useState } from "react";
import Navbar from "./Navbar";
import ChatMessage from "./ChatMessage";
import ChatInput from "./ChatInput";
import "../styles/chat.css";

function ChatBox() {

  const [messages, setMessages] = useState([]);

  const addMessage = (message) => {
    setMessages((prev) => [...prev, message]);
  };

  return (
    <div className="chat-box">

      <Navbar />

      <ChatMessage messages={messages} />

      <ChatInput onReceiveMessage={addMessage} />

    </div>
  );
}

export default ChatBox;