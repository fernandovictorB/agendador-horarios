# 📅 API de Gestão de Horários

🚧 **Projeto de Estudo** 🚧

Este projeto foi desenvolvido com o objetivo de praticar conceitos de desenvolvimento backend utilizando Java e Spring Boot, incluindo criação de APIs REST, persistência de dados e containerização com Docker.

---

## 🧠 Objetivo

Aplicar na prática:

* Criação de APIs REST com Spring Boot
* Uso de JPA / Hibernate
* Banco de dados em memória (H2)
* Regras de negócio (controle de agendamentos)
* Dockerização de aplicações Java

---

## 🚀 Tecnologias utilizadas

* Java 21
* Spring Boot
* Spring Data JPA
* H2 Database
* Maven
* Docker

---

## ⚙️ Funcionalidades

* ✅ Criar agendamento
* ✅ Listar agendamentos por dia
* ✅ Atualizar agendamento
* ✅ Deletar agendamento
* ✅ Validação de conflito de horários

---

## ▶️ Como executar o projeto

### 🔹 Rodando localmente

```bash
mvn spring-boot:run
```

---

### 🔹 Rodando com Docker

```bash
docker build -t agendador-horarios .
docker run -d -p 8081:8080 agendador-horarios
```

A aplicação estará disponível em:

```
http://localhost:8081
```

---

## 📡 Endpoints

### ➕ Criar agendamento

```
POST /agendamentos
```

### 📅 Buscar por data

```
GET /agendamentos?data=2026-04-17
```

### ❌ Deletar agendamento

```
DELETE /agendamentos?cliente=Joao&dataHoraAgendamento=2026-04-17T10:00:00
```

### ✏️ Atualizar agendamento

```
PUT /agendamentos?cliente=Joao&dataHoraAgendamento=2026-04-17T10:00:00
```

---

## 🗄️ Banco de dados (H2)

Acesse o console:

```
http://localhost:8081/h2-console
```

Configuração:

* JDBC URL: `jdbc:h2:mem:agendamentos-db`
* User: `sa`
* Password: (vazio)

---

## 📂 Estrutura do projeto

```
src/main/java/br/com/fernando/gestao_horarios
├── controller
├── services
├── repository
└── infrastructure/entity
```

---

## 📌 Regras de negócio

* Não permite agendamentos duplicados no mesmo horário
* Busca de agendamentos por dia completo
* Atualização baseada em cliente + data/hora

---

## 🔧 Melhorias futuras

* [ ] Implementar DTOs
* [ ] Tratamento global de exceções
* [ ] Validações com Bean Validation
* [ ] Documentação com Swagger/OpenAPI
* [ ] Banco de dados persistente (PostgreSQL)
* [ ] Testes automatizados

---

## 👨‍💻 Autor

Desenvolvido por Fernando
Projeto Acadêmico 
