// --라우팅설정--
import { BrowserRouter, Routes, Route, Link } from 'react-router-dom';
// ------------

import Header from './components/Header';
import Footer from './components/Footer';
import CountryOne from './pages/CountryOne';
import CountryList from './pages/CountryList';
import CountryAdd from './pages/CountryAdd';
import CountryEdit from './pages/CountryEdit';

function App() {

  return (
    <>
        <div>
          <Header />
        </div>

        {/* 라우팅 설정 ====================== */}
        <BrowserRouter>

          <ul>
            <li><Link to= "/">목록</Link></li>
            <li><Link to= "/CountryAdd">추가</Link></li>
          </ul>
          
          <Routes>
            <Route path="/" element={<CountryList/>}></Route>
            <Route path="/CountryOne/:countryId" element={<CountryOne/>}></Route>
            <Route path="/CountryAdd" element={<CountryAdd/>}></Route>
            <Route path="/CountryEdit/:countryId" element={<CountryEdit/>}></Route>
          </Routes>

        </BrowserRouter>
        {/* ================================= */}

        <div>
          <Footer />
        </div>
    </>
  );
}

export default App
