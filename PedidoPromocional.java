public class PedidoPromocional extends Pedidos {

    public PedidoPromocional(String nomeCliente, int valorBase, int quantidadeItens) {
        super(nomeCliente, valorBase, quantidadeItens);
    }

    public int calcularTotal() {

        int total = valorBase * quantidadeItens;

        if (quantidadeItens > 3) {

            total = (int) (total * 0.7);

        }
        return total;

    }

}