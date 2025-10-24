package com.example.order;

/**
 * Estado de um pedido após o pagamento ser confirmado.
 */
public class PagoState implements OrderState {
    
    @Override
    public void pagar(Order order) {
        System.out.println("Erro: Este pedido já foi pago!");
    }
    
    @Override
    public void enviar(Order order) {
        System.out.println("Pedido despachado com sucesso!");
        order.setState(new EnviadoState());
    }
    
    @Override
    public void entregar(Order order) {
        System.out.println("Erro: Não é possível entregar um pedido que ainda não foi enviado!");
    }
    
    @Override
    public void cancelar(Order order) {
        System.out.println("Pedido cancelado com sucesso!");
        order.setState(new CanceladoState());
    }
    
    @Override
    public String getStateName() {
        return "PAGO";
    }
}
