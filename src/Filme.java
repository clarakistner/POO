public class Filme extends Midia implements  Reproduzivel, Baixavel{

    private String qualidade;

    public Filme(int duracaoMinutos, String titulo, String qualidade) {
        super(duracaoMinutos, titulo);
        this.qualidade = qualidade;
    }

    public String getQualidade() {
        return qualidade;
    }

    public void setQualidade(String qualidade) {
        this.qualidade = qualidade;
    }

    @Override
    public void exibirDetalhes() {
        super.exibirDetalhes();
        ConversorTempo.formatarMinutos(getDuracaoMinutos());
        System.out.println("Qualidade: " + qualidade);
    }

    @Override
    double calcularCusto() {
        if (qualidade.equalsIgnoreCase("4K")){
            return 15;
        } else {
            return 10;
        }
    }

    @Override
    public void realizarDownload() {
        System.out.println("Iniciando download de " + getTitulo() + " em " + getQualidade());
    }

    @Override
    public void darPlay() {
        System.out.println("Dando Play em: " + getTitulo());
    }
}
