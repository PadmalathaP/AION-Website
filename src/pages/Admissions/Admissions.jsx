import "./Admissions.css";

function Admissions() {
  return (
    <div className="admissions-container">

      <h1>Admissions</h1>

      <section className="section">
        <h2>Admission Process</h2>
        <ol>
          <li>Fill out the online application form.</li>
          <li>Submit the required documents.</li>
          <li>Document verification.</li>
          <li>Pay the admission fee.</li>
          <li>Receive the admission confirmation.</li>
        </ol>
      </section>

      <section className="section">
        <h2>Fee Structure</h2>

        <table>
          <thead>
            <tr>
              <th>Course</th>
              <th>Annual Fee</th>
            </tr>
          </thead>

          <tbody>
            <tr>
              <td>BCA</td>
              <td>₹50,000</td>
            </tr>

            <tr>
              <td>MCA</td>
              <td>₹70,000</td>
            </tr>

            <tr>
              <td>MBA</td>
              <td>₹90,000</td>
            </tr>
          </tbody>
        </table>
      </section>

      <section className="section">
        <h2>Admission Guide</h2>

        <p>
          Complete the application form, upload documents,
          verify your details, and complete the fee payment.
        </p>
      </section>

      <section className="section">

        <button className="download-btn">
          Download Brochure
        </button>

      </section>

      <section className="section">
        <h2>Frequently Asked Questions</h2>

        <p><strong>Q:</strong> How can I apply?</p>
        <p>A: Apply online through the admission portal.</p>

        <p><strong>Q:</strong> Is hostel available?</p>
        <p>A: Yes, hostel facilities are available.</p>

      </section>

    </div>
  );
}

export default Admissions;