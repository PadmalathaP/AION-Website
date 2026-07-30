import "./About.css";
import {
  FaUniversity,
  FaEye,
  FaBullseye,
  FaStar,
} from "react-icons/fa";

import Card from "../../components/Card/Card";

function About() {
  return (
    <div className="about">
      {/* Hero Section */}
      <section className="about-hero">
        <h1>About AION Technology</h1>
        <p>
          Empowering students through innovation, technology, and excellence
          in education.
        </p>
      </section>

      {/* About Content */}
      <section className="about-content">
        <Card
          icon={<FaUniversity />}
          title="Who We Are"
        >
          <p>
            AION Technology is committed to delivering high-quality education
            in Computer Science, Artificial Intelligence, Data Science, and
            emerging technologies. Our institution focuses on developing
            industry-ready professionals through practical learning and
            research.
          </p>
        </Card>

        <Card
          icon={<FaEye />}
          title="Our Vision"
        >
          <p>
            To become a globally recognized institution that inspires
            innovation, creativity, and leadership in technology and research.
          </p>
        </Card>

        <Card
          icon={<FaBullseye />}
          title="Our Mission"
        >
          <ul>
            <li>Deliver world-class education.</li>
            <li>Encourage research and innovation.</li>
            <li>Build strong industry partnerships.</li>
            <li>Prepare students for successful careers.</li>
          </ul>
        </Card>

        <Card
          icon={<FaStar />}
          title="Why Choose Us?"
        >
          <ul>
            <li>Experienced Faculty</li>
            <li>Modern Laboratories</li>
            <li>Industry-Oriented Curriculum</li>
            <li>Excellent Placement Support</li>
            <li>Research & Innovation Center</li>
          </ul>
        </Card>
      </section>
    </div>
  );
}

export default About;