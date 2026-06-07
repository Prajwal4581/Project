import { Link } from "react-router-dom";

function Navbar() {
  return (
    <nav>
      <Link to="/">Login</Link> |{" "}
      <Link to="/register">Register</Link> |{" "}
      <Link to="/stores">Stores</Link> |{" "}
      <Link to="/admin">Admin</Link> |{" "}
      <Link to="/user">User</Link> |{" "}
      <Link to="/owner">Owner</Link>
    </nav>
  );
}

export default Navbar;