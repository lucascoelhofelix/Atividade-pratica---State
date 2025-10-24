package com.example.order;

/**
 * Estado de um pedido cancelado - estado final.
 */
public class CanceladoState implements OrderState {
    
    @Override
    public void pagar(Order order) {
        System.out.println("Erro: Não é possível pagar um pedido cancelado!");
    }
    
    @Override
    public void enviar(Order order) {
        System.out.println("Erro: Não é possível enviar um pedido cancelado!");
    }
    
    @Override
    public void entregar(Order order) {
        System.out.println("Erro: Não é possível entregar um pedido cancelado!");
    }
    
    @Override
    public void cancelar(Order order) {
        System.out.println("Erro: Este pedido já foi cancelado!");
    }
    
    @Override
    public String getStateName() {
        return "CANCELADO";
    }
}
