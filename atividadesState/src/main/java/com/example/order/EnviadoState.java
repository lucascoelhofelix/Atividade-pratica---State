package com.example.order;

/**
 * Estado de um pedido após ser despachado para o cliente.
 */
public class EnviadoState implements OrderState {
    
    @Override
    public void pagar(Order order) {
        System.out.println("Erro: Este pedido já foi pago!");
    }
    
    @Override
    public void enviar(Order order) {
        System.out.println("Erro: Este pedido já foi enviado!");
    }
    
    @Override
    public void entregar(Order order) {
        System.out.println("Pedido entregue com sucesso!");
        order.setState(new EntregueState());
    }
    
    @Override
    public void cancelar(Order order) {
        System.out.println("Erro: Não é possível cancelar um pedido que já foi enviado!");
    }
    
    @Override
    public String getStateName() {
        return "ENVIADO";
    }
}
