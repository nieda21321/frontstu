import { useEffect, useState } from "react";
import { useParams, useNavigate } from "react-router-dom";

function CountryOne() {
  
  const {countryId} = useParams();

  // [상태변수, 상태변수변경함수] 매개값은 상태변수 초기값
  const [country, setCountry] = useState({
    countryId: "",
    country: "",
    lastUpdate: "",
  });

  useEffect( () => {
    fetch("http://localhost/one/" + countryId)
    .then((res) => { 
      return res.json() 
    })
    .then( (data) => {
      setCountry(data)
    })
  }, []);

  // 코드에서 라우팅 
  const navigate = useNavigate();


  return (
    <>
     <h1>CountryOne({countryId})</h1>
     <table>
        <thead>
          <tr>
            <th>countryId</th>
            <th>country</th>
            <th>lastUpdate</th>
          </tr>
        </thead>
        <tbody>
          <tr>
            <td>{country.countryId}</td>
            <td>{country.country}</td>
            <td>{country.lastUpdate}</td>
          </tr>
        </tbody>
     </table>
     <div className="flex gap-5">
      
      {/* 비동기 삭제 호출 후 목록으로 이동 */}
      <input type="button" value="삭제" 
        onClick={ () => {
          fetch("http://localhost/remove/" + countryId, {method:"DELETE"})
          .then( (res) => {
            if (res.ok) {
              alert("삭제 성공");
              navigate("/");
            } else {
              alert("삭제 실패");
            }
          })
        }}/>

      <input type="button" value="수정" 
        onClick={ () => {
          navigate("/CountryEdit/" + countryId);
        }}
      />

     </div>
    </>
  );
}

export default CountryOne