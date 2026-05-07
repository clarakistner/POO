//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {

        CartaoCredito cartaoCredito = new CartaoCredito("1234", "clara", 5000.0, "777");
        ProcessadorPagamento processadorPagamento = new ProcessadorPagamento(cartaoCredito);

        processadorPagamento.executarVenda(6000.0);
        //System.out.println(cartaoCredito.getLimiteDisponivel());

        //processadorPagamento.executarVenda(4000.0);
        //System.out.println(cartaoCredito.getLimiteDisponivel());

        //processadorPagamento.extornarVenda(2000.0);
        //System.out.println(cartaoCredito.getLimiteDisponivel());

    }
}