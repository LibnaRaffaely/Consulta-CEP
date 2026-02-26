import { useState } from "react";
import axios from "axios";
import "./App.css";

function App() {
  const [cep, setCep] = useState("");
  const [data, setData] = useState(null);
  const [erro, setErro] = useState("");

  const consultar = async () => {
    try {
      const response = await axios.get(
        `http://localhost:8082/address/consulta?cep=${cep}`
      );
      setData(response.data);
      setErro("");
    } catch (error) {
      setData(null);
      setErro("CEP não encontrado 😢");
    }
  };

  return (
    <div className="container">
      <div className="card">
        <h1>Consulta CEP</h1>

        <input
          type="text"
          placeholder="Digite o CEP"
          value={cep}
          onChange={(e) => setCep(e.target.value)}
        />

        <button onClick={consultar}>Buscar</button>

        {erro && <p className="erro">{erro}</p>}

        {data && (
          <>
            <div className="resultado">
              <p><strong>Logradouro:</strong> {data.logradouro}</p>
              <p><strong>Bairro:</strong> {data.bairro}</p>
              <p><strong>Cidade:</strong> {data.localidade}</p>
              <p><strong>Estado:</strong> {data.estado} - {data.uf}</p>
              <p><strong>Região:</strong> {data.regiao}</p>
              <p><strong>DDD:</strong> {data.ddd}</p>
            </div>

            {data.latitude && (
              <iframe
                width="100%"
                height="300"
                style={{ marginTop: "15px", borderRadius: "8px" }}
                loading="lazy"
                allowFullScreen
                src={`https://www.google.com/maps?q=${data.latitude},${data.longitude}&z=15&output=embed`}
              />
            )}
          </>
        )}
      </div>
    </div>
  );
}

export default App;