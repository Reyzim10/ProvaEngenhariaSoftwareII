package ComercioEletronico;

import java.util.List;

public class Pedido {
    private int id;
    private Cliente cliente;
    private List<ItemPedido> itens;
    private Pagamento pagamento;
}
