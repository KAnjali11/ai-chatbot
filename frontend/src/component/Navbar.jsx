import "../styles/navbar.css";

function Navbar() {
  return (
    <div className="navbar">

      <div className="navbar-left">
        <h1>
          AI Chatbot <span>👋</span>
        </h1>

        <p>
          Welcome back,
          <span className="username"> ANJALI!</span>
        </p>
      </div>

      <div className="navbar-right">

        <button className="icon-btn">
          🌙
        </button>

        <button className="icon-btn">
          ⚙️
        </button>

        <div className="profile">
          AN
        </div>

      </div>

    </div>
  );
}

export default Navbar;