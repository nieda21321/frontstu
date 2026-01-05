import { useEffect, useState } from "react";
import { useParams, useNavigate } from "react-router-dom";

function CountryEdit() {
  
  const {countryId} = useParams();
  
    // [상태변수, 상태변수변경함수] 매개값은 상태변수 초기값
    const [country, setCountry] = useState({
      countryId: countryId,
      country: "",
    });

    useEffect( () => {
      fetch("http://localhost/edit/" + countryId)
      .then( (res) => {
        return res.json();
      })
      .then( (data) => {
        console.log("수정 페이지 조회 데이터:", data);
        setCountry({
          countryId: data.countryId,
          country: data.country,
        });
      });
    }, [countryId]);

    // 코드에서 라우팅 
  const navigate = useNavigate();

  return (
    <>
     <h1>CountryOne({countryId})</h1>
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
              value={country.country}
              onChange={(e) =>
                setCountry((prev) => ({ ...prev, country: e.target.value }))
              }
            />
            </td>
          </tr>
        </tbody>
     </table>
     <div className="flex gap-5">
      

      <input type="button" value="취소" 
        onClick={ () => {
          navigate("/CountryOne/" + countryId);
        }}
      />

      {/* 비동기 수정 호출 후 상세정보 이동 */}
      <input type="button" value="확인" 
        onClick={ () => {
          fetch("http://localhost/edit/" + countryId, 
          {
            method: "PATCH",
            headers: {
              "Content-Type": "application/json",
            },
            body: JSON.stringify(country), // 서버가 body를 요구한다면
          })
          .then((res) => {
            if (res.ok) {
              alert("수정 성공");
              navigate("/CountryOne/" + countryId);
            } else {
              alert("수정 실패");
            }
          });
        }}/>

     </div>
    </>
  );
}

export default CountryEdit