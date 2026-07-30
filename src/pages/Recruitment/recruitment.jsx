import "./Recruitment.css";

function Recruitment() {
    return (
        <div className="recruitment-page">

            <section className="recruitment-banner">
                <h1>Recruitment</h1>
                <p>
                    Join AION Technology and become a part of our growing team.
                </p>
            </section>

            <section className="recruitment-section">
                <h2>Current Openings</h2>

                <div className="job-grid">

                    <div className="job-card">
                        <h3>Software Developer</h3>
                        <p>Experience: Fresher</p>
                        <p>Location: Bangalore</p>
                    </div>

                    <div className="job-card">
                        <h3>Frontend Developer</h3>
                        <p>Experience: Fresher</p>
                        <p>Location: Chennai</p>
                    </div>

                    <div className="job-card">
                        <h3>Java Developer</h3>
                        <p>Experience: Fresher</p>
                        <p>Location: Hyderabad</p>
                    </div>

                </div>
            </section>

            <section className="recruitment-section">
                <h2>Eligibility Criteria</h2>

                <ul className="eligibility">
                    <li>Minimum 60% in academics.</li>
                    <li>Good communication skills.</li>
                    <li>Basic programming knowledge.</li>
                    <li>No active backlogs.</li>
                </ul>
            </section>

            <section className="recruitment-section">
                <h2>Application Process</h2>

                <div className="steps">

                    <div>1. Apply Online</div>
                    <div>2. Resume Screening</div>
                    <div>3. Technical Interview</div>
                    <div>4. HR Interview</div>
                    <div>5. Offer Letter</div>

                </div>

            </section>

        </div>
    );
}

export default Recruitment;