```markdown
# 🛒 Carrinho de Compras - Padrões Arquiteturais

Sistema de e-commerce simples implementado com **Spring Boot** seguindo os padrões arquiteturais solicitados: **Repository Pattern**, **DTO**, **Domain Service**, **Aggregate Root (Cart)** e **Factory (opcional)**.

## ✨ **Funcionalidades Implementadas**

- ✅ **CRUD completo de Produtos**
- ✅ **CRUD de itens no carrinho** (adicionar, remover, atualizar quantidade)
- ✅ **Cálculo automático de subtotal e total**
- ✅ **Descontos por tipo de pagamento:**
  - **PIX:** 10% de desconto
  - **Cartão 1x:** 5% de desconto
- ✅ **H2 Database em memória** (sem instalação)

## 🏗️ **Padrões Arquiteturais Utilizados**

| Pattern | Implementação | Benefício |
|---------|---------------|-----------|
| **Repository Pattern** | `ProductRepository`, `CartRepository` | Desacopla acesso a dados |
| **DTO** | `ProductRequestDTO`, `CartResponseDTO`, etc. | Padroniza entrada/saída HTTP |
| **Domain Service** | `CartService` | Regras de negócio (cálculo descontos) |
| **Aggregate Root** | `Cart` gerencia `CartItem` | Consistência transacional |
| **Strategy** | `DiscountPolicy` (PIX, Cartão) | Extensível para novos pagamentos |

## 🚀 **Como Executar**


### Pré-requisitos
- **Java 17+**
- **Maven 3.6+**
- **IDE** (IntelliJ IDEA / Eclipse / VS Code)

### 1. Clonar/Importar projeto
```
mvn clean install
mvn spring-boot:run
```

### 2. Acessar aplicação
```
http://localhost:8080
```

### 3. H2 Console (ver dados em tempo real)
```
http://localhost:8080/h2-console
```
**Credenciais:**
- JDBC URL: `jdbc:h2:mem:testdb`
- User: `sa`
- Password: (vazio)

## 📋 **Endpoints para Testes**

### **1. Produtos (CRUD Completo)**

| Método | Endpoint | Descrição | Exemplo Body |
|--------|----------|-----------|--------------|
| `POST` | `/products` | Criar produto | `{"name":"Mouse","description":"Gamer","price":150.00}` |
| `GET` | `/products` | Listar todos | - |
| `GET` | `/products/{id}` | Buscar por ID | - |
| `PUT` | `/products/{id}` | Atualizar | Mesmo body do POST |
| `DELETE` | `/products/{id}` | Deletar | - |

### **2. Carrinho de Compras**

| Método | Endpoint | Descrição | Exemplo Body |
|--------|----------|-----------|--------------|
| `POST` | `/carts` | Criar carrinho vazio | - |
| `GET` | `/carts/{id}` | Ver carrinho completo | - |
| `POST` | `/carts/{id}/items` | **Adicionar item** | `{"productId":1,"quantity":2}` |
| `PUT` | `/carts/{id}/items` | **Atualizar quantidade** | `{"productId":1,"quantity":3}` |
| `DELETE` | `/carts/{id}/items/{productId}` | **Remover item** | - |
| `PUT` | `/carts/{id}/payment` | **Definir pagamento** | `{"paymentType":"PIX"}` |

## 🧪 **Sequência de Testes Recomendada (Postman)**

```
sequenceDiagram
participant P as Postman
participant API as API (localhost:8080)

    P->>API: POST /products {Mouse R$150}
    P->>API: POST /products {Teclado R$350}
    Note over P,API: IDs: 1=Mouse, 2=Teclado
    
    P->>API: POST /carts
    Note over P,API: ID Carrinho=1
    
    P->>API: POST /carts/1/items {productId:1, quantity:2}
    P->>API: POST /carts/1/items {productId:2, quantity:1}
    
    P->>API: GET /carts/1
    Note over P,API: Subtotal: R$650,00<br/>Total: R$650,00
    
    P->>API: PUT /carts/1/payment {paymentType:"PIX"}
    P->>API: GET /carts/1
    Note over P,API: Total: **R$585,00** (10% OFF)
```

### **Exemplo de Resposta Carrinho (PIX):**
```
{
"id": 1,
"items": [
{
"productId": 1,
"productName": "Mouse",
"quantity": 2,
"unitPrice": 150.00,
"subtotal": 300.00
}
],
"subtotal": 650.00,
"total": 585.00,
"paymentType": "PIX"
}
```

## 📁 **Estrutura do Projeto**

```
src/main/java/com/example/shoppingcart/
├── ShoppingCartApplication.java
├── config/                 # Configurações
├── domain/
│   ├── cart/              # Cart (Aggregate Root)
│   ├── product/           # Product (Entity)
│   └── payment/           # PaymentType, DiscountPolicy
├── dto/                   # Data Transfer Objects
├── repository/            # Repository Pattern
├── service/               # Domain Services
└── controller/            # REST Controllers
```

## 🔧 **Configurações Principais**

**`application.properties`:**
```
spring.datasource.url=jdbc:h2:mem:testdb
spring.h2.console.enabled=true
spring.jpa.hibernate.ddl-auto=create-drop
```

**Dependências (`pom.xml`):**
```
spring-boot-starter-web
spring-boot-starter-data-jpa
h2 (runtime)
```

## 📊 **Verificação no H2 Console**

Após testes, execute no H2 Console:
```
SELECT * FROM products;
SELECT * FROM carts;
SELECT * FROM cart_items;
```

## 🎓 **Aprendizado Arquitetural**

1. **Aggregate Root (`Cart`)**: Garante que `CartItem` só existe dentro de `Cart`
2. **Repository**: Abstrai JPA do negócio
3. **DTOs**: Protegem modelo de domínio das requisições HTTP
4. **Domain Service**: Centraliza regras complexas (descontos)
5. **Strategy Pattern**: `DiscountPolicy` permite novos tipos de pagamento

```
## 📄 **Licença**
Projeto acadêmico - Livre para uso educacional.
 
**Disciplina:** Padrões Arquiteturais  
**Data:** Dezembro 2025

## **Diagrama**
## **Este diagrama ilustra a seção 4 do seu relatório, mostrando a relação entre o Carrinho (Aggregate Root), os Itens e o Produto.**

```mermaid
classDiagram
    class Cart {
        +Long id
        +List~CartItem~ items
        +BigDecimal totalAmount
        +CartStatus status
        +calculateTotal()
        +applyDiscount(DiscountPolicy policy)
    }

    class CartItem {
        +Long id
        +Product product
        +Integer quantity
        +BigDecimal subtotal
        +updateSubtotal()
    }

    class Product {
        +Long id
        +String name
        +BigDecimal price
    }

    class DiscountPolicy {
        <<interface>>
        +apply(BigDecimal amount)
    }

    class PixDiscount {
        +apply(BigDecimal amount)
    }

    class CreditCardDiscount {
        +apply(BigDecimal amount)
    }

    Cart "1" *-- "0..*" CartItem : contains
    CartItem "n" --> "1" Product : references
    DiscountPolicy <|.. PixDiscount : implements
    DiscountPolicy <|.. CreditCardDiscount : implements
    Cart ..> DiscountPolicy : uses

## **Explicação do Diagrama para o Relatório:**
Composição (*--): Indica que os CartItem pertencem ao Cart. Se o carrinho for deletado, os itens também são (característica do Aggregate Root).

Associação (-->): O item do carrinho apenas referencia um produto existente, mas o produto existe independentemente do carrinho.

Herança/Interface (<|..): Mostra o Strategy Pattern, onde as regras de desconto (Pix e Cartão) implementam uma interface comum, permitindo que o Cart aplique descontos sem conhecer a regra específica.



