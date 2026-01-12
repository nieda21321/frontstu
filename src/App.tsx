import { BrowserRouter, Link, Route, Routes } from 'react-router-dom'
import Signup from './pages/Signup'
import Login from './pages/Login'
import Me from './pages/Me'

function App() {

  return (
    <>
      <BrowserRouter>
        <ul>
          <li><Link to="/">회원가입</Link></li>
          <li><Link to="/Login">로그인</Link></li>
          <li><Link to="/Me">인증테스트(/api/me)</Link></li>
        </ul>

        <Routes>
          <Route path="/" element={<Signup />}/>
          <Route path="/Login" element={<Login />}/>
          <Route path="/Me" element={<Me />}/>
        </Routes>

      </BrowserRouter>
    </>
  )
}

export default App
