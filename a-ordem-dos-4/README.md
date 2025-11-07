# API Backend - A Ordem dos 4

## 📖 Visão Geral

**A Ordem dos 4** é uma API RESTful projetada para ser o backend de uma plataforma de RPG educacional. O sistema permite que um "Game Master" (Mestre/Professor) se registre, crie e gerencie campanhas de RPG. O objetivo futuro é permitir que "Players" (Jogadores/Alunos) se juntem a essas campanhas para participar de atividades gamificadas.

Este repositório contém o código-fonte do backend da aplicação.

## ✨ Funcionalidades Implementadas (MVP)

- ✅ **Gerenciamento de Game Master**: Cadastro de novos mestres (professores).
- ✅ **Autenticação Segura**: Sistema de login com geração de Token JWT (JSON Web Token).
- ✅ **Gerenciamento de Campanhas**:
    - Criação de novas campanhas vinculadas ao mestre autenticado.
    - Listagem de todas as campanhas pertencentes ao mestre.
    - Visualização de detalhes de uma campanha específica.
    - Geração de um código único de 6 caracteres para cada campanha.
- ✅ **Segurança**: Endpoints protegidos que só podem ser acessados com um token JWT válido.
- ✅ **Documentação de API**: Geração automática de documentação com SpringDoc (Swagger UI).

## 🛠️ Stack de Tecnologias

- **Linguagem/Framework**: Java 25 / Spring Boot 3.5.6
- **Banco de Dados**: MongoDB
- **Build Tool**: Maven
- **Segurança**: Spring Security / Java JWT (jjwt)
- **Mapeamento de Objetos**: MapStruct
- **Utilitários**: Lombok
- **Documentação**: SpringDoc OpenAPI (Swagger UI)

## 🚀 Como Executar o Projeto Localmente

Siga os passos abaixo para configurar e executar o projeto no seu ambiente de desenvolvimento.

### Pré-requisitos

- **Java (JDK)**: Versão 25 ou superior.
- **Maven**: Versão 3.8 ou superior.
- **MongoDB**: Uma instância local ou remota do MongoDB em execução.

### Passos para Instalação

1.  **Clone o repositório:**

    ```bash
    git clone https://github.com/seu-usuario/seu-repositorio.git
    cd seu-repositorio
    ```

2.  **Configure o Banco de Dados:**
    Abra o arquivo `src/main/resources/application.yml` e, se necessário, ajuste a string de conexão do MongoDB:

    ```yaml
    spring:
      data:
        mongodb:
          uri: mongodb://localhost:27017/a_ordem_dos_4_db
    ```

3.  **Configure as Variáveis de Ambiente (JWT Secret):**
    Para manter a chave secreta do JWT segura, ela não deve ser versionada. Crie um arquivo chamado `application-local.yml` dentro de `src/main/resources/`. O Spring Boot o carregará automaticamente.

    Adicione o seguinte conteúdo ao arquivo `application-local.yml`:

    ```yaml
    # Este arquivo é para segredos locais e não deve ser versionado.
    # Certifique-se de que ele está no seu .gitignore
    jwt:
      secret: "SUA_CHAVE_SECRETA_SUPER_SEGURA_AQUI" 
    ```

    > **Importante:** Substitua o valor por uma chave secreta forte e única.


A API estará em execução em `http://localhost:8080`.

## 📚 Documentação da API (Swagger)

Com a aplicação em execução, a documentação completa dos endpoints, incluindo modelos de request/response e a habilidade de testar as rotas, está disponível em:

👉 **[http://localhost:8080/swagger-ui.html](https://www.google.com/search?q=http://localhost:8080/swagger-ui.html)**

## API Endpoints

Todos os endpoints estão prefixados com `/api`.

### Endpoints Públicos

| Método | Endpoint              | Descrição                         |
| :----- | :-------------------- | :-------------------------------- |
| `POST` | `/game-masters`       | Registra um novo Game Master.     |
| `POST` | `/auth/login`         | Autentica um Game Master e retorna um token JWT. |

### Endpoints Protegidos (Requerem Token JWT)

Para acessar estes endpoints, inclua o token no cabeçalho da requisição: `Authorization: Bearer <seu_token_jwt>`

| Método | Endpoint              | Descrição                         |
| :----- | :-------------------- | :-------------------------------- |
| `POST` | `/campaigns`          | Cria uma nova campanha para o mestre autenticado. |
| `GET`  | `/campaigns`          | Lista todas as campanhas do mestre autenticado. |
| `GET`  | `/campaigns/{id}`     | Busca os detalhes de uma campanha específica pelo ID. |

## 🏗️ Estrutura do Projeto

O projeto segue uma arquitetura baseada em camadas para separação de responsabilidades:

```
br/com/aordemdos4/
├── config/       (Configurações de Segurança, Filtros JWT)
├── controller/   (Camada de entrada da API, lida com requisições HTTP)
├── dto/          (Data Transfer Objects para comunicação com o exterior)
├── exception/    (Exceções customizadas e manipulador global)
├── mapper/       (Interfaces MapStruct para conversão entre DTOs e Modelos)
├── model/        (Entidades do banco de dados - Documentos MongoDB)
├── repository/   (Camada de acesso a dados - Interfaces Spring Data)
└── service/      (Camada de lógica de negócio)
```

## 🗺️ Roadmap (Próximos Passos)

- [ ] Implementar o fluxo completo para Players (cadastro, login, entrar em campanha).
- [ ] Adicionar sistema de Fichas de Personagem (Character Sheets) customizáveis por campanha.
- [ ] Desenvolver o sistema de convite de jogadores para campanhas.