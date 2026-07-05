import { Link } from "react-router-dom";
import "../styles/register.css";

function Register() {
  return (
    <div className="register-container">

      <div className="register-card">

        <h1>🤖 AI Chatbot</h1>

        <p>Create Your Account</p>

        <input
          type="text"
          placeholder="Full Name"
        />

        <input
          type="email"
          placeholder="Email Address"
        />

        <input
          type="password"
          placeholder="Password"
        />

        <button>Register</button>

        <span>
          Already have an account?
          <Link to="/login"> Login</Link>
        </span>

      </div>

    </div>
  );
}

export default Register;