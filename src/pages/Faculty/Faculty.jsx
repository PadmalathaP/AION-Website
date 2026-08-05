import "./Faculty.css";

function Faculty() {
  const facultyMembers = [
    {
      name: "Dr. Rajesh Kumar",
      role: "Java Full Stack Trainer",
      experience: "10+ Years",
    },
    {
      name: "Mrs. Priya Sharma",
      role: "Python Full Stack Trainer",
      experience: "8+ Years",
    },
    {
      name: "Mr. Arun Reddy",
      role: "Data Science Expert",
      experience: "7+ Years",
    },
    {
      name: "Ms. Sneha Patel",
      role: "UI/UX Designer",
      experience: "6+ Years",
    },
  ];

  return (
    <section className="faculty">
      <div className="faculty-header">
        <h1>Meet Our Faculty</h1>
        <p>
          Learn from experienced industry professionals who are passionate about
          teaching and mentoring students.
        </p>
      </div>

      <div className="faculty-grid">
        {facultyMembers.map((member, index) => (
          <div className="faculty-card" key={index}>
            <div className="faculty-image">
              👨‍🏫
            </div>

            <h2>{member.name}</h2>

            <h4>{member.role}</h4>

            <span>{member.experience}</span>
          </div>
        ))}
      </div>
    </section>
  );
}

export default Faculty;