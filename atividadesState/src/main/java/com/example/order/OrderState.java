package com.example.order;

/**
 * Interface que define o contrato para os estados de um pedido.
 * Cada estado implementa comportamentos específicos para as ações possíveis.
 */
public interface OrderState {
    
    /**
     * Registra o pagamento do pedido.
     * @param order O pedido que está sendo pago
     */
    void pagar(Order order);
    
    /**
     * Despacha o pedido para o cliente.
     * @param order O pedido que está sendo enviado
     */
    void enviar(Order order);
    
    /**
     * Confirma a entrega do pedido ao cliente.
     * @param order O pedido que está sendo entregue
     */
    void entregar(Order order);
    
    /**
     * Cancela o pedido.
     * @param order O pedido que está sendo cancelado
     */
    void cancelar(Order order);
    
    /**
     * Retorna o nome do estado atual.
     * @return Nome do estado
     */
    String getStateName();
}
