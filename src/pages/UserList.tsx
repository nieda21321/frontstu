import { useEffect, useState } from "react";
import { useNavigate } from "react-router-dom";

interface User {
  id: number;
  username: string;
  role: string;
  createAt: string;
}

export default function UserList() {
  const [users, setUsers] = useState<User[]>([]);
  const [searchCondition, setSearchCondition] = useState("");
  const navigate = useNavigate();
  const token = localStorage.getItem("token");

  // 1. 회원 리스트 불러오기 (검색 포함)
  const fetchUsers = (condition: string = "") => {
    fetch(`http://localhost/api/user/list?searchUserCondition=${condition}`, {
      method: "GET",
      headers: {
        Authorization: "Bearer " + token,
      },
    })
      .then((res) => {
        if (!res.ok) throw new Error("목록을 불러오는데 실패했습니다.");
        return res.json();
      })
      .then((data) => setUsers(data))
      .catch((err) => alert(err.message));
  };

  useEffect(() => {
    fetchUsers();
  }, []);

  // 2. 회원 탈퇴(삭제) 처리
  const handleDelete = (username: string) => {
    if (!window.confirm(`${username} 회원을 탈퇴 처리하시겠습니까?`)) return;

    fetch(`http://localhost/api/user/draw/${username}`, {
      method: "DELETE",
      headers: {
        Authorization: "Bearer " + token,
      },
    })
      .then((res) => {
        if (!res.ok) throw new Error("탈퇴 처리에 실패했습니다.");
        alert("회원 탈퇴 성공");
        fetchUsers(); // 목록 새로고침
      })
      .catch((err) => alert(err.message));
  };

  return (
  <>
    {/* 헤더 및 검색 영역: 상단 여백 제거 및 레이아웃 유지 */}
    <div className="flex justify-between items-center mb-8">
      {/* <h2> 타이틀 가이드라인 적용: text-2xl */}
      <h2 className="text-2xl font-bold text-gray-800">전체 회원 목록</h2>
      
      {/* 검색 바 영역 */}
      <div className="flex gap-2">
        <input
          type="text"
          placeholder="사용자명 검색"
          value={searchCondition}
          className="border border-gray-300 rounded-lg px-3 py-1.5 text-sm focus:ring-2 focus:ring-blue-500 outline-none transition-all"
          onChange={(e) => setSearchCondition(e.target.value)}
        />
        <button
          onClick={() => fetchUsers(searchCondition)}
          className="bg-blue-600 text-white px-3 py-1.5 text-sm rounded-lg hover:bg-blue-700 transition-colors font-medium"
        >
          검색
        </button>
      </div>
    </div>

    {/* 테이블 영역: 불필요한 외곽 div를 제거하고 표 자체에 집중 */}
    <div className="overflow-x-auto">
      <table className="w-full text-left border-collapse">
        <thead>
          <tr className="border-b border-gray-100 text-gray-400 text-sm uppercase">
            <th className="pb-4 font-semibold">ID</th>
            <th className="pb-4 font-semibold">Username</th>
            <th className="pb-4 font-semibold">Role</th>
            <th className="pb-4 font-semibold">가입일</th>
            <th className="pb-4 font-semibold text-center">관리</th>
          </tr>
        </thead>
        <tbody className="divide-y divide-gray-50">
          {users.length > 0 ? (
            users.map((user) => (
              <tr key={user.id} className="hover:bg-gray-50/50 transition-colors group">
                <td className="py-4 text-sm text-gray-600">{user.id}</td>
                <td className="py-4 font-medium text-gray-900">{user.username}</td>
                <td className="py-4">
                  <span className={`px-2 py-0.5 rounded-full text-xs font-bold ${
                    user.role === 'ADMIN' 
                      ? 'bg-purple-100 text-purple-700' 
                      : 'bg-blue-100 text-blue-700'
                  }`}>
                    {user.role}
                  </span>
                </td>
                <td className="py-4 text-sm text-gray-500">{user.createAt}</td>
                <td className="py-4">
                  <div className="flex justify-center gap-2">
                    {/* 상세 버튼: 가이드라인 준수 (px-3 py-1.5 text-sm) */}
                    <button
                      onClick={() => navigate(`/userDetail/${user.username}`)}
                      className="border border-gray-300 text-gray-600 px-3 py-1.5 text-sm rounded-lg hover:bg-gray-100 transition-colors"
                    >
                      상세
                    </button>
                    {/* 삭제 버튼: 가이드라인 준수 (px-3 py-1.5 text-sm) */}
                    <button
                      onClick={() => handleDelete(user.username)}
                      className="bg-red-50 text-red-600 px-3 py-1.5 text-sm rounded-lg hover:bg-red-100 transition-colors"
                    >
                      삭제
                    </button>
                  </div>
                </td>
              </tr>
            ))
          ) : (
            <tr>
              <td colSpan={5} className="py-16 text-center text-gray-400">
                조회된 회원이 없습니다.
              </td>
            </tr>
          )}
        </tbody>
      </table>
    </div>
  </>
);
}