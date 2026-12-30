# Cadastro de Usuários com Spring Boot

Este é um projeto pessoal de aprendizado exploratório, feito esporadicamente para entender tecnologias usadas no desenvolvimento de aplicações Java. A ideia foi praticar Spring Boot, criação de uma API REST, organização em camadas, persistência com JPA e conexão com PostgreSQL.

Não é um sistema completo nem foi preparado para uso em produção. É um registro de aprendizado e pode ter limitações e decisões que seriam diferentes em uma aplicação real.

## O que o projeto faz

O projeto oferece uma API HTTP para cadastrar usuários. Cada cadastro pode conter nome, e-mail, senha, endereços e telefones. O identificador do usuário é criado pelo banco de dados.

O fluxo principal é:

1. A API recebe os dados em uma requisição `POST /usuario`.
2. O controller encaminha os dados para a camada de serviço.
3. O serviço verifica se já existe um usuário com aquele e-mail.
4. O repositório Spring Data JPA grava o usuário e seus dados relacionados no PostgreSQL.

## Tecnologias estudadas

- Java 17 ou superior
- Spring Boot e Spring MVC para receber requisições HTTP
- Spring Data JPA e Hibernate para mapear objetos Java para tabelas do banco
- PostgreSQL como banco de dados
- Maven para baixar dependências, compilar e executar o projeto
- Lombok para reduzir código repetitivo em algumas classes

## Organização do código

```text
src/main/java/br/com/andrebottari/cadastrosuarios/
  controller/                 recebe as requisições da API
  business/                   contém as regras de negócio
  infrastructure/entity/      representa usuários, endereços e telefones
  infrastructure/entity/repository/
                               acessa os dados usando Spring Data JPA
```

O controller disponibiliza o endpoint `POST /usuario`. O serviço contém a verificação de e-mail, e o repositório fornece operações de persistência. As entidades `Usuario`, `Endereco` e `Telefone` representam os dados salvos.

## Requisitos

- JDK 17 ou superior
- PostgreSQL em execução
- Um banco chamado `db_usuario`, ou outro nome informado pela variável `DB_URL`

## Configuração do banco

Por padrão, a aplicação tenta acessar `jdbc:postgresql://localhost:5432/db_usuario` com o usuário `postgres`. A senha deve ser fornecida pela variável de ambiente `DB_PASSWORD`; não há senha de banco gravada no projeto.

No Linux ou macOS, configure as variáveis no terminal antes de executar:

```bash
export DB_URL="jdbc:postgresql://localhost:5432/db_usuario"
export DB_USERNAME="postgres"
export DB_PASSWORD="sua-senha-local"
```

No PowerShell:

```powershell
$env:DB_URL = "jdbc:postgresql://localhost:5432/db_usuario"
$env:DB_USERNAME = "postgres"
$env:DB_PASSWORD = "sua-senha-local"
```

Se seu banco usar outra porta, nome ou usuário, ajuste os valores. A aplicação está configurada para atualizar o esquema localmente com `spring.jpa.hibernate.ddl-auto=update`; isso é conveniente para estudo, mas não substitui migrações controladas em um sistema real.

## Executar

Na pasta `CadastroUsuariosSpring`, com o PostgreSQL ativo e as variáveis configuradas, execute:

```bash
./mvnw spring-boot:run
```

No Windows, use:

```powershell
./mvnw.cmd spring-boot:run
```

A API ficará disponível em `http://localhost:8080`. Para compilar e executar os testes:

```bash
./mvnw test
```

Os testes de contexto também precisam conseguir conectar ao banco configurado.

## Exemplo de requisição

Com a aplicação em execução, envie um cadastro para `POST http://localhost:8080/usuario` com o cabeçalho `Content-Type: application/json`:

```json
{
  "nome": "Maria Exemplo",
  "email": "maria@example.com",
  "senha": "troque-por-um-valor-local",
  "enderecos": [
    {
      "rua": "Rua das Flores",
      "numero": 123,
      "complemento": "Apto 4",
      "cidade": "São Paulo",
      "estado": "SP",
      "cep": "01000-000"
    }
  ],
  "telefones": [
    {
      "ddd": "11",
      "numero": "999999999"
    }
  ]
}
```

Um exemplo usando `curl`:

```bash
curl -X POST http://localhost:8080/usuario \
  -H "Content-Type: application/json" \
  -d '{"nome":"Maria Exemplo","email":"maria@example.com","senha":"troque-por-um-valor-local"}'
```

## Limitações conhecidas

- É um protótipo de estudo: não tem autenticação nem autorização.
- A senha ainda é tratada como texto comum e a resposta da API pode incluir os dados da entidade. Não use senhas reais nem dados pessoais.
- Há validação limitada dos dados recebidos e o tratamento de erros é básico.
- O banco é local e o esquema é atualizado automaticamente para facilitar os testes.
- A aplicação não cria usuários de exemplo ao iniciar; os dados são enviados pela API.

Esses pontos fazem parte do estado atual do exercício e indicam assuntos que poderiam ser estudados em uma próxima etapa, como validação, DTOs, hash de senha, tratamento padronizado de erros e testes isolados.