# Desafio Syonet

## Introdução
Este projeto é uma aplicação desenvolvida em **Spring Boot**, que utiliza **PostgreSQL** como banco de dados e **Amazon SES** para envio de e-mails. O objetivo do desafio é implementar funcionalidades de gerenciamento de clientes e envio de notificações por e-mail.

---

## Pré-requisitos
Certifique-se de que os seguintes softwares estejam instalados na sua máquina:

- **Java 17**
- **Maven**
- **Docker**
- **Docker Compose**
- **Git**

---

## Configuração do Ambiente de Desenvolvimento

### 1. Clone o Repositório
Clone o repositório e navegue até o diretório do projeto:

```bash
git clone https://gitlab.com/ajadne.vacineski/desafio-syonet.git
cd desafio-syonet
```

### 2. Configuração do Banco de Dados
Utilize o Docker Compose para configurar o banco de dados PostgreSQL:

```bash
docker-compose up -d
```

### 3. Configuração do Amazon SES
Certifique-se de que você tem as credenciais da AWS configuradas corretamente. Verifique também se os endereços de e-mail usados estão verificados no **Amazon SES**.

### 4. Configuração do Arquivo `application.properties`
Edite o arquivo `src/main/resources/application.properties` e configure as variáveis com os valores apropriados:

```properties
# Configuração do Banco de Dados
spring.datasource.url=jdbc:postgresql://localhost:5434/syonet
spring.datasource.username=
spring.datasource.password=

spring.jpa.hibernate.ddl-auto=update
spring.autoconfigure.exclude=org.springframework.boot.autoconfigure.flyway.FlywayAutoConfiguration

# Configuração de E-mail
mail.from=${EMAIL_FROM:}
mail.region.name=${EMAIL_REGION_NAME:us-east-1}
aws.access-key-id=${AWS_ACCESS_KEY_ID:}
aws.secret-access-key=${AWS_SECRET_ACCESS_KEY:}
```

### 5. Construção do Projeto
Construa o projeto utilizando o Maven. Execute o comando abaixo para iniciar a aplicação:

```bash
mvn spring-boot:run
```

---

## Testando a Aplicação
Use o **Postman** ou qualquer outra ferramenta de teste de API para validar os endpoints.

### Criar um Cliente
- **Método:** POST  
- **URL:** `http://localhost:8080/clientes`  
- **Body (JSON):**  

```json
{
  "nome": "Ajadne Nogueira Vacineski",
  "email": "ajadne856@gmail.com",
  "dataNascimento": "2001-01-16"
}
```
### Criar uma Notícia
- **Método:** POST  
- **URL:** `http://localhost:8080/noticias`  
- **Body (JSON):** 
```json{
    "titulo": ,
    "descricao": ,
    "link": 
}
```

### Enviar E-mail para um Cliente Específico
- **Método:** GET  
- **URL:** `http://localhost:8080/noticia/1/enviar-email/4`

### Enviar E-mail para um Cliente Específico
para facilitar os testes do envio automático, uma opção é configurar para enviar 30 segundos ou um minuto:
no **NoticiaService** alterar para ```@Scheduled(cron = "0 0 8 * * *", zone = "America/Sao_Paulo")``` 

### Email recebido
![Email Recebido](/Screenshot%202025-01-16%20224649.png)
