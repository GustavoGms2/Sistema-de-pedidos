public class Pedidos {

    String nomeCliente;
    int valorBase;
    int quantidadeItens;

    // Contrutor

    public Pedidos(String nomeCliente, int valorBase, int quantidadeItens) {

        this.nomeCliente = nomeCliente;
        this.valorBase = valorBase;
        this.quantidadeItens = quantidadeItens;

    }

    public int calcularTotal() {

        valorBase = valorBase * quantidadeItens;
        return valorBase;

    }

}