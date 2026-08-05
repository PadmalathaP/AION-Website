import "./Programs.css";
import Button from "../../components/Button/Button";

function Programs() {
  const courses = [
    {
      title: "Java Full Stack",
      duration: "6 Months",
      description:
        "Learn Java, Spring Boot, MySQL, HTML, CSS, JavaScript and React with real-time projects.",
    },
    {
      title: "Python Full Stack",
      duration: "6 Months",
      description:
        "Master Python, Django, REST APIs, HTML, CSS, JavaScript and React for web development.",
    },
    {
      title: "Data Science",
      duration: "8 Months",
      description:
        "Learn Python, Machine Learning, Deep Learning, Power BI, SQL and Data Visualization.",
    },
    {
      title: "UI/UX Design",
      duration: "3 Months",
      description:
        "Design beautiful user interfaces using Figma, Adobe XD and design principles.",
    },
    {
      title: "AWS Cloud",
      duration: "4 Months",
      description:
        "Build cloud skills with AWS services, EC2, S3, IAM, Lambda and deployment.",
    },
    {
      title: "DevOps",
      duration: "5 Months",
      description:
        "Learn Git, GitHub, Docker, Jenkins, Kubernetes and CI/CD pipelines.",
    },
  ];

  return (
    <section className="programs">
      <div className="programs-header">
        <h1>Our Programs</h1>
        <p>
          Choose the right career path with our industry-oriented training
          programs.
        </p>
      </div>

      <div className="programs-grid">
        {courses.map((course, index) => (
          <div className="program-card" key={index}>
            <h2>{course.title}</h2>

            <span className="duration">{course.duration}</span>

            <p>{course.description}</p>

            <Button text="Enroll Now" />
          </div>
        ))}
      </div>
    </section>
  );
}

export default Programs;