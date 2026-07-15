# 📅 API de Gestão de Horários

🚧 **Projeto de Estudo** 🚧

API REST desenvolvida com Java e Spring Boot para gerenciamento de agendamentos. O projeto foi criado com o objetivo de praticar arquitetura em camadas, desenvolvimento de APIs REST, validação de dados, tratamento de exceções e boas práticas utilizando Spring Boot.

---

# 🧠 Objetivos de aprendizado

Durante o desenvolvimento deste projeto foram aplicados os seguintes conceitos:

- Arquitetura em camadas (Controller, Service e Repository)
- Desenvolvimento de APIs REST
- DTOs de entrada e saída
- Spring Data JPA
- Hibernate
- Banco de dados H2
- Bean Validation
- Tratamento global de exceções
- Docker
- Maven

---

# 🚀 Tecnologias utilizadas

- Java 21
- Spring Boot
- Spring Data JPA
- Hibernate
- H2 Database
- Maven
- Docker
- Lombok
- Jakarta Bean Validation

---

# ⚙️ Funcionalidades

- ✅ Criar agendamento
- ✅ Buscar agendamentos por dia
- ✅ Atualizar agendamento
- ✅ Excluir agendamento
- ✅ Validação de conflito de horários
- ✅ Validação de dados utilizando Bean Validation
- ✅ Tratamento global de exceções
- ✅ Respostas padronizadas utilizando DTOs

---

# 🏗️ Arquitetura

O projeto foi organizado utilizando arquitetura em camadas.

```
Controller
        ↓
Service
        ↓
Repository
        ↓
Banco de Dados
```

### Controller

Responsável por expor os endpoints da API.

### Service

Contém toda a regra de negócio da aplicação.

### Repository

Responsável exclusivamente pelo acesso aos dados.

---

# 📦 DTOs

A aplicação utiliza dois DTOs.

## AgendamentoDTO

Recebe apenas os dados enviados pelo cliente.

Campos:

- cliente
- serviço
- telefoneCliente
- dataHoraAgendamento

## AgendamentoResponseDTO

Retorna ao cliente os dados do agendamento criado ou atualizado.

Campos:

- id
- cliente
- serviço
- telefoneCliente
- dataHoraAgendamento
- profissional

---

# 🚨 Tratamento de exceções

Foram implementadas exceções personalizadas para regras de negócio.

- HorarioIndisponivelException
- AgendamentoNaoEncontradoException

Também foi implementado um `@ControllerAdvice` para centralizar o tratamento de erros da aplicação.

---

# 📡 Endpoints

## Criar agendamento

```
POST /agendamentos
```

## Buscar agendamentos

```
GET /agendamentos?data=2026-07-20
```

## Atualizar agendamento

```
PUT /agendamentos?cliente=Fernando&dataHoraAgendamento=2026-07-20T14:00:00
```

## Excluir agendamento

```
DELETE /agendamentos?cliente=Fernando&dataHoraAgendamento=2026-07-20T15:00:00
```

---

# ✅ Status HTTP utilizados

| Status | Significado |
|---------|-------------|
| 201 | Agendamento criado |
| 200 | Consulta ou atualização realizada |
| 204 | Agendamento removido |
| 400 | Dados inválidos |
| 404 | Agendamento não encontrado |
| 409 | Horário indisponível |

---

# ▶️ Como executar

## Executando localmente

```bash
./mvnw spring-boot:run
```

A aplicação estará disponível em:

```
http://localhost:8083
```

---

## Executando com Docker

```bash
docker build -t agendador-horarios .
docker run -d -p 8083:8083 agendador-horarios
```

---

# 🗄️ Banco de dados

Banco utilizado durante o desenvolvimento:

**H2 Database**

Console:

```
http://localhost:8083/h2-console
```

Configuração:

```
JDBC URL: jdbc:h2:mem:agendamentos-db

User: sa

Password:
```

---

# 📂 Estrutura do projeto

```
src/main/java/br/com/fernando/gestao_horarios
│
├── controller
├── dto
├── exceptions
├── infrastructure
│   ├── entity
│   └── repository
└── services
```

---

# 📌 Regras de negócio

- Não permite dois agendamentos para o mesmo serviço no mesmo horário.
- O profissional é definido automaticamente pela aplicação.
- Apenas os dados permitidos são atualizados.
- As respostas da API utilizam DTOs.
- O tratamento de erros é centralizado.

---

# 🔧 Próximas melhorias

- [ ] Cadastro de profissionais
- [ ] Escolha automática do profissional disponível
- [ ] Banco PostgreSQL
- [ ] Swagger / OpenAPI
- [ ] Testes unitários
- [ ] Testes de integração
- [ ] Autenticação com Spring Security

---

# 👨‍💻 Autor

**Fernando Bastos**

Projeto desenvolvido para fins de estudo e evolução em Java Backend utilizando Spring Boot.