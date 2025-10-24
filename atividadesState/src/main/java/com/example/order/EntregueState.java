package com.example.order;

/**
 * Estado final de um pedido - pedido foi entregue ao cliente.
 */
public class EntregueState implements OrderState {
    
    @Override
    public void pagar(Order order) {
        System.out.println("Erro: Este pedido já foi pago e entregue!");
    }
    
    @Override
    public void enviar(Order order) {
        System.out.println("Erro: Este pedido já foi enviado e entregue!");
    }
    
    @Override
    public void entregar(Order order) {
        System.out.println("Erro: Este pedido já foi entregue!");
    }
    
    @Override
    public void cancelar(Order order) {
        System.out.println("Erro: Não é possível cancelar um pedido que já foi entregue!");
    }
    
    @Override
    public String getStateName() {
        return "ENTREGUE";
    }
}
