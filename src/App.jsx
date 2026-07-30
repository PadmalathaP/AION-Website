import "./App.css";
import { BrowserRouter, Routes, Route } from "react-router-dom";

import Header from "./components/Header/Header";
import Navbar from "./components/Navbar/Navbar";
import Footer from "./components/Footer/Footer";

import Home from "./pages/Home/Home";
import About from "./pages/About/About";
import Programs from "./pages/Programs/Programs";
import Admissions from "./pages/Admissions/Admissions";
import Placement from "./pages/Placement/Placement";
import Research from "./pages/Research/Research";
import Faculty from "./pages/Faculty/Faculty";
import Contact from "./pages/Contact/Contact";
import Recruitment from "./pages/Recruitment/Recruitment";

function App() {
  return (
    <BrowserRouter>
      <Header />
      <Navbar />

      <Routes>
        <Route path="/" element={<Home />} />
        <Route path="/about" element={<About />} />
        <Route path="/programs" element={<Programs />} />
        <Route path="/admissions" element={<Admissions />} />
        <Route path="/placement" element={<Placement />} />
        <Route path="/research" element={<Research />} />
        <Route path="/faculty" element={<Faculty />} />
        <Route path="/contact" element={<Contact />} />
          <Route path="/recruitment" element={<Recruitment />} />
      </Routes>

      <Footer />
    </BrowserRouter>
  );
}

export default App;