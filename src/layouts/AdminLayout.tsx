import Header from "../components/Header";
import LsideMenu from "../components/LSideMenu";
import { Outlet } from "react-router-dom";

export default function AdminLayout() {
  return (
    <div className="flex flex-col min-h-screen">
      {/* 상단 헤더 */}
      <Header />
      
      <div className="flex flex-1">
        {/* 좌측 사이드바 고정 */}
        <LsideMenu />
        
        {/* 우측 메인 콘텐츠 영역 (가이드라인 적용) */}
        <main className="flex-1 bg-gray-50 p-8 overflow-y-auto">
          <div className="max-w-screen-2xl mx-auto">
             {/* bg-white p-8 rounded-xl shadow-lg border border-gray-100 가이드 적용 영역 */}
            <div className="bg-white p-8 rounded-xl shadow-lg border border-gray-100">
              <Outlet /> {/* 여기서 각 페이지(userList, cash 등)가 렌더링됩니다 */}
            </div>
          </div>
        </main>
      </div>
    </div>
  );
}