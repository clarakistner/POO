import java.util.ArrayList;
import java.util.List;

public class Main {
    public static void main(String[] args) {

        List<MeioPagamento> carteira = new ArrayList<>();
        carteira.add(new Boleto());
        carteira.add(new CartaoCredito());
        carteira.add(new Pix("12345678"));

        for (MeioPagamento p : carteira) {
            if (p.tipo().equalsIgnoreCase("Pix")) {
                p.pagar(20.0);
            } else if (p.tipo().equalsIgnoreCase("Boleto")) {
                p.pagar(80.0);
            } else {
                p.pagar(145.0);
            }

        }


    }
}