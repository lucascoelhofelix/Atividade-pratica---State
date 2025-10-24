package com.example.order;

/**
 * Estado inicial de um pedido - pedido foi criado mas ainda não foi pago.
 */
public class NovoState implements OrderState {
    
    @Override
    public void pagar(Order order) {
        System.out.println("Pagamento registrado com sucesso!");
        order.setState(new PagoState());
    }
    
    @Override
    public void enviar(Order order) {
        System.out.println("Erro: Não é possível enviar um pedido que ainda não foi pago!");
    }
    
    @Override
    public void entregar(Order order) {
        System.out.println("Erro: Não é possível entregar um pedido que ainda não foi pago!");
    }
    
    @Override
    public void cancelar(Order order) {
        System.out.println("Pedido cancelado com sucesso!");
        order.setState(new CanceladoState());
    }
    
    @Override
    public String getStateName() {
        return "NOVO";
    }
}
