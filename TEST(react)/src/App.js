import Hello from "./components/Hello";
import axios from 'axios';
import {useEffect, useState} from 'react';





function App() {
  const [main,config] = useState([])
  const [page,pconfig] = useState(0)
  useEffect(() =>{
    axios.get(`http://localhost:9920/api/todo?page=0&size=10`)
    .then(res => {
      config(res.data.size)
      pconfig(res.data.totalPages)
    });
  }, []);
  
  
  return (
    <div>
      <p>{main}개의 데이터가 불러와졌다</p>
      <p>{page}개의 페이지가 생성되었다</p>
    </div>

    
  );
}

export default App;
