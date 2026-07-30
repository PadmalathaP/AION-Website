import "./Research.css";

function Research() {
  return (
    <div className="research-container">
      <h1>Research & Innovation</h1>

      <section className="section">
        <h2>Research Overview</h2>
        <p>
          AION Technology encourages innovation, research excellence,
          interdisciplinary collaboration, and industry partnerships to
          solve real-world challenges.
        </p>
      </section>

      <section className="section">
        <h2>Research Areas</h2>
        <ul>
          <li>Artificial Intelligence & Machine Learning</li>
          <li>Cyber Security</li>
          <li>Cloud Computing</li>
          <li>Data Science & Analytics</li>
          <li>Internet of Things (IoT)</li>
        </ul>
      </section>

      <section className="section">
        <h2>Ongoing Projects</h2>

        <table>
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
          Modern laboratories, innovation centers, incubation facilities,
          and collaborative workspaces support advanced research.
        </p>
      </section>
    </div>
  );
}

export default Research;