# 🛸 API REST de Naves Espaciais

## 📋 Descrição
API REST desenvolvida em Spring Boot para gerenciar um catálogo de naves espaciais.

## 🛠️ Tecnologias Utilizadas
- Java 21
- Spring Boot 4.0.0-RC1
- Maven
- Jackson (manipulação de JSON)

## 📦 Estrutura do Projeto
```
src/
├── main/
│   ├── java/br/com/fecaf/
│   │   ├── controller/
│   │   │   └── NaveEspacialController.java
│   │   └── model/
│   │       └── NaveEspacial.java
│   └── resources/
│       └── data/
│           └── naves.json
```

## 🎯 Atributos da Nave Espacial
- `id` (Long)
- `nome` (String)
- `tipo` (String)
- `fabricante` (String)
- `anoLancamento` (Integer)
- `capacidadePassageiros` (Integer)
- `velocidadeMaxima` (Double) - em km/s
- `combustivel` (String)
- `missao` (String)
- `status` (String)
- `custoOperacional` (Double) - em milhões de dólares

## 🚀 Como Executar
1. Clone o repositório
2. Importe o projeto no IntelliJ IDEA
3. Execute a classe `App.java`
4. A API estará disponível em `http://localhost:8080`

## 📡 Endpoints Disponíveis

### Listar todas as naves
```
GET /api/v1/naves
```

### Buscar nave por ID
```
GET /api/v1/naves/{id}
```

### Criar nova nave
```
POST /api/v1/naves
Content-Type: application/json

{
  "nome": "Discovery One",
  "tipo": "Exploração",
  "fabricante": "HAL Corporation",
  "anoLancamento": 2001,
  "capacidadePassageiros": 5,
  "velocidadeMaxima": 8.5,
  "combustivel": "Nuclear",
  "missao": "Missão Júpiter",
  "status": "Ativa",
  "custoOperacional": 1000.0
}
```

### Atualizar nave
```
PUT /api/v1/naves/{id}
Content-Type: application/json

{
  "nome": "Millennium Falcon",
  "tipo": "Cargueiro Corelliano",
  ...
}
```

### Deletar nave
```
DELETE /api/v1/naves/{id}
```

## ✅ Testes Realizados
- ✅ GET - Listar todas as naves (10 naves carregadas)
- ✅ GET - Buscar por ID
- ✅ POST - Criar nova nave
- ✅ PUT - Atualizar nave existente
- ✅ DELETE - Deletar nave

## 🛸 Naves Cadastradas
- Millennium Falcon (Star Wars)
- USS Enterprise NCC-1701-D (Star Trek)
- Apollo 11 (NASA)
- SpaceX Starship
- Vostok 1 (União Soviética)
- Serenity (Firefly)
- X-Wing T-65B (Star Wars)
- ISS - Estação Espacial Internacional
- Soyuz MS-25
- Daedalus (Projeto Hipotético)

## 👨‍💻 Autor
Helena

## 📅 Data de Entrega
Novembro 2025