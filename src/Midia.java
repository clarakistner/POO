public abstract class Midia {

    private String titulo;
    private int duracaoMinutos;

    public Midia(int duracaoMinutos, String titulo) {
        this.duracaoMinutos = duracaoMinutos;
        this.titulo = titulo;
    }

    public String getTitulo() {
        return titulo;
    }

    public void setTitulo(String titulo) {
        this.titulo = titulo;
    }

    public int getDuracaoMinutos() {
        return duracaoMinutos;
    }

    public void setDuracaoMinutos(int duracaoMinutos) {
        this.duracaoMinutos = duracaoMinutos;
    }

    public void exibirDetalhes(){
        System.out.println("Título: " + titulo );
    }

    abstract double calcularCusto();



}
