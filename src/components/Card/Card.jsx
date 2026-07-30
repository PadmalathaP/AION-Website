import "./Card.css";

function Card({ icon, title, children }) {
  return (
    <div className="card">
      <div className="card-title">
        {icon}
        <h2>{title}</h2>
      </div>

      <div className="card-content">
        {children}
      </div>
    </div>
  );
}

export default Card;