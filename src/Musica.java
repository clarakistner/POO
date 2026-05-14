public class Musica extends Midia implements Reproduzivel {

    private String artista;

    public Musica(int duracaoMinutos, String titulo, String artista) {
        super(duracaoMinutos, titulo);
        this.artista = artista;
    }

    public String getArtista() {
        return artista;
    }

    public void setArtista(String artista) {
        this.artista = artista;
    }

    @Override
    public void darPlay() {
        System.out.println("Dando play em: " + getTitulo() + " de " + getArtista());
    }

    @Override
    double calcularCusto() {
        return 2;
    }

    @Override
    public void exibirDetalhes() {
        super.exibirDetalhes();
        ConversorTempo.formatarMinutos(getDuracaoMinutos());
        System.out.println("Artista: " + artista);
    }
}
