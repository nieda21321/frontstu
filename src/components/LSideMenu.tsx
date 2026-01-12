import { useNavigate, useLocation } from "react-router-dom";

export default function LsideMenu() {
  const navigate = useNavigate();
  const location = useLocation();

  // 메뉴 구성을 배열로 관리하면 유지보수가 편합니다.
  const menuItems = [
    { name: "전체회원목록", path: "/users/list", icon: "👥" },
    { name: "가계부", path: "/cash/calendar", icon: "💰" },
    { name: "해시태그순위", path: "/hashtagRank", icon: "🏷️" },
    { name: "통계", path: "/charts", icon: "📊" },
  ];

  return (
    <aside className="w-64 min-h-screen bg-white border-r border-gray-100 shadow-sm flex flex-col">
      {/* 메뉴 상단 타이틀: text-lg 가이드 적용 */}
      <div className="p-6">
        <h3 className="text-lg font-bold text-gray-400 uppercase tracking-wider">
          Management
        </h3>
      </div>

      <nav className="flex-1 px-4 space-y-1">
        {menuItems.map((item) => {
          // 현재 경로와 일치하는지 확인하여 활성화 스타일 적용
          const isActive = location.pathname.startsWith(item.path);

          return (
            <button
              key={item.path}
              onClick={() => navigate(item.path)}
              className={`w-full flex items-center gap-3 px-4 py-3 text-sm font-medium rounded-xl transition-all ${
                isActive
                  ? "bg-blue-50 text-blue-600 shadow-sm"
                  : "text-gray-600 hover:bg-gray-50 hover:text-gray-900"
              }`}
            >
              <span className="text-lg">{item.icon}</span>
              {item.name}
            </button>
          );
        })}
      </nav>

      {/* 하단 정보 섹션 */}
      <div className="p-4 border-t border-gray-50">
        <div className="bg-gray-50 rounded-lg p-3">
          <p className="text-xs text-gray-500 uppercase font-bold mb-1">System Status</p>
          <div className="flex items-center gap-2 text-xs text-green-600 font-medium">
            <span className="w-2 h-2 bg-green-500 rounded-full animate-pulse"></span>
            Server Online
          </div>
        </div>
      </div>
    </aside>
  );
}