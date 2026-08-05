import "./Contact.css";

function Contact() {
    return (
        <div className="contact-page">

            <section className="contact-banner">
                <h1>Contact Us</h1>
                <p>We're here to help. Reach out to us for any queries.</p>
            </section>

            <section className="contact-details">

                <div className="contact-card">
                    <h2>📍 Address</h2>
                    <p>AION Technology</p>
                    <p>Bengaluru, Karnataka</p>
                </div>

                <div className="contact-card">
                    <h2>📞 Phone</h2>
                    <p>+91 9876543210</p>
                </div>

                <div className="contact-card">
                    <h2>📧 Email</h2>
                    <p>info@aion.edu.in</p>
                </div>

            </section>

            <section className="contact-form-section">

                <h2>Send us a Message</h2>

                <form className="contact-form">

                    <input
                        type="text"
                        placeholder="Your Name"
                    />

                    <input
                        type="email"
                        placeholder="Your Email"
                    />

                    <input
                        type="text"
                        placeholder="Subject"
                    />

                    <textarea
                        rows="5"
                        placeholder="Write your message..."
                    ></textarea>

                    <button type="submit">
                        Send Message
                    </button>

                </form>

            </section>

        </div>
    );
}

export default Contact;