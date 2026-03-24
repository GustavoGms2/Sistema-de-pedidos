public class PedidoDelivery extends Pedidos {

    public PedidoDelivery(String nomeCliente, int valorBase, int quantidadeItens) {
        super(nomeCliente, valorBase, quantidadeItens);

    }

    public int calcularTotal() {
        int total = valorBase * quantidadeItens;

        if (total > 100) {
            return total;

        } else {
            return total + 15;

        }

    }
}
