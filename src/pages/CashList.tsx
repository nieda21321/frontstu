import { useEffect, useState } from "react";
import Calendar from "react-calendar";
import "react-calendar/dist/Calendar.css";
import "./CashCalendar.css";
import { format } from "date-fns";

/* ===== 타입 정의 ===== */
interface CashData {
  id?: number;
  cashDate: string;
  income: number;
  outgo: number;
}

// 상세 내역을 위한 타입 (태그 포함)
interface DailyDetail {
  id: number;
  kind: "수입" | "지출";
  money: number;
  memo: string;
  tagName?: string;
}

// 백엔드 /api/cash/list 응답 구조 정의
interface CashListResponse {
  cashInfoDetail: {
    id: number;
    kind: "수입" | "지출";
    money: number;
    memo: string;
    cashDate: string;
    userId: number;
  } | {
    id: number;
    kind: "수입" | "지출";
    money: number;
    memo: string;
    cashDate: string;
    userId: number;
  }[];
  hashInfoDetail?: {
    tagName: string;
  } | {
    tagName: string;
  }[];
}

interface FormData {
  kind: "수입" | "지출";
  money: number;
  memo: string;
  tagName: string;
}

export default function CashList() {
  const [selectedDate, setSelectedDate] = useState<Date>(new Date());
  const [monthlyData, setMonthlyData] = useState<CashData[]>([]);
  const [dailyDetail, setDailyDetail] = useState<DailyDetail[]>([]);
  const [isModalOpen, setIsModalOpen] = useState(false);
  const [isEditMode, setIsEditMode] = useState(false);
  const [currentId, setCurrentId] = useState<number | null>(null);
  const [refreshTrigger, setRefreshTrigger] = useState(0);

  const [formData, setFormData] = useState<FormData>({
    kind: "지출",
    money: 0,
    memo: "",
    tagName: ""
  });

  const userId = 1;

  const getAuthHeaders = () => {
    const token = localStorage.getItem("token");
    return {
      "Content-Type": "application/json",
      "Authorization": `Bearer ${token}`
    };
  };

  useEffect(() => {
    const fetchData = async () => {
      const startOfMonth = format(new Date(selectedDate.getFullYear(), selectedDate.getMonth(), 1), "yyyy-MM-dd");
      const endOfMonth = format(new Date(selectedDate.getFullYear(), selectedDate.getMonth() + 1, 1), "yyyy-MM-dd");
      const formattedSelected = format(selectedDate, "yyyy-MM-dd");

      try {
        const [summaryRes, detailRes] = await Promise.all([
          fetch(`http://localhost/api/cash/calendar?userId=${userId}&startDate=${startOfMonth}&lastDate=${endOfMonth}`, {
            headers: getAuthHeaders()
          }),
          fetch(`http://localhost/api/cash/list?id=0&userId=${userId}&selectDate=${formattedSelected}`, {
            headers: getAuthHeaders()
          })
        ]);

        if (summaryRes.ok && detailRes.ok) {
          const summaryData: CashData[] = await summaryRes.json();
          const detailData: CashListResponse = await detailRes.json();

          setMonthlyData(Array.isArray(summaryData) ? summaryData : []);

          if (detailData && detailData.cashInfoDetail) {
            // 단일 객체일 경우를 대비해 배열로 정규화
            const cashes = Array.isArray(detailData.cashInfoDetail) 
              ? detailData.cashInfoDetail 
              : [detailData.cashInfoDetail];
            
            const tags = Array.isArray(detailData.hashInfoDetail) 
              ? detailData.hashInfoDetail 
              : detailData.hashInfoDetail ? [detailData.hashInfoDetail] : [];

            // 타입 안전하게 데이터 병합
            const combined: DailyDetail[] = cashes.map((c, idx) => ({
              id: c.id,
              kind: c.kind,
              money: c.money,
              memo: c.memo,
              tagName: tags[idx]?.tagName || ""
            }));

            setDailyDetail(combined);
          } else {
            setDailyDetail([]);
          }
        }
      } catch (error) {
        console.error("데이터 로드 오류:", error);
        setDailyDetail([]);
      }
    };

    fetchData();
  }, [selectedDate, userId, refreshTrigger]);

  const handleSaveCash = async () => {
    const formattedDate = format(selectedDate, "yyyy-MM-dd");
    const payload = {
      cashDTO: {
        id: currentId,
        userId,
        kind: formData.kind,
        money: formData.money,
        memo: formData.memo,
        cashDate: formattedDate
      },
      hashtagDTO: { tagName: formData.tagName }
    };

    const url = isEditMode ? "http://localhost/api/cash/modifyCash" : "http://localhost/api/cash/addCash";

    try {
      const res = await fetch(url, {
        method: "POST",
        headers: getAuthHeaders(),
        body: JSON.stringify(payload)
      });

      if (res.ok) {
        alert(isEditMode ? "수정되었습니다." : "등록되었습니다.");
        closeModal();
        setRefreshTrigger(prev => prev + 1);
      }
    } catch (error) {
      console.error("저장 오류:", error);
    }
  };

  const handleDelete = async (id: number) => {
    if (!window.confirm("정말 삭제하시겠습니까?")) return;
    try {
      const res = await fetch(`http://localhost/api/cash/remove/${id}?userId=${userId}`, { 
        method: "DELETE",
        headers: getAuthHeaders()
      });
      if (res.ok) {
        alert("삭제되었습니다.");
        setRefreshTrigger(prev => prev + 1);
      }
    } catch (error) {
      console.error("삭제 실패:", error);
    }
  };

  const openEditModal = (item: DailyDetail) => {
    setIsEditMode(true);
    setCurrentId(item.id);
    setFormData({ 
      kind: item.kind, 
      money: item.money, 
      memo: item.memo, 
      tagName: item.tagName || "" 
    });
    setIsModalOpen(true);
  };

  const closeModal = () => {
    setIsModalOpen(false);
    setIsEditMode(false);
    setCurrentId(null);
    setFormData({ kind: "지출", money: 0, memo: "", tagName: "" });
  };

  return (
    <div className="max-w-screen-2xl mx-auto">
      <div className="bg-white p-8 rounded-xl shadow-lg border border-gray-100">
        <div className="flex justify-between items-center mb-8">
          <h2 className="text-2xl font-bold text-gray-800">가계부 관리</h2>
          <button 
            onClick={() => setIsModalOpen(true)}
            className="bg-blue-600 text-white px-3 py-1.5 text-sm rounded-lg hover:bg-blue-700 transition-colors"
          >
            가계부 등록
          </button>
        </div>

        <div className="grid grid-cols-1 lg:grid-cols-3 gap-8">
          <div className="lg:col-span-2 bg-gray-50 p-6 rounded-xl border border-gray-100">
            <Calendar 
              onChange={(v) => setSelectedDate(v as Date)} 
              value={selectedDate}
              formatDay={(_, date) => format(date, "d")}
              tileContent={({ date }) => {
                const d = monthlyData.find(m => m.cashDate === format(date, "yyyy-MM-dd"));
                return d ? (
                  <div className="text-[10px] mt-1 font-medium">
                    {d.income > 0 && <div className="text-blue-500">+{d.income.toLocaleString()}</div>}
                    {d.outgo > 0 && <div className="text-red-500">-{d.outgo.toLocaleString()}</div>}
                  </div>
                ) : null;
              }}
            />
          </div>

          <div className="lg:col-span-1">
            <h3 className="text-lg font-bold text-gray-700 mb-4">{format(selectedDate, "MM월 dd일")} 내역</h3>
            <div className="space-y-4 max-h-[600px] overflow-y-auto pr-2">
              {dailyDetail.length > 0 ? dailyDetail.map((item) => (
                <div key={item.id} className="p-4 bg-white border border-gray-100 rounded-xl shadow-sm">
                  <div className="flex justify-between items-center mb-2">
                    <span className={`px-2 py-0.5 rounded-full text-[10px] font-bold ${item.kind === '수입' ? 'bg-blue-50 text-blue-600' : 'bg-red-50 text-red-600'}`}>{item.kind}</span>
                    <span className="font-bold text-gray-800">{item.money.toLocaleString()}원</span>
                  </div>
                  {item.tagName && (
                    <div className="flex gap-1 mb-2">
                      <span className="text-[11px] font-semibold text-blue-600 bg-blue-50 px-2 py-0.5 rounded">#{item.tagName}</span>
                    </div>
                  )}
                  <p className="text-sm text-gray-500 mb-4">{item.memo}</p>
                  <div className="flex justify-end gap-2 border-t border-gray-50 pt-3">
                    <button onClick={() => openEditModal(item)} className="px-3 py-1.5 text-sm border border-gray-200 text-gray-600 rounded-lg hover:bg-gray-50">수정</button>
                    <button onClick={() => handleDelete(item.id)} className="px-3 py-1.5 text-sm bg-red-50 text-red-600 rounded-lg hover:bg-red-100">삭제</button>
                  </div>
                </div>
              )) : <p className="text-gray-400 text-center py-10">내역이 없습니다.</p>}
            </div>
          </div>
        </div>

        {isModalOpen && (
          <div className="fixed inset-0 bg-black/40 flex items-center justify-center z-50 backdrop-blur-sm">
            <div className="bg-white p-8 rounded-2xl w-full max-w-md shadow-2xl">
              <h2 className="text-2xl font-bold mb-2">가계부 {isEditMode ? "수정" : "등록"}</h2>
              <p className="text-sm text-gray-400 mb-6">{format(selectedDate, "yyyy년 MM월 dd일")} 내역을 입력합니다.</p>
              
              <div className="space-y-5">
                <div>
                  <label className="block text-xs font-semibold text-gray-500 mb-1.5 ml-1">구분</label>
                  <select 
                    className="w-full border border-gray-200 p-2.5 rounded-xl outline-none focus:ring-2 focus:ring-blue-500"
                    value={formData.kind}
                    onChange={(e) => setFormData({...formData, kind: e.target.value as "수입" | "지출"})}
                  >
                    <option value="지출">지출</option>
                    <option value="수입">수입</option>
                  </select>
                </div>
                <div>
                  <label className="block text-xs font-semibold text-gray-500 mb-1.5 ml-1">금액</label>
                  <input 
                    type="number" className="w-full border border-gray-200 p-2.5 rounded-xl outline-none focus:ring-2 focus:ring-blue-500"
                    value={formData.money}
                    onChange={(e) => setFormData({...formData, money: Number(e.target.value)})}
                  />
                </div>
                <div>
                  <label className="block text-xs font-semibold text-gray-500 mb-1.5 ml-1">내용</label>
                  <input 
                    type="text" className="w-full border border-gray-200 p-2.5 rounded-xl outline-none focus:ring-2 focus:ring-blue-500"
                    value={formData.memo}
                    onChange={(e) => setFormData({...formData, memo: e.target.value})}
                  />
                </div>
                <div>
                  <label className="block text-xs font-semibold text-gray-500 mb-1.5 ml-1">태그 (# 제외)</label>
                  <input 
                    type="text" 
                    placeholder="예: 식비"
                    className="w-full border border-gray-200 p-2.5 rounded-xl outline-none focus:ring-2 focus:ring-blue-500"
                    value={formData.tagName}
                    onChange={(e) => setFormData({...formData, tagName: e.target.value})}
                  />
                </div>
                <div className="flex justify-end gap-3 mt-8">
                  <button onClick={closeModal} className="px-3 py-1.5 text-sm font-medium border border-gray-200 text-gray-600 rounded-xl hover:bg-gray-50">취소</button>
                  <button onClick={handleSaveCash} className="px-3 py-1.5 text-sm font-medium bg-blue-600 text-white rounded-xl hover:bg-blue-700 shadow-md">
                    {isEditMode ? "수정완료" : "저장하기"}
                  </button>
                </div>
              </div>
            </div>
          </div>
        )}
      </div>
    </div>
  );
}