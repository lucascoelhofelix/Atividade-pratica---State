package com.example.order;

/**
 * Classe principal que demonstra o uso do padrão State
 * para gerenciamento de pedidos.
 */
public class OrderManagementDemo {
    
    public static void main(String[] args) {
        System.out.println("SISTEMA DE GESTÃO DE PEDIDOS\n");
        
        // Criando um novo pedido
        Order pedido1 = new Order("PED-001", "João Silva", 299.90);
        System.out.println(pedido1.getOrderInfo() + "\n");
        
        // Demonstração do fluxo normal de um pedido
        System.out.println("FLUXO NORMAL DE UM PEDIDO");
        pedido1.pagar();
        System.out.println(pedido1.getOrderInfo() + "\n");
        
        pedido1.enviar();
        System.out.println(pedido1.getOrderInfo() + "\n");
        
        pedido1.entregar();
        System.out.println(pedido1.getOrderInfo() + "\n");
        
        // Tentando operações inválidas em um pedido entregue
        System.out.println("TENTATIVAS DE OPERAÇÕES INVÁLIDAS");
        pedido1.pagar();
        pedido1.enviar();
        pedido1.cancelar();
        System.out.println();
        
        // Criando um segundo pedido para demonstrar cancelamento
        System.out.println("DEMONSTRAÇÃO DE CANCELAMENTO");
        Order pedido2 = new Order("PED-002", "Maria Santos", 150.00);
        System.out.println(pedido2.getOrderInfo() + "\n");
        
        pedido2.pagar();
        System.out.println(pedido2.getOrderInfo() + "\n");
        
        pedido2.cancelar();
        System.out.println(pedido2.getOrderInfo() + "\n");
        
        // Tentando operações em um pedido cancelado
        System.out.println("TENTATIVAS EM PEDIDO CANCELADO");
        pedido2.pagar();
        pedido2.enviar();
        pedido2.entregar();
        System.out.println();
        
        // Demonstração de operações inválidas em diferentes estados
        System.out.println("DEMONSTRAÇÃO DE OPERAÇÕES INVÁLIDAS");
        Order pedido3 = new Order("PED-003", "Carlos Oliveira", 75.50);
        System.out.println(pedido3.getOrderInfo() + "\n");
        
        // Tentando enviar um pedido não pago
        pedido3.enviar();
        System.out.println();
        
        // Tentando entregar um pedido não enviado
        pedido3.entregar();
        System.out.println();
        
        System.out.println("Demonstração concluída! O padrão State garante que");
        System.out.println("apenas operações válidas sejam executadas em cada estado.");
    }
}
