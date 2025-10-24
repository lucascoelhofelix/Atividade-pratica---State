package com.example.order;

/**
 * Classe que representa um pedido e implementa o padrão State.
 * O pedido mantém uma referência para o estado atual e delega
 * as operações para o estado correspondente.
 */
public class Order {
    
    private OrderState currentState;
    private String orderId;
    private String customerName;
    private double totalAmount;
    
    /**
     * Construtor que cria um novo pedido no estado inicial (NOVO).
     * @param orderId ID único do pedido
     * @param customerName Nome do cliente
     * @param totalAmount Valor total do pedido
     */
    public Order(String orderId, String customerName, double totalAmount) {
        this.orderId = orderId;
        this.customerName = customerName;
        this.totalAmount = totalAmount;
        this.currentState = new NovoState();
    }
    
    /**
     * Registra o pagamento do pedido.
     */
    public void pagar() {
        System.out.println("Tentando pagar pedido " + orderId + "...");
        currentState.pagar(this);
    }
    
    /**
     * Despacha o pedido.
     */
    public void enviar() {
        System.out.println("Tentando enviar pedido " + orderId + "...");
        currentState.enviar(this);
    }
    
    /**
     * Confirma a entrega do pedido.
     */
    public void entregar() {
        System.out.println("Tentando entregar pedido " + orderId + "...");
        currentState.entregar(this);
    }
    
    /**
     * Cancela o pedido.
     */
    public void cancelar() {
        System.out.println("Tentando cancelar pedido " + orderId + "...");
        currentState.cancelar(this);
    }
    
    /**
     * Altera o estado atual do pedido.
     * @param newState Novo estado do pedido
     */
    public void setState(OrderState newState) {
        this.currentState = newState;
        System.out.println("Estado do pedido " + orderId + " alterado para: " + newState.getStateName());
    }
    
    /**
     * Retorna o estado atual do pedido.
     * @return Estado atual
     */
    public OrderState getCurrentState() {
        return currentState;
    }
    
    /**
     * Retorna informações do pedido.
     * @return String com informações do pedido
     */
    public String getOrderInfo() {
        return String.format("Pedido: %s | Cliente: %s | Valor: R$ %.2f | Estado: %s", 
                           orderId, customerName, totalAmount, currentState.getStateName());
    }
    
    // Getters
    public String getOrderId() {
        return orderId;
    }
    
    public String getCustomerName() {
        return customerName;
    }
    
    public double getTotalAmount() {
        return totalAmount;
    }
}
