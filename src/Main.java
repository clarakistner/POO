//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {

        Filme filme = new Filme(120, "Vovozonas", "4K");
        Musica musica = new Musica(10, "Paper rings", "Taylor Swift");

        filme.exibirDetalhes();
        System.out.println(filme.calcularCusto());
        filme.darPlay();
        filme.realizarDownload();

        System.out.println();

        musica.exibirDetalhes();
        System.out.println(musica.calcularCusto());
        musica.darPlay();

        processarPlayer(filme);
        processarPlayer(musica);
    }

    public static void processarPlayer(Reproduzivel item){
        item.darPlay();
    };
}