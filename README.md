# Gerenciamento de Tickets

Sistema simples de gerenciamento de chamados técnicos desenvolvido como
desafio prático Full Stack.

O projeto simula um sistema interno corporativo para gestão de tickets.

---

## 🧩 Tecnologias Utilizadas

### Back-end

- Java 17
- Spring Boot
- Spring Data JPA
- H2 Database (in-memory)
- JUnit 5
- Mockito

### Front-end

- HTML5
- CSS3
- JavaScript (ES6)
- Fetch API

---

## 🚀 Como Executar o Projeto

### 🔹 Back-end

1.  Clone o repositório:

```bash
git clone https://github.com/soalm/TicketsManager.git
```

2.  Acesse a pasta do projeto:

```bash
cd ticketapi
```

3.  Execute utilizando o Maven Wrapper:

No Windows:

```bash
mvnw.cmd clean spring-boot:run
```

No Mac/Linux:

```bash
./mvnw clean spring-boot:run
```

A aplicação estará disponível em:

http://localhost:8080

Console H2:

http://localhost:8080/h2-console

---

### 🔹 Front-end

1.  Acesse a pasta `frontend`
2.  Abra o arquivo `index.html` no navegador

Opcionalmente, utilize um servidor simples:

```bash
npx serve
```

---

## 📌 Funcionalidades Implementadas

### Back-end

- Criar ticket
- Listar tickets
- Atualizar status
- Excluir ticket
- Validação com DTO
- Tratamento global de exceções
- Testes unitários na camada de serviço

### Front-end

- Listagem dinâmica de tickets
- Criação de novo ticket
- Atualização de status
- Exclusão de ticket
- Feedback visual (toast)

---

## 🧠 Observações Técnicas

- Estrutura organizada em camadas (Controller, Service, Repository)
- Uso de DTO para evitar exposição direta da entidade
- Tratamento centralizado de exceções
- Testes unitários utilizando Mockito
