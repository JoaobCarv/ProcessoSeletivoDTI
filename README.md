# API Notas — Processo Seletivo DTI

Tecnologias utilizadas

* **Java JDK 17
* **Spring Boot 4.0.2**
* **Maven**

# Dependências
* Spring Web
* Spring Data JPA
* Spring H2

# Pré-requisitos
* **Java JDK 17**
* **Maven 3.8+**
* **Postman or Insomnia (for querys)**

# DB access
* Console do H2:
http://localhost:8080/h2-console

*JDBC URL: jdbc:h2:mem:studentdb
*Username: sa
*Password: 

# Postman querys
GET: localhost:8080/dashboard ou localhost:8080/dashboard/students

POST JSON FORMATED:
{
    "name" : "Maria",
    "discipline1": 6,
    "discipline2": 5,
    "discipline3": 7,
    "discipline4": 8,
    "discipline5": 10,
    "frequency": 80
}

DELETE: localhost:8080/dashboard/students/{id}





-----------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------

Esta API REST foi desenvolvida para gerenciar alunos e realizar análises acadêmicas, como cálculo de médias individuais, médias por disciplina e identificação de alunos com desempenho acima da média da turma ou com baixa frequência.

O sistema segue uma arquitetura em camadas, separando responsabilidades entre controller, service e repository, o que melhora a organização do código, a testabilidade e a manutenção. A aplicação foi construída com Java 17,
Spring Boot 4.0.2 e Maven, utilizando Spring Data JPA para persistência de dados.

Foram implementados testes unitários com JUnit e Mockito para validar a lógica do serviço sem depender de banco de dados real.

O projeto suporta banco em memória (H2) para desenvolvimento e testes.


----------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------



