import { useState } from "react";
import { useNavigate } from "react-router-dom";

export default function Login() {

    const[userName, setUserName] = useState("");
    const[userPassword, setPassword] = useState("");
    // link를 코드로 구현하는 api
    const navigate = useNavigate();
    // msg
    const [msg, setMsg] = useState("");

    const handleLogin = () => {
        setMsg("");
        fetch("http://localhost/auth/login",{
            method: "post",
            headers: {
                "Content-Type" : "application/json"
            },
            body: JSON.stringify({
                "username":userName,
                "password":userPassword
            })
        }).then( (res) => {

            if(!res.ok) {

                if(res.status == 404) {

                    throw new Error("존재하지 않는 사용자");
                } else if ( res.status == 401 ) {

                    throw new Error("비밀번호가 잘못 되었습니다");
                } else {

                    throw new Error("로그인 실패");
                }
            }
            return res.json();
        }).then( (data) => {
            // 로그인 성공 정보 저장 - 로컬저장소, 전역저장소( ex : zustand )
            localStorage.setItem("token", data.token);
            localStorage.setItem("username", data.username);
            localStorage.setItem("role", data.role);
            navigate("/Me");
            alert("login success" + localStorage.getItem("username"));
        }).catch((err) => {
            return setMsg(err.message);
        })
    }
  return (
    <>
       <h1>로그인</h1>
        <div>
            <input type="text" placeholder="username" value={userName}
            onChange={(e) => {
                return setUserName(e.target.value);
            }}/>
            <input type="password" placeholder="password" value={userPassword}
            onChange={(e) => setPassword(e.target.value)}/>
        </div>
        <div>
            <button onClick={handleLogin}>로그인</button>
        </div>
        
        { msg && <div>{msg}</div>}
    </>
  )
}
