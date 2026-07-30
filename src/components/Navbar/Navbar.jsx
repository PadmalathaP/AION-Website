import { Link } from "react-router-dom";
import "./Navbar.css";
import Button from "../Button/Button";

function Navbar() {
  return (
    <nav className="navbar">
      <ul className="nav-links">
        <li><Link to="/">Home</Link></li>
        <li><Link to="/about">About</Link></li>
        <li><Link to="/programs">Programs</Link></li>
        <li><Link to="/admissions">Admissions</Link></li>
        <li><Link to="/placement">Placement</Link></li>
          <li><Link to="/recruitment">Recruitment</Link></li>
        <li><Link to="/research">Research</Link></li>
        <li><Link to="/faculty">Faculty</Link></li>
        <li><Link to="/contact">Contact</Link></li>
      </ul>

      <Button text="Apply Now" />
    </nav>
  );
}

export default Navbar;