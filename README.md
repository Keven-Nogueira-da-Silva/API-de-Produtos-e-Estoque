# 🛒 API de Produtos e Estoque

API RESTful desenvolvida em Java com Spring Boot para gerenciamento de produtos e categorias. O sistema permite cadastro, edição, exclusão, busca e controle de estoque com entrada e saída de produtos.

---

## 🚀 Tecnologias Utilizadas

- Java 17+
- Spring Boot
- Spring Data JPA
- Spring Web
- Banco de Dados Relacional (MySQL ou H2)
- Maven
- JPA/Hibernate
- Lombok *(opcional)*

---

## 🔧 Funcionalidades

### 📦 Produtos
- [x] Cadastro de produto
- [x] Edição de produto
- [x] Exclusão de produto
- [x] Consulta de todos os produtos
- [x] Filtro por nome (`name`)
- [x] Filtro por categoria (`categoria`)
- [x] Atualização de estoque (entrada/saída)

### 🗂️ Categorias
- [x] Cadastro de categoria
- [x] Consulta de categorias
- [x] Associação de produtos a uma categoria

---

## 🔗 Relacionamentos

- **Produto ↔ Categoria**: `ManyToOne`
  - Um produto pertence a uma única categoria
  - Uma categoria pode conter vários produtos

---

## 📁 Estrutura do Projeto

```
API_de_Produtos_e_Estoque
├── model
│   ├── Produto.java
│   └── Categoria.java
├── repository
│   ├── PrRepository.java
│   └── CategoriaRepository.java
├── controller
│   ├── ProdutoController.java
│   └── CategoriaController.java
├── service
│   ├── ProdutoService.java (opcional)
│   └── CategoriaService.java (opcional)
└── application.properties
```

---

## 🧪 Exemplos de Requisições

### ✅ Criar Categoria
`POST /categorias`
```json
{
  "name": "Informática"
}
```

### ✅ Criar Produto
`POST /produtos`
```json
{
  "name": "Notebook",
  "descricao": "Notebook Dell i7",
  "quantidade": 20,
  "categoria": {
    "id": 1
  }
}
```

### 🔍 Buscar Produtos por Nome
`GET /produtos/search?name=note`

### 🔍 Buscar Produtos por Categoria
`GET /produtos/categoria/1`

---

## ⚙️ Configuração

### application.properties (Exemplo com H2)
```properties
spring.datasource.url=jdbc:h2:mem:estoque
spring.datasource.driverClassName=org.h2.Driver
spring.datasource.username=sa
spring.datasource.password=
spring.jpa.database-platform=org.hibernate.dialect.H2Dialect
spring.jpa.hibernate.ddl-auto=update
spring.h2.console.enabled=true
```

---

## 👨‍💻 Autor

Desenvolvido por **Keven Nogueira da Silva**  
[🔗 LinkedIn](https://www.linkedin.com/in/keven-nogueira-da-silva-44237b361/)  

---

## 📌 Observações
- Projeto ideal para portfólio e entrevistas técnicas.
- Focado em boas práticas REST, relacionamento entre entidades e uso profissional de Spring Boot.

