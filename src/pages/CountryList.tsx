import { useEffect, useState } from "react";
import { Link } from "react-router-dom";

function CountryList() {

  const [currentPage, setCurrentPage] = useState(1);
  const [conturyList, setCounturyList] = useState([]);

  useEffect( () => {
    // 비동기호출로 countryList
    fetch("http://localhost/list/" + currentPage)
    .then( (res) => {
      return res.json();
    })
    .then((data) => {
      console.log("받은 데이터:", data); // 이거 추가
      console.log("첫 번째 아이템:", data[0]); // 이거 추가
      setCounturyList(data);
    })
  }, [currentPage]);

  return (
    <>
    <div>
        <h1>CountryList</h1>
    </div>
    <table>
      <thead>
        <tr>
          <th>countryId</th>
          <th>country</th>
        </tr>
      </thead>
      <tbody>
        {
          conturyList.map( (c) => (
            <tr key={c.countryId}>
              <td>{c.countryId}</td>
              <td>
                <Link to={`/CountryOne/${c.countryId}`}>{c.country}</Link>
                {/* 
                <Link to={'/CountryOne/' + c.countryId}>{c.country}</Link> 
                */}
              </td>
            </tr>
          ))
        }
      </tbody>
    </table>

    <div className="flex gap-5">
      <input type = "button" value="이전"
        onClick={ () => {
            if(currentPage == 1) return;
            setCurrentPage(currentPage-1);
        }}
      /> 

      <span>{currentPage}</span>

      <input type = "button" value="다음"
        onClick={ () => {
            // if(currentPage == lastPage) return;
            setCurrentPage(currentPage+1); 
        }}
      />
    </div>

    </>
  );
}

export default CountryList
