import "./Card.css";

function Card({ icon, title, children }) {
  return (
    <div className="card">

      <h2>
        <span className="icon">{icon}</span>
        {title}
      </h2>

      {children}

    </div>
  );
}

export default Card;