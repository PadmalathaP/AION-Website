import "./Home.css";
import Button from "../../components/Button/Button";
import { Link } from "react-router-dom";

function Home() {
  return (
    <main className="home">
      <h1>Welcome to AION Technology</h1>

      <p>
        Empowering students with technology, innovation, and career excellence.
      </p>

      <Link to="/programs">
        <Button text="Explore Courses" />
      </Link>
    </main>
  );
}

export default Home;