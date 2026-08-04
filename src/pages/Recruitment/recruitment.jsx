import { useState } from "react";
import "./Recruitment.css";

function Recruitment() {
    const [accepted, setAccepted] = useState(false);

    const [formData, setFormData] = useState({
        name: "",
        email: "",
        phone: "",
        qualification: "",
        percentage: "",
        experienceMonths: "",
        collegeName: "",
        department: "",
        category: "CAT_1"
    });

    const handlePayment = async () => {
        try {
            const response = await fetch("http://127.0.0.1:5000/create_order", {
                method: "POST",
            });
            const order = await response.json();

            const options = {
                key: "rzp_test_TJq4Rz3MhTjCCi",
                amount: order.amount,
                currency: order.currency,
                order_id: order.id,
                name: "AION Recruitment Fee",
                description: "Application Fee ₹500",
                prefill: {
                    email: formData.email,
                },
                handler: async function (response) {
                    const verify = await fetch("http://127.0.0.1:5000/verify_payment", {
                        method: "POST",
                        headers: { "Content-Type": "application/json" },
                        body: JSON.stringify({
                            razorpay_order_id: response.razorpay_order_id,
                            razorpay_payment_id: response.razorpay_payment_id,
                            razorpay_signature: response.razorpay_signature,
                        }),
                    });

                    const data = await verify.json();

                    if (data.status === "success") {

                        const submitResponse = await fetch(
                            "http://localhost:8080/api/v1/applications",
                            {
                                method: "POST",
                                headers: {
                                    "Content-Type": "application/json",
                                },
                                body: JSON.stringify({
                                    applicant: {
                                        name: formData.name,
                                        email: formData.email,
                                        phone: formData.phone,
                                        qualification: formData.qualification,
                                        percentage: Number(formData.percentage),
                                        experienceMonths: Number(formData.experienceMonths),
                                        collegeName: formData.collegeName,
                                        department: formData.department,
                                        category: formData.category
                                    },
                                    category: formData.category,
                                    programId: 1,
                                    termsAccepted: accepted
                                }),
                            }
                        );

                        if (submitResponse.ok) {
                            alert("Application submitted successfully!");
                        } else {
                            alert("Application submission failed.");
                        }

                    } else {
                        alert("Payment verification failed.");
                    }
                },
                theme: { color: "#3399cc" },
            };

            const rzp = new window.Razorpay(options);
            rzp.open();
        } catch (e) {
            console.error(e);
            alert("Unable to start payment.");
        }
    };

    return (
        <div className="recruitment-page">
            <section className="hero-banner">
                <h1>Recruitment Landing Page</h1>
                <p>Start your career journey with AION Technology. Complete the application process below.</p>
            </section>

            <section className="section">
                <h2>Job Description</h2>
                <p>AION Technology is inviting applications from fresh graduates for Software Developer positions. Selected candidates will receive training before joining project teams.</p>
            </section>

            <section className="section">
                <h2>Eligibility Criteria</h2>
                <table className="table">
                    <thead><tr><th>Category</th><th>Eligibility</th></tr></thead>
                    <tbody>
                    <tr><td>Category 1</td><td>BE/BTech - CSE / ISE</td></tr>
                    <tr><td>Category 2</td><td>Minimum 60% in Academics</td></tr>
                    <tr><td>Category 3</td><td>No Active Backlogs</td></tr>
                    <tr><td>Category 4</td><td>Good Communication Skills</td></tr>
                    <tr><td>Category 5</td><td>Basic Programming Knowledge</td></tr>
                    </tbody>
                </table>
            </section>

            <section className="section">
                <h2>Salary Structure</h2>
                <table className="table">
                    <thead><tr><th>Category</th><th>Role</th><th>Annual Package</th></tr></thead>
                    <tbody>
                    <tr><td>Cat 1</td><td>Software Engineer</td><td>₹8.5 LPA</td></tr>
                    <tr><td>Cat 2</td><td>Frontend Developer</td><td>₹7.2 LPA</td></tr>
                    <tr><td>Cat 3</td><td>Backend Developer</td><td>₹6.8 LPA</td></tr>
                    <tr><td>Cat 4</td><td>QA Engineer</td><td>₹5.5 LPA</td></tr>
                    <tr><td>Cat 5</td><td>Technical Support</td><td>₹4.2 LPA</td></tr>
                    </tbody>
                </table>
            </section>

            <section className="section">
                <h2>Applicant Details</h2>
                <form className="application-form">
                    <input
                        type="text"
                        placeholder="Full Name"
                        value={formData.name}
                        onChange={(e) =>
                            setFormData({
                                ...formData,
                                name: e.target.value,
                            })
                        }
                    />
                    <input
                        type="email"
                        placeholder="Email Address"
                        value={formData.email}
                        onChange={(e) =>
                            setFormData({
                                ...formData,
                                email: e.target.value,
                            })
                        }
                    />
                    <input
                        type="tel"
                        placeholder="Phone Number"
                        value={formData.phone}
                        onChange={(e) =>
                            setFormData({
                                ...formData,
                                phone: e.target.value,
                            })
                        }
                    />
                    <input
                        type="text"
                        placeholder="College Name"
                        value={formData.collegeName}
                        onChange={(e) =>
                            setFormData({
                                ...formData,
                                collegeName: e.target.value,
                            })
                        }
                    />
                    <input
                        type="text"
                        placeholder="Department"
                        value={formData.department}
                        onChange={(e) =>
                            setFormData({
                                ...formData,
                                department: e.target.value,
                            })
                        }
                    />
                    <input
                        type="text"
                        placeholder="Qualification"
                        value={formData.qualification}
                        onChange={(e) =>
                            setFormData({
                                ...formData,
                                qualification: e.target.value,
                            })
                        }
                    />
                    <input
                        type="number"
                        placeholder="Experience (Months)"
                        value={formData.experienceMonths}
                        onChange={(e) =>
                            setFormData({
                                ...formData,
                                experienceMonths: e.target.value,
                            })
                        }
                    />
                    <select
                        value={formData.category}
                        onChange={(e) =>
                            setFormData({
                                ...formData,
                                category: e.target.value,
                            })
                        }
                    >
                        <option value="CAT_1">Category 1</option>
                        <option value="CAT_2">Category 2</option>
                        <option value="CAT_3">Category 3</option>
                        <option value="CAT_4">Category 4</option>
                        <option value="CAT_5">Category 5</option>
                    </select>
                    <input
                        type="number"
                        placeholder="Percentage"
                        value={formData.percentage}
                        onChange={(e) =>
                            setFormData({
                                ...formData,
                                percentage: e.target.value,
                            })
                        }
                    />
                    <button type="button" className="submit-btn" disabled>
                        Submit After Payment
                    </button>
                </form>
            </section>

            <section className="section">
                <h2>Terms & Conditions</h2>
                <div className="terms">
                    <label>
                        <input type="checkbox" checked={accepted} onChange={() => setAccepted(!accepted)} />
                        I Accept the Terms & Conditions
                    </label>
                    <label>
                        <input type="checkbox" checked={!accepted} onChange={() => setAccepted(false)} />
                        I Do Not Accept
                    </label>
                </div>
            </section>

            <section className="section">
                <button className="payment-btn" onClick={handlePayment} disabled={!accepted}>
                    Pay ₹500
                </button>
                <p className="payment-note">Payment gateway integrated with Mulayam's backend.</p>
            </section>
        </div>
    );
}

export default Recruitment;