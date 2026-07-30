import "./Button.css";

function Button({ text, onClick, type = "button", className = "" }) {
  return (
    <button
      type={type}
      className={`btn-primary ${className}`}
      onClick={onClick}
    >
      {text}
    </button>
  );
}

export default Button;;