import { useState } from "react";
import { useNavigate } from "react-router-dom";

export default function Login() {
  const [userName, setUserName] = useState("");
  const [userPassword, setPassword] = useState("");
  const navigate = useNavigate();
  const [msg, setMsg] = useState("");

  const handleLogin = () => {
    setMsg("");
    fetch("http://localhost/auth/login", {
      method: "post",
      headers: {
        "Content-Type": "application/json",
      },
      body: JSON.stringify({
        username: userName,
        password: userPassword,
      }),
    })
      .then((res) => {
        if (!res.ok) {
          if (res.status == 404) {
            throw new Error("존재하지 않는 사용자");
          } else if (res.status == 401) {
            throw new Error("비밀번호가 잘못 되었습니다");
          } else {
            throw new Error("로그인 실패");
          }
        }
        return res.json();
      })
      .then((data) => {
        localStorage.setItem("token", data.token);
        localStorage.setItem("username", data.username);
        localStorage.setItem("role", data.role);
        
        alert("login success " + localStorage.getItem("username"));
        navigate("/users/list");
      })
      .catch((err) => {
        setMsg(err.message);
      });
  };

  return (
    <div className="max-w-screen-2xl mx-auto flex justify-center items-center min-h-screen bg-gray-50">
      <div className="bg-white p-8 rounded-xl shadow-lg border border-gray-100 w-full max-w-md">
        
        <h2 className="text-2xl font-bold mb-6 text-center text-gray-800">로그인</h2>
        
        <div className="flex flex-col gap-4">
          <input
            type="text"
            placeholder="username"
            value={userName}
            className="border border-gray-300 p-2 rounded-lg w-full focus:outline-none focus:ring-2 focus:ring-blue-500"
            onChange={(e) => setUserName(e.target.value)}
          />
          <input
            type="password"
            placeholder="password"
            value={userPassword}
            className="border border-gray-300 p-2 rounded-lg w-full focus:outline-none focus:ring-2 focus:ring-blue-500"
            onChange={(e) => setPassword(e.target.value)}
          />
        </div>

        {/* 버튼 영역 */}
        <div className="mt-6 flex flex-col gap-2">
          <button
            onClick={handleLogin}
            className="bg-blue-600 text-white w-full px-3 py-1.5 text-sm rounded-lg hover:bg-blue-700 transition-colors font-medium"
          >
            로그인
          </button>
          
          {/* 회원가입 버튼 추가 */}
          <button
            onClick={() => navigate("/Signup")}
            className="bg-gray-100 text-gray-700 w-full px-3 py-1.5 text-sm rounded-lg hover:bg-gray-200 transition-colors font-medium"
          >
            회원가입
          </button>
        </div>

        {msg && (
          <div className="mt-4 text-red-500 text-sm text-center font-medium">
            {msg}
          </div>
        )}
      </div>
    </div>
  );
}