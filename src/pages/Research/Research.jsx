import "./Research.css";

function Research() {
  return (
    <div className="research-page">

      <section className="hero-banner">
        <h1>Research & Innovation</h1>
        <p>
          Driving innovation through research, collaboration,
          and advanced technologies.
        </p>
      </section>

      <section className="section">
        <h2>Research Overview</h2>

        <p>
          AION Technology promotes innovation through interdisciplinary
          research, industry collaboration, and modern laboratories.
        </p>
      </section>

      <section className="section">
        <h2>Research Areas</h2>

        <ul className="list">
          <li>Artificial Intelligence</li>
          <li>Machine Learning</li>
          <li>Cloud Computing</li>
          <li>Cyber Security</li>
          <li>Data Science</li>
          <li>Internet of Things (IoT)</li>
        </ul>
      </section>

      <section className="section">
        <h2>Ongoing Projects</h2>

        <table className="table">

          <thead>
            <tr>
              <th>Project</th>
              <th>Department</th>
            </tr>
          </thead>

          <tbody>
            <tr>
              <td>Smart Campus System</td>
              <td>Computer Science</td>
            </tr>

            <tr>
              <td>AI Healthcare Assistant</td>
              <td>Artificial Intelligence</td>
            </tr>

            <tr>
              <td>Green Energy Research</td>
              <td>Engineering</td>
            </tr>

          </tbody>

        </table>

      </section>

      <section className="section">

        <h2>Publications</h2>

        <p>
          Faculty members and students regularly publish research papers
          in national and international journals and conferences.
        </p>

      </section>

      <section className="section">

        <h2>Research Facilities</h2>

        <p>
          AI Labs, Cloud Labs, Cyber Security Labs,
          Innovation Centre, and IoT Research Labs support
          advanced research activities.
        </p>

      </section>

    </div>
  );
}

export default Research;