import "./Admissions.css";

function Admissions() {

  // Function to download brochure
  const downloadBrochure = () => {
    window.open(
      "http://127.0.0.1:5000/download_brochure",
      "_blank"
    );
  };

  return (
    <div className="admissions-page">

      <section className="hero-banner">
        <h1>Admissions</h1>
        <p>
          Begin your academic journey with AION Technology.
          Explore the admission process, eligibility, and application details.
        </p>
      </section>

      <section className="section">
        <h2>Admission Process</h2>

        <ol className="list">
          <li>Complete the online application form.</li>
          <li>Upload the required documents.</li>
          <li>Document verification by the Admissions Office.</li>
          <li>Pay the admission fee.</li>
          <li>Receive admission confirmation.</li>
        </ol>
      </section>

      <section className="section">
        <h2>Fee Structure</h2>

        <table className="table">
          <thead>
            <tr>
              <th>Programme</th>
              <th>Fee Details</th>
            </tr>
          </thead>

          <tbody>
            <tr>
              <td>Undergraduate Programmes</td>
              <td>As per university norms</td>
            </tr>

            <tr>
              <td>Postgraduate Programmes</td>
              <td>As per university norms</td>
            </tr>

            <tr>
              <td>Registration Fee</td>
              <td>Applicable during admission</td>
            </tr>

            <tr>
              <td>Hostel & Transport</td>
              <td>Optional and charged separately</td>
            </tr>
          </tbody>
        </table>
      </section>

      <section className="section">
        <h2>Admission Guide</h2>

        <p>
          Complete the application form, upload the required documents,
          verify your details, and complete the admission process.
        </p>

        <button
          className="download-btn"
          onClick={downloadBrochure}
        >
          Download Brochure
        </button>
      </section>

      <section className="section">
        <h2>Frequently Asked Questions</h2>

        <p><strong>Q:</strong> How can I apply?</p>
        <p>A: Apply online through the Admissions Portal.</p>

        <p><strong>Q:</strong> Is hostel available?</p>
        <p>A: Yes, hostel facilities are available.</p>
      </section>

    </div>
  );
}

export default Admissions;