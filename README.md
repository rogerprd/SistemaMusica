# 🎵 MusicDev — Sistema de Cadastro de Músicas

Sistema web para cadastro e gerenciamento de músicas, desenvolvido com Spring Boot, Thymeleaf e PostgreSQL, containerizado com Docker.

---

## 👥 Integrantes

| Nome | Matrícula |
|---|---|
| Natan de Oliveira Carvalho dos Santos | 1250215786 |
| Giulia de Medeiros | 1250207854 |
| Lucas do Paço Nogueira | 1250213497 |
| Michael de Castro do Nascimento | 1250215558 |
| Roger Prado do Nascimento | 1250214531 |

---

## 🛠️ Tecnologias utilizadas

- **Java 21**
- **Spring Boot 4.0.6**
- **Thymeleaf** — integração Java com HTML
- **JPA / JpaRepository** — acesso ao banco de dados
- **PostgreSQL** — banco de dados relacional
- **Docker** — containerização da aplicação
- **Bootstrap 5** — estilização da interface
- **jQuery** — interatividade do frontend

---

## ✅ Funcionalidades

- Listagem de músicas em cards
- Cadastro de nova música via modal
- Edição de música existente
- Exclusão com confirmação personalizada
- Busca em tempo real por nome ou artista
- Mensagens de feedback animadas
- Interface responsiva com tema dark UVA

---

## 🐳 Pré-requisitos

- **Docker Desktop** instalado e rodando
- **Java 21** instalado
- **Maven** (ou Eclipse com Spring Tools para gerar o `.jar`)

---

## ▶️ Como executar

### 1. Clone o repositório
```bash
git clone https://github.com/MichaelCN94/SistemaMusica.git
cd SistemaMusica
```

### 2. Gere o `.jar` do projeto
No Eclipse:
- Botão direito no projeto → Run As → Maven Build...
- Goals: `package -DskipTests`
- Clique em Run

Ou pelo terminal:
```bash
./mvnw package -DskipTests
```

### 3. Execute os comandos Docker abaixo

### 4. Acesse no navegador
```
http://localhost:8080/musicas
```

---

## 🐳 Comandos Docker

### Criar a rede Docker
```bash
docker network create musicdev-network
```

### Subir o container do PostgreSQL
```bash
docker run --name postgres-musicdev --network musicdev-network -e POSTGRES_DB=backend -e POSTGRES_USER=postgres -e POSTGRES_PASSWORD=postgres -p 5432:5432 -d postgres
```

### Gerar a imagem do Spring Boot
```bash
docker build -t musicdev-app .
```

### Subir o container do Spring Boot
```bash
docker run --name musicdev-app --network musicdev-network -p 8080:8080 -d musicdev-app
```

### Verificar os logs
```bash
docker logs musicdev-app
```

---

## 🔄 Como reiniciar após alterações no código

```bash
docker stop musicdev-app
docker rm musicdev-app
docker build -t musicdev-app .
docker run --name musicdev-app --network musicdev-network -p 8080:8080 -d musicdev-app
```

### Iniciar os containers já existentes
```bash
docker start postgres-musicdev
docker start musicdev-app
```

---

## 🗂️ Estrutura dos containers

```
Docker
├── musicdev-network (rede)
│   ├── postgres-musicdev (PostgreSQL — porta 5432)
│   └── musicdev-app (Spring Boot — porta 8080)
```

---

## 📁 Estrutura do projeto

```
SistemaMusica/
├── src/
│   └── main/
│       ├── java/com/example/demo/
│       │   ├── Musica.java
│       │   ├── MusicaDAO.java
│       │   ├── MusicaWebController.java
│       │   └── SistemaMusicaApplication.java
│       └── resources/
│           ├── templates/
│           │   ├── lista_musica.html
│           │   └── cad_musica.html
│           └── application.properties
├── Dockerfile
└── pom.xml
```
