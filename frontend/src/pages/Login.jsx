import { Link } from "react-router-dom";

function Login() {
  return (
    <div>
      <h1>Store Rating System</h1>
      <h2>Login</h2>

      <input type="email" placeholder="Email" />
      <br /><br />

      <input type="password" placeholder="Password" />
      <br /><br />

      <button>Login</button>

      <br /><br />

      <Link to="/register">
        Register Here
      </Link>

      <br /><br />

      <Link to="/stores">
        View Stores
      </Link>
    </div>
  );
}

export default Login;