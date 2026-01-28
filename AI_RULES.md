# Regras de IA para Vistoria CFC API

## Visão Geral da Stack Tecnológica

- **Framework**: Spring Boot 3.2.12 (Java 17)
- **Banco de Dados**: PostgreSQL (produção) / H2 (desenvolvimento/testes)
- **ORM**: Spring Data JPA com Hibernate
- **Segurança**: Spring Security + JWT (Json Web Tokens)
- **Validação**: Bean Validation (Jakarta Validation)
- **Documentação**: SpringDoc OpenAPI (Swagger)
- **Mapeamento**: ModelMapper para conversão DTO-Entidade
- **Lombok**: Para reduzir código boilerplate (getters, setters, construtores)
- **Ferramenta de Build**: Maven
- **Testes**: Spring Boot Test + WebTestClient

## Regras de Uso de Bibliotecas

### 1. **Spring Security & JWT**
   - **Use**: `spring-boot-starter-security` para autenticação/autorização
   - **Use**: `jjwt-api`, `jjwt-impl`, `jjwt-jackson` (versão 0.11.5) para manipulação de tokens JWT
   - **Regra**: Sempre use `@PreAuthorize` para controle de acesso baseado em roles
   - **Regra**: Tokens JWT devem ser validados em `JwtAuthorizationFilter`
   - **Regra**: Armazene o segredo JWT em variáveis de ambiente, nunca hardcode

### 2. **Banco de Dados & JPA**
   - **Use**: `spring-boot-starter-data-jpa` para padrão repository
   - **Use**: `@SQLDelete` e `@Where` para soft deletes (flag ativo)
   - **Use**: `@EntityListeners(AuditingEntityListener.class)` para auditoria automática
   - **Regra**: Todas as entidades devem estender a classe base `Entidade` para ID e campos de auditoria
   - **Regra**: Use `@Transactional` nos métodos de service
   - **Regra**: Interfaces de repository estendem `JpaRepository<Entity, Long>`

### 3. **Validação**
   - **Use**: `spring-boot-starter-validation` para validação de requests
   - **Use**: `@Valid` nos parâmetros de método do controller
   - **Use**: `@NotNull`, `@NotBlank`, `@Size`, `@Email`, `@CPF` annotations
   - **Regra**: Erros de validação são tratados por `ApiExceptionHandler`

### 4. **Mapeamento DTO**
   - **Use**: `ModelMapper` (versão 3.0.0) para conversão entidade-DTO
   - **Regra**: Criar classes mapper no pacote `web.dto.mapper`
   - **Regra**: Usar métodos estáticos `toDto()` e `toEntity()` nos mappers
   - **Regra**: Nunca expor entidades diretamente nos controllers

### 5. **Documentação da API**
   - **Use**: `springdoc-openapi-starter-webmvc-ui` (versão 2.1.0)
   - **Regra**: Anotar todos os controllers com `@Tag`
   - **Regra**: Anotar todos os endpoints com `@Operation`, `@ApiResponse`
   - **Regra**: Documentar requisitos de segurança com `@SecurityRequirement`

### 6. **Tratamento de Exceções**
   - **Use**: `@RestControllerAdvice` para tratamento global de exceções
   - **Regra**: Criar exceções customizadas no pacote `exception`
   - **Regra**: Retornar DTO `ErrorMessage` com respostas de erro estruturadas
   - **Regra**: Usar códigos HTTP corretamente (400, 404, 409, 422, 500)

### 7. **Logging**
   - **Use**: `@Slf4j` (Lombok) para logging
   - **Regra**: Logar operações importantes de negócio nos services
   - **Regra**: Use `log.info()` para operações normais, `log.warn()` para avisos, `log.error()` para erros

### 8. **Estrutura de Código**
   - **Estrutura de Pacotes**:
     - `entity`: Entidades JPA
     - `repository`: Repositories Spring Data
     - `service`: Services de lógica de negócio
     - `web.controller`: Controllers REST
     - `web.dto`: DTOs de Request/Response
     - `web.dto.mapper`: Utilitários de mapeamento
     - `web.exception`: Handlers de exceção
     - `config`: Classes de configuração
     - `jwt`: Classes de segurança JWT
     - `exception`: Exceções customizadas
   - **Regra**: Mantenha services focados em lógica de negócio, controllers em manipulação HTTP
   - **Regra**: Use injeção de construtor (Lombok `@RequiredArgsConstructor`)

### 9. **Testes**
   - **Use**: `spring-boot-starter-test` com JUnit 5
   - **Use**: `WebTestClient` para testes de integração
   - **Regra**: Use `@SpringBootTest(webEnvironment = SpringBootTest.WebEnvironment.RANDOM_PORT)`
   - **Regra**: Use `@Sql` para setup/teardown de dados de teste
   - **Regra**: Teste autenticação com helper `JwtAuthentication`

### 10. **Design de Entidades**
   - **Regra**: Todas as entidades devem ter `@SQLDelete` e `@Where` para soft deletes
   - **Regra**: Use `@CreatedDate`, `@LastModifiedDate`, `@CreatedBy`, `@LastModifiedBy` para auditoria
   - **Regra**: Use `@Enumerated(EnumType.STRING)` para enums
   - **Regra**: Use `@ManyToOne` com configurações adequadas de cascade para relacionamentos

### 11. **Padrões de Controller**
   - **Regra**: Use `@RestController` com `@RequestMapping`
   - **Regra**: Retorne `ResponseEntity` para controle explícito de status HTTP
   - **Regra**: Use `@AuthenticationPrincipal JwtUserDetails` para contexto de usuário
   - **Regra**: Valide todas as entradas com `@Valid`

### 12. **Configuração de Segurança**
   - **Regra**: Configure `SecurityFilterChain` em `SpringSecurityConfig`
   - **Regra**: Exclua endpoints de documentação da autenticação
   - **Regra**: Use gerenciamento de sessão `Stateless`
   - **Regra**: Implemente `JwtAuthenticationEntryPoint` para respostas 401

### 13. **Manipulação de Data/Hora**
   - **Use**: Pacote `java.time` (LocalDateTime, LocalDate)
   - **Use**: `@DateTimeFormat` para formatação
   - **Regra**: Use fuso horário `America/Fortaleza` (configurado em `SpringTimezoneConfig`)
   - **Regra**: Use `@JsonFormat` em DTOs para serialização JSON

### 14. **Cascading & Relacionamentos**
   - **Regra**: Use `CascadeType.PERSIST` para persistência automática de entidades filhas
   - **Regra**: Use `@JoinColumn` com constraints de nullable adequadas
   - **Regra**: Evite `CascadeType.ALL` a menos que explicitamente necessário

### 15. **Uso de Enums**
   - **Regra**: Todos os enums devem ter campo `descricao` para exibição
   - **Regra**: Use `@Getter` (Lombok) nos enums
   - **Regra**: Armazene enums como `@Enumerated(EnumType.STRING)` no banco

## Notas Importantes

- **Sem Segredos Hardcoded**: Chaves JWT devem ser variáveis de ambiente
- **Padrão Soft Delete**: Todas as entidades usam flag `ativo` booleana
- **Campos de Auditoria**: Todas as entidades herdam campos de auditoria de `Entidade`
- **Padrões Brasileiros**: Validação CPF, tratamento CNPJ, fuso horário (Fortaleza)
- **Versionamento API**: Todos os endpoints usam prefixo `/api/v1/`
- **Política de Senha**: Mínimo 6 caracteres, armazenada como hash BCrypt
- **Estrutura de Roles**: `ROLE_ADMIN` e `ROLE_VISTORIADOR`