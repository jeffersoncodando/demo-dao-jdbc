# Demo DAO JDBC

Projeto de estudo desenvolvido durante o módulo de **Acesso a Banco de Dados com JDBC**, do Curso de Java Completo (Prof. Nélio Alves - Udemy).

## 🎯 Objetivo

Implementar manualmente o padrão de projeto **DAO (Data Access Object)** utilizando **JDBC**, aplicando conceitos de Programação Orientada a Objetos como interfaces, encapsulamento e associação entre entidades.

## 🛠️ Tecnologias

- Java
- JDBC (Java Database Connectivity)
- MySQL
- IntelliJ IDEA

## 📂 Estrutura do projeto

- `entities` — classes de domínio (`Department`, `Seller`)
- `dao` — interfaces que definem os contratos de acesso a dados (`DepartmentDao`, `SellerDao`) e a `DaoFactory`, responsável por instanciar as implementações concretas
- `dao/impl` — implementações concretas usando JDBC (`DepartmentDaoJDBC`, `SellerDaoJDBC`)
- `db` — classe utilitária de conexão com o banco (`DB`) e exceções customizadas (`DbException`, `DbIntegrityException`)

## ✅ Funcionalidades implementadas

- Conexão com banco de dados MySQL via JDBC
- CRUD (Create, Read, Update, Delete) para as entidades `Department` e `Seller`
- Tratamento de exceções customizadas (ex: violação de integridade referencial ao tentar excluir um departamento vinculado a vendedores)
- Uso de `PreparedStatement` para evitar SQL Injection e melhorar performance
- Padrão **Factory** (`DaoFactory`), responsável por centralizar a criação dos objetos DAO — quem usa `DepartmentDao` ou `SellerDao` não precisa conhecer diretamente as classes `DepartmentDaoJDBC`/`SellerDaoJDBC`

## ▶️ Como rodar o projeto

1. Clone o repositório:
   ```bash
   git clone https://github.com/jeffersoncodando/demo-dao-jdbc.git
   ```

2. Crie um banco de dados MySQL local (ajuste o nome conforme preferir).

3. Copie o arquivo de exemplo e preencha com suas credenciais:
   ```bash
   cp db.properties.example db.properties
   ```
   Edite o `db.properties` com seu usuário, senha e URL de conexão:
   ```properties
   user=SEU_USUARIO
   password=SUA_SENHA
   dburl=jdbc:mysql://localhost:3306/seubanco?allowPublicKeyRetrieval=true&useSSL=false
   useSSL=false
   ```

4. Execute a classe `Program` (ou `Program2`, conforme o teste que quiser rodar) pela sua IDE.

> ⚠️ O arquivo `db.properties` está no `.gitignore` e não deve ser commitado, pois contém credenciais de acesso ao banco.

## 📚 O que eu aprendi

Esse foi meu primeiro contato prático com o padrão DAO implementado manualmente. Aprendi a:

- Diferenciar a responsabilidade de cada camada (entidade, interface DAO, implementação, factory)
- Escrever queries SQL diretamente no código com `PreparedStatement`
- Tratar exceções específicas do domínio, em vez de deixar exceções genéricas do JDBC vazarem para quem usa o DAO
- A importância de nunca versionar arquivos com credenciais de banco (aprendido "na prática" 😅)

## 👤 Autor

**Jefferson Fernando**
[LinkedIn](https://www.linkedin.com/in/jefferson-fernando-a16941142/) · [GitHub](https://github.com/jeffersoncodando)