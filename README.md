# Hospital API

API REST em Spring Boot para gerenciar pacientes, medicos, consultas e internacoes, usando PostgreSQL como banco principal.

## Dependencias

- Spring Web
- Spring Data JPA
- PostgreSQL Driver
- Spring Boot Validation
- Spring Boot Actuator
- Spring Boot Test
- H2 apenas para testes automatizados

## Execucao local

Configure um PostgreSQL com:

- banco: `hospital`
- usuario: `hospital_user`
- senha: `hospital_pass`

Depois execute:

```bash
./mvnw spring-boot:run
```

O health check fica em:

```text
GET /actuator/health
```

## Endpoints

- `POST /pacientes`
- `GET /pacientes/{id}`
- `GET /pacientes`
- `PUT /pacientes/{id}`
- `DELETE /pacientes/{id}`
- `POST /medicos`
- `GET /medicos`
- `GET /medicos/ranking-consultas`
- `POST /consultas`

## Docker

```bash
docker compose up --build
```

Esse comando sobe a API e o PostgreSQL com volume persistente.

## Testes

```bash
./mvnw test
```

Os testes unitarios usam JUnit e Mockito. Os testes de integracao usam Spring Boot Test, MockMvc e H2 com o perfil `test`.
