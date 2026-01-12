import { useState } from "react"
import { useNavigate } from "react-router-dom";

export default function Signup() {

    const[userName, setUserName] = useState("");
    const[userPassword, setPassword] = useState("");
    // link를 코드로 구현하는 api
    const navigate = useNavigate();


    const handleSignup = () => {

        fetch("http://localhost/auth/signup", {
            method:"post",
            headers: {"Content-Type" : "application/json"},
            body: JSON.stringify ({
                "username":userName,
                "password":userPassword,
                "role":"USER"
            })
        }).then(
            (res) => {
                return res.text();
            })
        .then(
            (data) => {
                alert(data);
                navigate("/Login");
            }
        ).catch((err) => alert(err.message))

    }

    // useref 훅
    return (
    <>
       <h1>회원가입</h1>
        <div>
            <input type="text" placeholder="username" value={userName}
            onChange={(e) => {
                return setUserName(e.target.value);
            }}/>
            <input type="password" placeholder="password" value={userPassword}
            onChange={(e) => setPassword(e.target.value)}/>
        </div>
        <div>
            <button onClick={handleSignup}>회원가입</button>
        </div>
    </>
  )
}
