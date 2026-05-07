public class ProcessadorPagamento {

    private CartaoCredito cartaoCredito;

    public ProcessadorPagamento(CartaoCredito cartaoCredito) {
        this.cartaoCredito = cartaoCredito;
    }

    Double executarVenda (Double valor){
        if (cartaoCredito.getLimiteDisponivel() > 0){
            cartaoCredito.alterarLimite(-valor);
            return cartaoCredito.getLimiteDisponivel();
        } else {
            System.out.println("Transação negada");
            return cartaoCredito.getLimiteDisponivel();
        }
    }

    Double extornarVenda (Double valor){
        System.out.println("Valor extornado!");
        return cartaoCredito.alterarLimite(valor);
    }
}
