import "./About.css";

import {
  FaSchool,
  FaUniversity,
  FaBuilding,
  FaCertificate,
  FaTrophy,
} from "react-icons/fa";

import Card from "../../components/Card/Card";

function About() {
  return (
    <div className="about">

      {/* About AIMS */}

      <section className="about-content">

        <div className="full-card">
          <Card icon={<FaSchool />} title="About AIMS">
            <p>
              AION Institute of Management Studies (AIMS) is committed to
              delivering quality education through innovation, practical
              learning, academic excellence and industry-oriented training.
              Our objective is to develop skilled professionals who are ready
              for global careers.
            </p>
          </Card>
        </div>

        {/* About Background */}

        <Card
          icon={<FaUniversity />}
          title="About AION Background"
        >
          <p>
            AION Technology was established to bridge the gap between
            academic education and industry requirements. The institution
            focuses on emerging technologies, innovation, research,
            entrepreneurship and career development through
            student-centric learning.
          </p>
        </Card>

        {/* Campus */}

        <Card
          icon={<FaBuilding />}
          title="Campus"
        >
          <ul>
            <li>Modern Smart Classrooms</li>
            <li>Advanced Computer Laboratories</li>
            <li>Digital Library</li>
            <li>Research & Innovation Centre</li>
            <li>Sports & Recreation Facilities</li>
          </ul>
        </Card>

        {/* Approvals */}

        <Card
          icon={<FaCertificate />}
          title="Approvals & Affiliations"
        >
          <ul>
            <li>AICTE Approved</li>
            <li>UGC Recognized</li>
            <li>NAAC Accredited</li>
            <li>Affiliated to State University</li>
            <li>Industry Collaboration Programmes</li>
          </ul>
        </Card>

        {/* Awards */}

        <Card
          icon={<FaTrophy />}
          title="Awards & Ranking"
        >
          <ul>
            <li>Excellence in Technical Education Award</li>
            <li>Top Emerging Engineering Institute</li>
            <li>Outstanding Placement Support</li>
            <li>Innovation & Research Recognition</li>
            <li>Student Achievement Awards</li>
          </ul>
        </Card>

      </section>

    </div>
  );
}

export default About;