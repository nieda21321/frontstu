import { useEffect, useState } from "react";
import { useParams, useNavigate } from "react-router-dom";

interface User {
  id: number;
  username: string;
  role: string;
  createAt: string;
}

export default function UserDetail() {
  const { username } = useParams(); // URL 파라미터에서 username 추출
  const navigate = useNavigate();
  const token = localStorage.getItem("token");

  const [user, setUser] = useState<User | null>(null);
  const [oldPassword, setOldPassword] = useState("");
  const [newPassword, setNewPassword] = useState("");
  const [isLoading, setIsLoading] = useState(true);

  // 1. 사용자 상세 정보 로드
  useEffect(() => {
    fetch(`http://localhost/api/user/infoDetail/${username}`, {
      method: "GET",
      headers: {
        Authorization: "Bearer " + token,
      },
    })
      .then((res) => {
        if (!res.ok) throw new Error("사용자 정보를 가져오지 못했습니다.");
        return res.json();
      })
      .then((data) => {
        setUser(data);
        setIsLoading(false);
      })
      .catch((err) => {
        alert(err.message);
        navigate("/users/list");
      });
  }, [username, navigate, token]);

  // 2. 정보 수정 제출 (비밀번호 변경 위주)
  const handleUpdate = (e: React.FormEvent) => {
    e.preventDefault();

    const updateData = {
      username: user?.username,
      oldPassword: oldPassword,
      newPassword: newPassword,
      role: user?.role
    };

    fetch(`http://localhost/api/user/edit/${username}`, {
      method: "PUT",
      headers: {
        "Content-Type": "application/json",
        Authorization: "Bearer " + token,
      },
      body: JSON.stringify(updateData),
    })
      .then((res) => {
        if (!res.ok) throw new Error("수정에 실패했습니다. 비밀번호를 확인하세요.");
        alert("정보가 성공적으로 수정되었습니다.");
        navigate("/users/list");
      })
      .catch((err) => alert(err.message));
  };

  if (isLoading) return <div className="p-8 text-center text-gray-500">로딩 중...</div>;

  return (
    <>
      {/* 제목 가이드라인 적용: text-2xl */}
      <div className="mb-8 border-b border-gray-50 pb-4">
        <h2 className="text-2xl font-bold text-gray-800">사용자 상세 정보</h2>
        <p className="text-gray-400 text-sm mt-1">사용자의 기본 정보 확인 및 관리가 가능합니다.</p>
      </div>

      <form onSubmit={handleUpdate} className="space-y-6">
        <div className="grid grid-cols-1 md:grid-cols-2 gap-6">
          {/* 아이디 (수정 불가) */}
          <div className="space-y-2">
            <label className="text-sm font-semibold text-gray-600">아이디</label>
            <input
              type="text"
              value={user?.username || ""}
              disabled
              className="w-full bg-gray-50 border border-gray-200 rounded-lg px-4 py-2.5 text-gray-500 cursor-not-allowed"
            />
          </div>

          {/* 권한 (뱃지 형태 표시) */}
          <div className="space-y-2">
            <label className="text-sm font-semibold text-gray-600">현재 권한</label>
            <div className="py-2">
              <span className={`px-3 py-1 rounded-full text-xs font-bold ${
                user?.role === 'ADMIN' ? 'bg-purple-100 text-purple-700' : 'bg-blue-100 text-blue-700'
              }`}>
                {user?.role}
              </span>
            </div>
          </div>

          {/* 비밀번호 수정 섹션 */}
          <div className="space-y-2">
            <label className="text-sm font-semibold text-gray-600">기존 비밀번호</label>
            <input
              type="password"
              placeholder="본인 확인을 위해 입력하세요"
              value={oldPassword}
              onChange={(e) => setOldPassword(e.target.value)}
              className="w-full border border-gray-300 rounded-lg px-4 py-2.5 text-sm focus:ring-2 focus:ring-blue-500 outline-none transition-all"
              required
            />
          </div>

          <div className="space-y-2">
            <label className="text-sm font-semibold text-gray-600">새 비밀번호</label>
            <input
              type="password"
              placeholder="변경할 비밀번호 입력"
              value={newPassword}
              onChange={(e) => setNewPassword(e.target.value)}
              className="w-full border border-gray-300 rounded-lg px-4 py-2.5 text-sm focus:ring-2 focus:ring-blue-500 outline-none transition-all"
              required
            />
          </div>
        </div>

        {/* 하단 버튼 영역: 가이드라인 준수 (px-3 py-1.5 text-sm) */}
        <div className="flex justify-end gap-3 pt-6 border-t border-gray-50">
          <button
            type="button"
            onClick={() => navigate("/users/list")}
            className="px-3 py-1.5 text-sm font-medium border border-gray-300 text-gray-600 rounded-lg hover:bg-gray-50 transition-colors"
          >
            취소
          </button>
          <button
            type="submit"
            className="px-3 py-1.5 text-sm font-medium bg-blue-600 text-white rounded-lg hover:bg-blue-700 shadow-sm transition-colors"
          >
            변경사항 저장
          </button>
        </div>
      </form>
    </>
  );
}