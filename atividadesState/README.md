## Como Executar

### Execução
```bash
# Navegue até o diretório do projeto
/atividadesState

# Compile o projeto
javac -d . src/main/java/com/example/order/*.java

# Execute a demonstração
java com.example.order.OrderManagementDemo
```

## Exemplo de Uso

```java
// Criando um novo pedido (estado inicial: NOVO)
Order pedido = new Order("PED-001", "João Silva", 299.90);

// Fluxo normal de um pedido
pedido.pagar();    // NOVO → PAGO
pedido.enviar();   // PAGO → ENVIADO  
pedido.entregar(); // ENVIADO → ENTREGUE

// Tentativas de operações inválidas são bloqueadas
pedido.pagar();
pedido.cancelar();
```