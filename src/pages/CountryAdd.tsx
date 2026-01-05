import { useState } from "react";
import { useNavigate } from "react-router-dom";

function CountryAdd() {
  
    // [상태변수, 상태변수변경함수] 매개값은 상태변수 초기값
    const [country, setCountry] = useState("");

    // 코드에서 라우팅 
  const navigate = useNavigate();

  return (
    <>
     <h1>CountryAdd</h1>
     <table>
        <thead>
          <tr>
            <th>country</th>
          </tr>
        </thead>
        <tbody>
          <tr>
            <td>
            <input
              type="text"
              value={country}
              onChange={(e) =>
                setCountry((e.target.value))
              }
              placeholder="나라 이름 입력"
            />
            </td>
          </tr>
        </tbody>
     </table>
     <div className="flex gap-5">
      

      <input type="button" value="취소" 
        onClick={ () => {
          navigate("/");
        }}
      />

      {/* 비동기 수정 호출 후 상세정보 이동 */}
      <input type="button" value="확인" 
        onClick={ () => {
          fetch("http://localhost/add", 
          {
            method: "POST",
            headers: {
              "Content-Type": "application/json",
            },
            body: JSON.stringify({country}), // 서버가 body를 요구한다면
          })
          .then((res) => {
            if (res.ok) {
              alert("입력 성공");
              navigate("/");
            } else {
              alert("입력 실패");
            }
          });
        }}/>

     </div>
    </>
  );
}

export default CountryAdd