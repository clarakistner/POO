public class CartaoCredito {

    private String numeroCartao;
    private String titular;
    private Double limiteDisponivel;
    private String cvv;

    public CartaoCredito(String numeroCartao, String titular, Double limiteDisponivel, String cvv) {
        this.numeroCartao = numeroCartao;
        this.titular = titular;
        this.limiteDisponivel = limiteDisponivel;
        this.cvv = cvv;
    }

    public String getNumeroCartao() {
        return numeroCartao;
    }

    public void setNumeroCartao(String numeroCartao) {
        this.numeroCartao = numeroCartao;
    }

    public void setCvv(String cvv) {
        this.cvv = cvv;
    }

    public Double getLimiteDisponivel() {
        return limiteDisponivel;
    }

    public String getTitular() {
        return titular;
    }

    public void setTitular(String titular) {
        this.titular = titular;
    }

    Double alterarLimite (Double valor){
        if ( (limiteDisponivel + valor) < 0){
            System.out.println("O novo limite é negativo");
            return limiteDisponivel;
        } else {
            limiteDisponivel = limiteDisponivel + valor;
            System.out.println("Limite ajustado com sucesso!");
            return limiteDisponivel + valor;
        }
    }

}
