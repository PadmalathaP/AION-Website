import { useState } from "react";
import "./Recruitment.css";

function Recruitment() {
    const [accepted, setAccepted] = useState(false);

    return (
        <div className="recruitment-page">

            {/* Hero Banner */}
            <section className="hero-banner">
                <h1>Recruitment Landing Page</h1>
                <p>
                    Start your career journey with AION Technology.
                    Complete the application process below.
                </p>
            </section>

            {/* Job Description */}
            <section className="section">
                <h2>Job Description</h2>

                <p>
                    AION Technology is inviting applications from fresh graduates
                    for Software Developer positions. Selected candidates will
                    receive training before joining project teams.
                </p>
            </section>

            {/* Eligibility Table */}
            <section className="section">
                <h2>Eligibility Criteria</h2>

                <table className="table">
                    <thead>
                    <tr>
                        <th>Category</th>
                        <th>Eligibility</th>
                    </tr>
                    </thead>

                    <tbody>
                    <tr>
                        <td>Category 1</td>
                        <td>BE/BTech - CSE / ISE</td>
                    </tr>

                    <tr>
                        <td>Category 2</td>
                        <td>Minimum 60% in Academics</td>
                    </tr>

                    <tr>
                        <td>Category 3</td>
                        <td>No Active Backlogs</td>
                    </tr>

                    <tr>
                        <td>Category 4</td>
                        <td>Good Communication Skills</td>
                    </tr>

                    <tr>
                        <td>Category 5</td>
                        <td>Basic Programming Knowledge</td>
                    </tr>
                    </tbody>
                </table>
            </section>

            {/* Salary Table */}
            <section className="section">
                <h2>Salary Structure</h2>

                <table className="table">
                    <thead>
                    <tr>
                        <th>Category</th>
                        <th>Role</th>
                        <th>Annual Package</th>
                    </tr>
                    </thead>

                    <tbody>
                    <tr>
                        <td>Cat 1</td>
                        <td>Software Engineer</td>
                        <td>₹8.5 LPA</td>
                    </tr>

                    <tr>
                        <td>Cat 2</td>
                        <td>Frontend Developer</td>
                        <td>₹7.2 LPA</td>
                    </tr>

                    <tr>
                        <td>Cat 3</td>
                        <td>Backend Developer</td>
                        <td>₹6.8 LPA</td>
                    </tr>

                    <tr>
                        <td>Cat 4</td>
                        <td>QA Engineer</td>
                        <td>₹5.5 LPA</td>
                    </tr>

                    <tr>
                        <td>Cat 5</td>
                        <td>Technical Support</td>
                        <td>₹4.2 LPA</td>
                    </tr>
                    </tbody>
                </table>
            </section>

            {/* Applicant Form */}
            <section className="section">
                <h2>Applicant Details</h2>

                <form className="application-form">

                    <input type="text" placeholder="Full Name" />

                    <input type="email" placeholder="Email Address" />

                    <input type="tel" placeholder="Phone Number" />

                    <input type="text" placeholder="College Name" />

                    <input type="text" placeholder="Department" />

                    <input type="number" placeholder="CGPA" />

                    <input type="file" />

                    <button type="button" className="submit-btn">
                        Submit Application
                    </button>

                </form>
            </section>

            {/* Terms */}
            <section className="section">

                <h2>Terms & Conditions</h2>

                <div className="terms">

                    <label>
                        <input
                            type="checkbox"
                            checked={accepted}
                            onChange={() => setAccepted(!accepted)}
                        />
                        I Accept the Terms & Conditions
                    </label>

                    <label>
                        <input type="checkbox" />
                        I Do Not Accept
                    </label>

                </div>

            </section>

            {/* Payment */}
            <section className="section">

                <button
                    className="payment-btn"
                    disabled={!accepted}
                >
                    Proceed to Pay ₹500
                </button>

                <p className="payment-note">
                    Payment gateway integration will be connected later.
                </p>

            </section>

        </div>
    );
}

export default Recruitment;