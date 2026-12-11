# PetSys: API REST para petshop

API para gerenciar donos, pets e serviços de um petshop, construída com **Java 21** e **Spring Boot**, organizada em camadas e documentada com Swagger.

## Funcionalidades

- Cadastro e listagem de **donos**
- Cadastro, listagem e exclusão de **pets**, com filtros por categoria, nome e id
- Registro de **serviços** prestados a cada pet (descrição, preço e data)
- Relacionamentos JPA: um dono tem vários pets e um pet tem vários serviços
- Categorias de pet com enum (`CACHORRO`, `GATO`, `COELHO`, `HAMSTER`, `REPTIL`)
- DTOs de entrada e saída separados das entidades

## Tecnologias

![Java](https://img.shields.io/badge/Java-21-orange?style=flat&logo=openjdk&logoColor=white)
![Spring Boot](https://img.shields.io/badge/Spring_Boot-4.0-6DB33F?style=flat&logo=springboot&logoColor=white)
![H2](https://img.shields.io/badge/H2-Database-1F6FEB?style=flat)
![Swagger](https://img.shields.io/badge/Swagger-OpenAPI-85EA2D?style=flat&logo=swagger&logoColor=black)

Spring Web, Spring Data JPA, banco H2 em memória, Lombok e SpringDoc OpenAPI.

## Endpoints

| Método | Rota | Descrição |
| --- | --- | --- |
| `POST` | `/api/dono` | Cadastra um dono |
| `GET` | `/api/dono` | Lista os donos |
| `POST` | `/api/pets` | Cadastra um pet |
| `GET` | `/api/pets?categoria=&nome=&id=` | Lista os pets, com filtros opcionais |
| `DELETE` | `/api/pets/{id}` | Remove um pet |
| `POST` | `/api/servicos` | Registra um serviço |
| `GET` | `/api/servicos` | Lista os serviços |

## Estrutura

```
src/main/java/com/Petsys/
├── config/       # configuração do Swagger
├── controller/   # endpoints REST
├── dto/          # objetos de requisição e resposta
├── model/        # entidades JPA
├── repository/   # acesso a dados
└── service/      # regras de negócio
```

## Como rodar

**Pré-requisito:** Java 21. O banco H2 roda em memória, então não precisa instalar nada além disso.

```bash
./mvnw spring-boot:run
```

Com a aplicação rodando, a documentação interativa fica em `http://localhost:8080/swagger-ui.html`.

## Autor

Fabricio Conceição Silva · [LinkedIn](https://www.linkedin.com/in/fabricio-concei%C3%A7%C3%A3o-silva-3831292b8) · [GitHub](https://github.com/Fabiz2)
