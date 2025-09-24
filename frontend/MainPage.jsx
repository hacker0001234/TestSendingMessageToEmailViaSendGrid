import {useEffect, useState} from "react";
import axios from "axios";

export default function MainPage(){

    const [text, setText] = useState("");

    const sendText = () =>{
        axios.post("http://localhost:8081/send",{text:text}).then();
    }

    return(
        <>
            <input type={"text"} onChange={(e) => setText(e.target.value)}/>
            <p>{text}</p>
            <button onClick={sendText}>send</button>
        </>
    )
}