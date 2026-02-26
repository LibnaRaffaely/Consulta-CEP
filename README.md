# 📌 Consulta CEP API

Esta API foi desenvolvida como um estudo de integração com API externa.  
O projeto consiste em uma API REST construída com Spring Boot que realiza a busca de endereços a partir de um CEP informado.

---

## 🎬 Demonstração

[![Assista ao vídeo](https://img.youtube.com/vi/cqRCl9C2w28/0.jpg)](https://www.youtube.com/watch?v=cqRCl9C2w28)

---

## 🚀 Tecnologias Utilizadas

- Java 17+
- Spring Boot
- Spring Web
- Maven
- Docker
- API ViaCEP (integração externa)
- Postman (testes)

---

## 🔗 API Externa Integrada

Esta aplicação consome dados de API's públicas:

- **ViaCEP**  
  https://viacep.com.br/
- **Openstreetmap**  
  https://www.openstreetmap.org/
  

A API externa é responsável por fornecer os dados do endereço com base no CEP informado.

---

## 📥 Como Executar o Projeto

### 🔹 Pré-requisitos

- Java 17 ou superior
- Maven
- Docker (opcional)

---

### 🔹 Executando localmente

Clone o repositório:

```bash
git clone https://github.com/LibnaRaffaely/Consulta-CEP.git
```

Entre na pasta do projeto:
```bash
cd Consulta-CEP
```


Execute com Maven:
```bash
mvn spring-boot:run
```

A aplicação iniciará em:
```bash
http://localhost:8082
```

---

## Endpoint Disponível


```bash
GET /address/consulta?cep=74000000
```

### Exemplo de requisição por navegador: 
  http://localhost:8082/address/consulta?cep=38408186

### Exemplo de Resposta:
```
{
    "bairro": "Santa Mônica",
    "cep": "38408-186",
    "complemento": "até 1690/1691",
    "ddd": 34,
    "estado": "Minas Gerais",
    "ibge": 3170206,
    "latitude": "-18.9318850",
    "localidade": "Uberlândia",
    "logradouro": "Avenida Francisco Ribeiro",
    "longitude": "-48.2261111",
    "regiao": "Sudeste",
    "siafi": 5403,
    "uf": "MG"
}
```

