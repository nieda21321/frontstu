import { useEffect, useState } from "react";
import { useNavigate } from "react-router-dom";

export default function Header() {
  const [moreInfo, setMoreInfo] = useState("");
  const navigate = useNavigate();

  const handleLogout = () => {
    localStorage.removeItem("token");
    localStorage.removeItem("username");
    localStorage.removeItem("role");
    navigate("/");
  };

  useEffect(() => {
    const token = localStorage.getItem("token");
    if (!token) return;

    fetch("http://localhost/api/me", {
      method: "get",
      headers: {
        "Content-Type": "application/json",
        "Authorization": "Bearer " + token
      }
    })
      .then((res) => {
        if (!res.ok) throw new Error("인증실패 " + res.status);
        return res.text();
      })
      .then((data) => setMoreInfo(data))
      .catch((err) => {
        alert(err.message);
        navigate("/Login");
      });
  }, [navigate]);

  return (
    /* 헤더는 보통 전체 너비(w-full)를 차지하고 내부에 컨테이너를 둡니다 */
    <header className="w-full bg-white border-b border-gray-100 shadow-sm sticky top-0 z-50">
      <div className="max-w-screen-2xl mx-auto px-8 h-16 flex items-center justify-between">
        
        {/* 왼쪽: 로고 또는 서비스명 (h2 타이틀 스타일 활용) */}
        <div className="flex items-center gap-4 cursor-pointer" onClick={() => navigate("/")}>
          <h2 className="text-2xl font-bold text-blue-600">CashBook</h2>
          <span className="bg-blue-50 text-blue-700 text-xs px-2 py-0.5 rounded-full font-medium">
            {localStorage.getItem("role")}
          </span>
        </div>

        {/* 오른쪽: 유저 정보 및 로그아웃 */}
        <div className="flex items-center gap-6">
          <div className="text-sm text-gray-600">
            <span className="font-bold text-gray-900">{localStorage.getItem("username")}</span>님 반갑습니다
            {moreInfo && <span className="ml-2 text-gray-400">({moreInfo})</span>}
          </div>

          {/* 버튼: px-3 py-1.5 text-sm 가이드 적용 */}
          <button
            onClick={handleLogout}
            className="bg-white border border-gray-300 text-gray-700 px-3 py-1.5 text-sm rounded-lg hover:bg-gray-50 transition-colors"
          >
            로그아웃
          </button>
        </div>
      </div>
    </header>
  );
}