# Product Management API

API REST desenvolvida em Java e Spring Boot para gerenciamento de produtos, clientes e vendas, com autenticação e autorização de usuários.

O projeto está sendo desenvolvido com base em um cenário real de vendas de cosméticos de diferentes marcas e categorias. A aplicação tem como objetivo centralizar informações que atualmente são controladas manualmente, como produtos, estoque, vendas, clientes, pagamentos e valores a receber.

> **Status:** Em desenvolvimento 🚧  
> A aplicação está sendo construída e evoluída gradualmente conforme os requisitos e regras de negócio são definidos.

---

## 🎯 Objetivo

O projeto surgiu a partir de uma necessidade real de organizar o processo de vendas de cosméticos.

Entre os principais problemas que a aplicação pretende solucionar estão:

- dificuldade para controlar o estoque;
- falta de histórico organizado das vendas;
- dificuldade para acompanhar clientes e suas compras;
- dificuldade para controlar vendas parceladas;
- dificuldade para identificar valores pendentes;
- acompanhamento de pagamentos e parcelas;
- análise de produtos com maior ou menor saída;
- controle de custos, lucros e perdas.

A proposta é transformar esses processos manuais em uma aplicação centralizada, mantendo os dados organizados e facilitando a tomada de decisões.

---

## 🚀 Funcionalidades

### 🔐 Autenticação e autorização

- Cadastro de usuários (restrito a usuários com perfil `ADMIN`; o perfil `OWNER` não pode ser atribuído pelo cadastro);
- Login;
- Geração de access token;
- Refresh token;
- Autenticação baseada em JWT;
- Senhas protegidas com BCrypt;
- Controle de acesso baseado em roles;
- Hierarquia de permissões entre usuários;
- Criação automática do primeiro usuário `OWNER` por variáveis de ambiente.

### 👥 Clientes

- Cadastro de clientes;
- Consulta de clientes;
- Atualização de clientes;
- Exclusão de clientes;
- Validação de CPF;
- Validação de telefone;
- Validação de dados duplicados;
- Proteção contra exclusão de clientes vinculados a vendas.

### 📦 Produtos

Já estão implementados:

- cadastro, consulta, atualização e exclusão de produtos;
- marca e categoria (categorias: perfume, creme, sabonete, batom e kit);
- preço de venda;
- controle de estoque no próprio produto;
- entrada de estoque (com limite por entrada);
- validação de preço (maior que zero) e de estoque (não negativo);
- proteção contra exclusão de produtos que já fazem parte de vendas.

Ainda estão previstos:

- marca como entidade própria;
- custo;
- histórico de movimentações de estoque;
- registro de perdas;
- histórico de alterações.

### 🛒 Vendas

Já estão implementados:

- criação de vendas, com ou sem cliente cadastrado;
- associação de produtos à venda, com quantidade e preço unitário;
- preço unitário opcional (quando não informado, usa o preço do produto) preservado no histórico da venda;
- cálculo do valor total e do valor da parcela (arredondamento `HALF_EVEN`, 2 casas decimais);
- baixa automática do estoque ao vender e validação de estoque disponível;
- cancelamento, com devolução dos produtos ao estoque;
- alteração da data da venda;
- consulta de vendas (geral, por id e por período).

> Temporariamente, toda venda criada recebe o status `PAID`. Os demais status serão habilitados com o módulo de pagamentos.

Ainda estão previstos:

- acompanhamento de custos e lucro;
- descontos;
- histórico auditável das operações.

### 💳 Pagamentos

O domínio de pagamentos e parcelamentos ainda está em fase de definição. Atualmente existe apenas o cálculo do valor da parcela dentro da venda.

Entre as necessidades identificadas estão:

- vendas à vista;
- vendas parceladas;
- controle de parcelas;
- pagamentos parciais;
- datas de vencimento;
- pagamentos pendentes;
- pagamentos atrasados;
- histórico de pagamentos;
- valores a receber.

### 📊 Relatórios

Também estão previstos relatórios para apoiar a análise das vendas, como:

- produtos mais vendidos;
- produtos menos vendidos;
- vendas por período;
- lucro;
- perdas;
- valores a receber;
- clientes inadimplentes.

> As funcionalidades descritas como "previstas" ainda não devem ser consideradas implementadas.

---

## 🛠️ Tecnologias

| Tecnologia | Utilização |
|---|---|
| Java 21 | Linguagem principal |
| Spring Boot | Desenvolvimento da aplicação |
| Spring Data JPA | Persistência de dados |
| Hibernate | ORM |
| PostgreSQL | Banco de dados principal |
| H2 | Banco utilizado nos testes |
| Spring Security | Autenticação e autorização |
| JWT | Autenticação baseada em tokens |
| BCrypt | Hash de senhas |
| MapStruct | Mapeamento entre DTOs e entidades |
| Maven | Gerenciamento de dependências e build |
| JUnit 5 | Testes automatizados |
| Mockito | Testes unitários e mocks |
| Spring Security Test | Testes de endpoints protegidos |
| SpringDoc OpenAPI | Documentação da API |

---

## 🏗️ Arquitetura

O projeto utiliza uma organização em camadas, separando responsabilidades entre diferentes componentes da aplicação.

```text
src/main/java/com/alessandromelo/
├── config/
├── controller/
├── dto/
├── entity/
├── enums/
├── exception/
├── exceptionhandler/
├── mapper/
├── repository/
├── security/
└── service/
```

De forma geral:

```text
Controller
    ↓
Service
    ↓
Repository
    ↓
Database
```

Os DTOs, mappers, entidades, exceções e componentes de segurança complementam essa estrutura.

As regras de negócio (valores, limites, estoque) ficam na camada de serviço, enquanto a obrigatoriedade de campos é validada nos DTOs.

---

## 🗄️ Modelagem de Dados

A modelagem foi desenvolvida em diferentes níveis, partindo da representação conceitual do domínio até sua representação lógica.

### Modelo Conceitual

Representa as principais entidades do domínio e seus relacionamentos.
<img width="1647" height="380" alt="Modelo Conceitual" src="https://github.com/user-attachments/assets/51d45a9d-4af3-4ec1-8711-09bb9ff2de85" />


### Modelo Lógico

Representa a estrutura lógica atual do banco de dados, incluindo atributos, chaves e relacionamentos.
<img width="1111" height="375" alt="Modelo Lógico" src="https://github.com/user-attachments/assets/b693c051-8ce8-4d9f-a133-f5563d5e23f4" />

> **Nota sobre a modelagem:** os modelos apresentados representam o estado atual do projeto e não devem ser considerados definitivos. Conforme novos requisitos e regras de negócio forem identificados, a estrutura do banco poderá evoluir. Sempre que houver uma alteração relevante na modelagem, os diagramas serão atualizados.

---

## 🧩 Domínio atual

Atualmente, o domínio possui os seguintes conceitos principais:

### Customer

Representa o cliente que realiza compras.

Possui atualmente informações como:

- `id`
- `name`
- `phone_number`
- `cpf`

Um cliente pode possuir várias vendas.

### Product

Representa um produto comercializado.

Possui atualmente:

- `id`
- `name`
- `brand`
- `product_category`
- `price`
- `stock`

O domínio de produtos ainda será expandido conforme os requisitos de custos, marcas e histórico de estoque forem definidos.

### Sale

Representa uma venda realizada, com ou sem cliente cadastrado.

Possui atualmente conceitos relacionados a:

- status;
- valor total;
- quantidade de parcelas;
- valor da parcela;
- data da venda;
- cliente (opcional).

### Sale_Product

Representa os produtos pertencentes a uma venda.

Possui:

- quantidade;
- preço unitário (o preço realmente cobrado na venda);
- venda;
- produto.

Essa entidade permite representar a relação entre vendas e produtos e armazenar informações específicas de cada item vendido.

---

## 🔌 Endpoints

| Recurso | Método e rota | Descrição |
|---|---|---|
| Auth | `POST /auth/login` | Autentica e devolve os tokens |
| Auth | `POST /auth/refresh` | Gera novo access token |
| Auth | `POST /auth/register` | Cadastra usuário (exige `ADMIN`; não aceita o perfil `OWNER`) |
| Clientes | `GET/POST /customers`, `GET/PUT/DELETE /customers/{id}` | CRUD de clientes |
| Produtos | `GET /products`, `GET /products/{id}` | Consulta |
| Produtos | `POST /products` | Cadastro |
| Produtos | `PUT /products/{id}` | Atualização |
| Produtos | `PATCH /products/{id}/stock` | Entrada de estoque |
| Produtos | `DELETE /products/{id}` | Exclusão |
| Vendas | `GET /sales`, `GET /sales/{id}` | Consulta |
| Vendas | `GET /sales/sale-date?start=AAAA-MM-DD&end=AAAA-MM-DD` | Consulta por período |
| Vendas | `POST /sales` | Criação |
| Vendas | `PATCH /sales/{id}/sale-date` | Alteração da data |
| Vendas | `PATCH /sales/{id}/cancel` | Cancelamento |

Com exceção de `login` e `refresh`, todas as rotas exigem autenticação com perfil `ADMIN`.

### Tratamento de erros

As falhas são devolvidas em um formato padronizado (`status`, `message`, `path` e `timestamp`):

| Status | Situação |
|---|---|
| 401 | Token ou credencial inválidos |
| 404 | Recurso não encontrado |
| 409 | Conflito: dado duplicado, recurso em uso ou venda já cancelada |
| 422 | Regra de negócio violada ou requisição inválida (campos, parâmetros ou corpo) |

---

## 🔒 Segurança

A API utiliza Spring Security para controle de autenticação e autorização.

A autenticação utiliza JWT e as senhas dos usuários são armazenadas utilizando BCrypt.

O projeto também possui diferentes níveis de acesso por meio de roles:

```text
OWNER
  ↓
ADMIN
  ↓
USER
```

A autorização é aplicada de acordo com as permissões definidas para cada nível de usuário. O cadastro de novos usuários exige perfil `ADMIN` e não permite criar usuários `OWNER`.

Credenciais e chaves (senha do banco e chave de assinatura do JWT) não ficam no código: são lidas de variáveis de ambiente ou de um arquivo local ignorado pelo Git.

---

## 🧪 Testes

O projeto utiliza JUnit 5 e Mockito para testes automatizados.

Também são utilizados testes de integração para validar o comportamento de componentes da aplicação em conjunto.

Entre os componentes que já possuem testes estão:

- serviços (clientes, produtos e vendas);
- controllers (clientes);
- repositories (clientes);
- autenticação;
- JWT;
- filtros de segurança.

Os testes de integração dos controllers de produtos, vendas e autenticação ainda estão em desenvolvimento.

O objetivo dos testes é validar o comportamento da aplicação e suas regras, e não apenas atingir uma determinada porcentagem de cobertura.

Para executar os testes:

```bash
mvn test
```

---

## ⚙️ Como executar

### Pré-requisitos

Antes de executar o projeto, é necessário ter instalado:

- Java 21;
- Maven;
- PostgreSQL.

### Banco de dados

Crie um banco PostgreSQL para a aplicação.

A aplicação lê as configurações sensíveis das seguintes chaves:

| Chave | Descrição |
|---|---|
| `POSTGRES_URL` | URL JDBC do banco (por exemplo, `jdbc:postgresql://localhost:5432/<nome_do_banco>`) |
| `POSTGRES_USERNAME` | Usuário do banco |
| `POSTGRES_PASSWORD` | Senha do banco |
| `SECRET_KEY` | Chave usada para assinar os tokens JWT |
| `OWNER_EMAIL` | E-mail do primeiro usuário (`OWNER`), criado na subida |
| `OWNER_PASSWORD` | Senha do primeiro usuário (`OWNER`) |

Há duas formas de fornecê-las:

1. **Variáveis de ambiente** com esses mesmos nomes; ou
2. Um arquivo `src/main/resources/application-local.properties` (já ignorado pelo Git) com essas chaves, executando a aplicação com o profile `local`.

**Não versione credenciais, senhas ou secrets reais no repositório.** Em produção, utilize valores diferentes dos usados em desenvolvimento.

### Executando a aplicação

Clone o repositório e entre na pasta do projeto:

```bash
git clone git@github.com:alessandromelo22/product-management.git
cd product-management
```

Execute a aplicação com Maven:

```bash
mvn spring-boot:run
```

Para usar o arquivo `application-local.properties`:

```bash
mvn spring-boot:run -Dspring-boot.run.profiles=local
```

> A URL do repositório e demais configurações de ambiente devem ser ajustadas conforme o ambiente utilizado.

### Primeiro acesso

O cadastro de usuários exige um usuário já autenticado. Para que exista o primeiro, a aplicação cria na inicialização um usuário com perfil `OWNER`, usando `OWNER_EMAIL` e `OWNER_PASSWORD`, caso ainda não exista nenhum usuário com esse perfil. O perfil `OWNER` só é criado dessa forma: o cadastro (`POST /auth/register`) aceita apenas `ADMIN` e `USER`. Em seguida, faça login em `POST /auth/login` e utilize o token retornado nas demais requisições.

> Se as variáveis `OWNER_EMAIL` e `OWNER_PASSWORD` não estiverem definidas, a aplicação não inicia. Se estiverem definidas, mas em branco, o usuário não é criado e um aviso é registrado no log.

---

## 📖 Documentação da API

A API utiliza SpringDoc OpenAPI para documentação.

Por segurança, a documentação vem **desabilitada por padrão** e só é habilitada no ambiente de desenvolvimento (profile `local`, com `springdoc.api-docs.enabled=true` e `springdoc.swagger-ui.enabled=true`). Em produção, ela deve permanecer desligada.

Nesta fase a interface é utilizada apenas para consulta da documentação; as chamadas autenticadas podem ser feitas com ferramentas como Postman ou Insomnia.

---

## 📌 Status do desenvolvimento

| Área | Status |
|---|---|
| Autenticação | ✅ Implementada |
| Autorização | ✅ Implementada |
| Gerenciamento de clientes | ✅ Implementado |
| Gerenciamento de produtos | ✅ Implementado (evolução prevista) |
| Estoque | 🚧 Em desenvolvimento (saldo, entrada e baixa por venda) |
| Vendas | 🚧 Em desenvolvimento |
| Testes de integração | 🚧 Em desenvolvimento |
| Pagamentos | 📋 Em definição |
| Parcelamentos | 📋 Em definição |
| Relatórios | 📋 Planejado |
| Deploy/produção | 📋 Planejado |

---

## 🗺️ Próximos passos

O desenvolvimento seguirá de forma incremental, priorizando a definição das regras de negócio antes da implementação.

Próximas áreas de evolução:

1. Testes de integração de produtos, vendas e autenticação;
2. Preparação para ambiente de produção (configuração por variáveis de ambiente e deploy);
3. Modelagem de pagamentos e parcelamentos;
4. Controle de valores a receber;
5. Evolução do estoque (histórico de movimentações, perdas e custo);
6. Relatórios;
7. Revisão e evolução da modelagem.

---

## 📚 Objetivo de aprendizado

Além de resolver um problema real, este projeto também faz parte do meu processo de desenvolvimento como desenvolvedor Backend Java.

Durante sua construção, estou buscando aplicar e aprofundar conhecimentos em:

- Java;
- Spring e Spring Boot;
- APIs REST;
- modelagem de dados;
- SQL e PostgreSQL;
- JPA e Hibernate;
- segurança de APIs;
- testes automatizados;
- tratamento de exceções;
- arquitetura em camadas;
- Git e GitHub;
- documentação de software;
- análise de requisitos;
- regras de negócio.

A aplicação está sendo desenvolvida de forma incremental, buscando compreender as decisões técnicas e de negócio por trás de cada funcionalidade.

---

## 📄 Licença

Este projeto está em desenvolvimento para fins de estudo e aplicação prática. A definição da licença será realizada posteriormente.
