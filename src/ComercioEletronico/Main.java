package ComercioEletronico;

public class Main {
    public static void main(String[] args) {
        Produto produto = new Produto();
        Cliente cliente = new Cliente();
        ItemPedido item = new ItemPedido();
        PagamentoCartao pagamento = new PagamentoCartao();

        System.out.println("Teste rápido: instâncias criadas com sucesso.");
        System.out.println("Produto class: " + produto.getClass().getSimpleName());
        System.out.println("Cliente class: " + cliente.getClass().getSimpleName());
        System.out.println("ItemPedido class: " + item.getClass().getSimpleName());
        System.out.println("Pagamento class: " + pagamento.getClass().getSimpleName());
    }
}
