import ChatInput from "./ChatInput";

import "../styles/chat.css";

function ChatWindow(){

    return(

        <div className="chat-window">

            <div className="messages">

                <h2>Welcome to AI Chatbot 👋</h2>

                <p>Start a conversation.</p>

            </div>

            <ChatInput/>

        </div>

    )

}

export default ChatWindow;