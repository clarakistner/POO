public class CartaoCredito implements MeioPagamento {

    @Override
    public void pagar(double valor) {
        System.out.println("Pagando R$ " + valor + " com " + tipo());
    }

    @Override
    public String tipo() {
        return "Cartão de Crédito";
    }
}
