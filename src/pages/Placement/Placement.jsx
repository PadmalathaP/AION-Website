import "./Placement.css";

function Placement() {
    return (
        <div className="placement-page">

            <section className="placement-banner">
                <h1>Placement Cell</h1>
                <p>
                    Welcome to the AION Placement Cell. We help students prepare
                    for internships and campus placements.
                </p>
            </section>

            <section className="placement-section">

                <h2>Top Recruiters</h2>

                <div className="company-grid">

                    <div className="company-card">TCS</div>
                    <div className="company-card">Infosys</div>
                    <div className="company-card">Wipro</div>
                    <div className="company-card">Accenture</div>
                    <div className="company-card">IBM</div>
                    <div className="company-card">Capgemini</div>

                </div>

            </section>

            <section className="placement-section">

                <h2>Placement Statistics</h2>

                <div className="stats">

                    <div className="stat-card">
                        <h3>95%</h3>
                        <p>Placement Rate</p>
                    </div>

                    <div className="stat-card">
                        <h3>₹18 LPA</h3>
                        <p>Highest Package</p>
                    </div>

                    <div className="stat-card">
                        <h3>₹6 LPA</h3>
                        <p>Average Package</p>
                    </div>

                </div>

            </section>

            <section className="placement-section">

                <h2>Why Choose Our Placement Cell?</h2>

                <div className="features">

                    <div className="feature-card">
                        <h3>💼 Internship Support</h3>
                        <p>Guidance for internships with leading companies.</p>
                    </div>

                    <div className="feature-card">
                        <h3>🎯 Career Guidance</h3>
                        <p>Resume building, mock interviews and career counselling.</p>
                    </div>

                    <div className="feature-card">
                        <h3>🏆 Skill Development</h3>
                        <p>Training programs for aptitude, coding and communication skills.</p>
                    </div>

                </div>

            </section>

            <section className="placement-section">

                <h2>Recruitment Process</h2>

                <div className="process">

                    <div>1. Registration</div>
                    <div>2. Aptitude Test</div>
                    <div>3. Technical Interview</div>
                    <div>4. HR Interview</div>
                    <div>5. Offer Letter</div>

                </div>

            </section>

            <section className="placement-section">

                <h2>Placement Officer</h2>

                <div className="officer-card">

                    <h3>Mr. Ramesh Kumar</h3>

                    <p>Placement Officer</p>

                    <p>Email: placement@aion.edu.in</p>

                    <p>Phone: +91 9876543210</p>

                </div>

            </section>
            <section className="placement-section">

                <h2>Frequently Asked Questions</h2>

                <div className="faq">

                    <div className="faq-item">
                        <h3>Who can attend placements?</h3>
                        <p>Final year students who meet the eligibility criteria.</p>
                    </div>

                    <div className="faq-item">
                        <h3>Is placement training provided?</h3>
                        <p>Yes. Students receive aptitude, technical and interview training.</p>
                    </div>

                    <div className="faq-item">
                        <h3>Are internships available?</h3>
                        <p>Yes. Internship opportunities are offered through partner companies.</p>
                    </div>

                </div>

            </section>

        </div>
    );
}

export default Placement;