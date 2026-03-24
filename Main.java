public class Main {

    public static void main(String[] args) {

        Pedidos p1 = new PedidoDelivery("Gustavo", 101, 1);
        Pedidos p2 = new PedidoVIP("Gustavo", 100, 6);
        Pedidos p3 = new PedidoPromocional("Gustavo", 100, 4);

        System.out.println(p3.calcularTotal());

    }

}