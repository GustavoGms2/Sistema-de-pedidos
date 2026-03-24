public class PedidoVIP extends Pedidos {

    public PedidoVIP(String nomeCliente, int valorBase, int quantidadeItens) {
        super(nomeCliente, valorBase, quantidadeItens);

    }

    public int calcularTotal() {

        int total = valorBase * quantidadeItens;

        total = (int) (total * 0.9);

        if (quantidadeItens > 5) {

            total = (int) (total * 0.95);
            return total;
        }

        return total;

    }

}