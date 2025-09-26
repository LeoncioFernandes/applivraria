# Projeto APP Livraria

Este projeto é fruto do módulo Backend II da Pós-graduação em Desenvolvimento FullStack do Centro Universitário de João Pessoa - UNIPÊ que consiste na criação de uma API Rest utilizando Java Spring Boot.

## Dependências:

- JAVA 21
- Spring Web
- Spring Boot Dev Tools
- Lombok
- Spring Data JPA
- MySQL Driver
- Validation
- OpenFeign

## Funcionalidades

Temos as seguintes entidades: **Livro**, **Autor** e **Exemplar de Livro**

- **CRUD de Livro**
  - GET todos Livros
  - GET Livro por ID
  - GET Livro que contenha Título
  - POST Livro
  - PUT Livro por ID
  - DELETE Livro por ID

- **CRUD de Autor**
  - GET todos Autores
  - GET Autor por ID
  - GET Autor que contenha Nome
  - POST Autor
  - PUT Autor por ID
  - DELETE Autor por ID

- **CRUD de Exemplar de Livro**
  - GET todos Exemplares
  - GET Exemplar por ID
  - GET Autor que contenha Título
  - GET Total Exemplares por ID e Status
  - POST Exemplar
  - PUT Exemplar por ID
  - DELETE Exemplar por ID

## EndPoints

### AUTORES

- ***GET***
  - **/autores** -> *Lista todos os Autores*;
  - **/autores/{id}** -> *Lista o Autor pelo ID*;
  - **/autores/by-nome?nome="maria"** -> *Lista os Autores que contenham na query nome*;

- ***POST***
  - **/autores** -> *Cria um Autor*:

  ``` json
  {
    "nome": "Maria Souza"
  }
  ```

- ***PUT***
  - **/autores/{id}** -> *Atualiza um Autor pelo ID*:

  ``` json
  {
    "nome": "Maria Souza"
  }
  ```

  ***DELETE***
    - **/autores/{id}** -> *Deleta um Autor pelo ID*;


### LIVROS

- ***GET***
  - **/livros** -> *Lista todos os Livros*;
  - **/livros/{id}** -> *Lista o Livro pelo ID*;
  - **/livros/by-titulo?titulo="spring"** -> *Lista os Livros que contenham na query titulo*;

- ***POST***
  - **/livros** -> *Cria um Livro*:

  ``` json
  {
    "titulo": "Introdução ao Spring Boot",
    "descricao": "Um guia prático para aprender Spring Boot.",
    "qtdePaginas": 350,
    "autoresIds": [
      "aaaaaaaa-bbbb-cccc-dddd-eeeeeeeeeeee",
      "ffffffff-gggg-hhhh-iiii-jjjjjjjjjjjj"
    ]
  }
  ```

- ***PUT***
  - **/livros/{id}** -> *Atualiza um Livro pelo ID*:

  ``` json
  {
    "titulo": "Introdução ao Spring Boot",
    "descricao": "Um guia prático para aprender Spring Boot.",
    "qtdePaginas": 350,
    "autoresIds": [
      "aaaaaaaa-bbbb-cccc-dddd-eeeeeeeeeeee",
      "ffffffff-gggg-hhhh-iiii-jjjjjjjjjjjj"
    ]
  }
  ```

  ***DELETE***
    - **/livros/{id}** -> *Deleta um Livros pelo ID*;


### EXEMPLARES DE LIVROS

- ***GET***
  - **/exemplares-livros** -> *Lista todos os Exemplares*;
  - **/exemplares-livros/{id}** -> *Lista o Exemplar pelo ID*;
  - **/exemplares-livros/by-titulo?titulo="spring"** -> *Lista os Exemplares que contenham na query titulo*;
  - **/exemplares-livros/quantidade/{id}?status="NOVO"** -> *Lista os Exemplares pelo ID, podendo (ou não) filtrar pelos que contenham na query status*;

- ***POST***
  - **/exemplares-livros** -> *Cria um Exemplar*:

  ``` json
  {
    "livroId": "aaaaaaaa-bbbb-cccc-dddd-eeeeeeeeeeee",
    "statusLivro": "EMPRESTADO",
    "statusConservacao": "BOM"
  }
  ```

- ***PUT***
  - **/exemplares-livros/{id}** -> *Atualiza um Exemplar pelo ID*:

  ``` json
  {
    "livroId": "aaaaaaaa-bbbb-cccc-dddd-eeeeeeeeeeee",
    "statusLivro": "EMPRESTADO",
    "statusConservacao": "BOM"
  }
  ```

  ***DELETE***
    - **/exemplares-livros/{id}** -> *Deleta um Exemplar pelo ID*;

## ENUMS

  - **StatusLivro**
    - EMPRESTADO
    - DISPONIVEL
    - RESERVADO

  - **StatusConservacao**
    - NOVO
    - BOM
    - REGULAR

## Documentação de Referência

* [Official Apache Maven documentation](https://maven.apache.org/guides/index.html)
* [Spring Boot Maven Plugin Reference Guide](https://docs.spring.io/spring-boot/3.5.4/maven-plugin)
* [Create an OCI image](https://docs.spring.io/spring-boot/3.5.4/maven-plugin/build-image.html)
* [Spring Web](https://docs.spring.io/spring-boot/3.5.4/reference/web/servlet.html)
* [Spring Boot DevTools](https://docs.spring.io/spring-boot/3.5.4/reference/using/devtools.html)
* [Spring Data JPA](https://docs.spring.io/spring-boot/3.5.4/reference/data/sql.html#data.sql.jpa-and-spring-data)
* [Validation](https://docs.spring.io/spring-boot/3.5.4/reference/io/validation.html)
* [OpenFeign](https://docs.spring.io/spring-cloud-openfeign/reference/)

## Guias

* [Building a RESTful Web Service](https://spring.io/guides/gs/rest-service/)
* [Serving Web Content with Spring MVC](https://spring.io/guides/gs/serving-web-content/)
* [Building REST services with Spring](https://spring.io/guides/tutorials/rest/)
* [Accessing Data with JPA](https://spring.io/guides/gs/accessing-data-jpa/)
* [Accessing data with MySQL](https://spring.io/guides/gs/accessing-data-mysql/)
* [Validation](https://spring.io/guides/gs/validating-form-input/)

## Links Adicionais

* [Declarative REST calls with Spring Cloud OpenFeign sample](https://github.com/spring-cloud-samples/feign-eureka)