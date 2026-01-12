import { BrowserRouter, Route, Routes } from 'react-router-dom'
import Signup from './pages/Signup'
import Login from './pages/Login'
import UserList from './pages/UserList'
import AdminLayout from './layouts/AdminLayout' // 레이아웃 임포트
import UserDetail from './pages/UserDetail'
import CashList from './pages/CashList'

function App() {
  return (
    <BrowserRouter>
      <Routes>
        {/* 1. 레이아웃이 없는 페이지 (Full Page) */}
        <Route path="/" element={<Login />} />
        <Route path="/Login" element={<Login />} />
        <Route path="/Signup" element={<Signup />} />

        {/* 2. 관리자 레이아웃이 적용되는 페이지 그룹 */}
        <Route element={<AdminLayout />}>
          {/* AdminLayout 내부의 <Outlet /> 자리에 아래 페이지들이 갈아끼워집니다. */}
          <Route path="/users/list" element={<UserList />} />
          <Route path="/userDetail/:username" element={<UserDetail />} />
          <Route path="/cash/calendar" element={<CashList />} />
        </Route>
      </Routes>
    </BrowserRouter>
  )
}

export default App