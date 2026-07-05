import Sidebar from "../component/Sidebar";
import ChatBox from "../component/ChatBox";
import "../styles/dashboard.css";

function Dashboard() {
  return (
    <div className="dashboard">

      <Sidebar />

      <ChatBox />

    </div>
  );
}

export default Dashboard;