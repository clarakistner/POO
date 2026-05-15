public class Pix implements MeioPagamento{

    String chavePix;

    public Pix(String chavePix) {
        this.chavePix = chavePix;
    }

    public String getChavePix() {
        return chavePix;
    }

    public void setChavePix(String chavePix) {
        this.chavePix = chavePix;
    }

    @Override
    public void pagar(double valor) {
        System.out.println("Pagando R$ " + valor + " com " + tipo() + ". Chave: " + chavePix);
    }

    @Override
    public String tipo() {
        return "Pix";
    }
}
