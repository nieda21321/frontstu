import { useState } from "react";
import { useNavigate } from "react-router-dom";

export default function Signup() {
  const [userName, setUserName] = useState("");
  const [userPassword, setPassword] = useState("");
  const navigate = useNavigate();

  const handleSignup = () => {
    fetch("http://localhost/auth/signup", {
      method: "post",
      headers: { "Content-Type": "application/json" },
      body: JSON.stringify({
        username: userName,
        password: userPassword,
        role: "USER",
      }),
    })
      .then((res) => {
        return res.text();
      })
      .then((data) => {
        alert(data);
        navigate("/");
      })
      .catch((err) => alert(err.message));
  };

  return (
    /* 전체 레이아웃 컨테이너 */
    <div className="max-w-screen-2xl mx-auto flex justify-center items-center min-h-screen bg-gray-50">
      
      {/* 메인 콘텐츠 영역 (화이트 박스) */}
      <div className="bg-white p-8 rounded-xl shadow-lg border border-gray-100 w-full max-w-md">
        
        {/* 타이틀: text-2xl */}
        <h2 className="text-2xl font-bold mb-6 text-center text-gray-800">회원가입</h2>
        
        <div className="flex flex-col gap-4">
          <div>
            <label className="block text-sm font-medium text-gray-700 mb-1">사용자 이름</label>
            <input
              type="text"
              placeholder="username"
              value={userName}
              className="border border-gray-300 p-2 rounded-lg w-full focus:outline-none focus:ring-2 focus:ring-green-500 transition-all"
              onChange={(e) => setUserName(e.target.value)}
            />
          </div>
          
          <div>
            <label className="block text-sm font-medium text-gray-700 mb-1">비밀번호</label>
            <input
              type="password"
              placeholder="password"
              value={userPassword}
              className="border border-gray-300 p-2 rounded-lg w-full focus:outline-none focus:ring-2 focus:ring-green-500 transition-all"
              onChange={(e) => setPassword(e.target.value)}
            />
          </div>
        </div>

        {/* 버튼 영역: 가로 정렬 */}
        <div className="mt-8 flex gap-3">
          {/* 취소 버튼: 누르면 메인(/)으로 이동 */}
          <button
            onClick={() => navigate("/")}
            className="flex-1 bg-gray-100 text-gray-700 px-3 py-1.5 text-sm rounded-lg hover:bg-gray-200 transition-colors font-medium"
          >
            취소
          </button>

          {/* 회원가입 버튼 */}
          <button
            onClick={handleSignup}
            className="flex-1 bg-green-600 text-white px-3 py-1.5 text-sm rounded-lg hover:bg-green-700 transition-colors font-medium"
          >
            회원가입
          </button>
        </div>

        <div className="mt-6 text-center">
            <p className="text-gray-500 text-xs">
                이미 계정이 있으신가요? <span onClick={() => navigate("/Login")} className="text-green-600 cursor-pointer hover:underline font-semibold">로그인하기</span>
            </p>
        </div>
      </div>
    </div>
  );
}