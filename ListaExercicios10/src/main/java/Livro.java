
public class Livro {
    private String titulo;
    private String autor;
    private String genero;
    private int numeroPaginas;
    private String editora;

    public Livro(String titulo, String autor, String genero, int numeroPaginas, String editora) {
        this.titulo = titulo;
        this.autor = autor;
        this.genero = genero;
        this.numeroPaginas = numeroPaginas;
        this.editora = editora;
    }

    public String getTitulo() {
        return titulo;
    }
    public void setTitulo(String titulo) {
        this.titulo = titulo;
    }

    public String getAutor() {
        return autor;
    }
    public void setAutor(String autor) {
        this.autor = autor;
    }

    public String getGenero() {
        return genero;
    }
    public void setGenero(String genero) {
        this.genero = genero;
    }

    public int getNumeroPaginas() {
        return numeroPaginas;
    }
    public void setNumeroPaginas(int numeroPaginas) {
        this.numeroPaginas = numeroPaginas;
    }

    public String getEditora() {
        return editora;
    }
    public void setEditora(String editora) {
        this.editora = editora;
    }

    public void serLido() {
        System.out.println("Lendo o livro: " + titulo);
    }
    public void serEmprestado() {
        System.out.println("O livro '" + titulo + "' foi emprestado.");
    }
    public void serAberto() {
        System.out.println("O livro foi aberto.");
    }
    public void serFechado() {
        System.out.println("O livro foi fechado.");
    }
    public void serGuardado() {
        System.out.println("O livro foi guardado na estante.");
    }


}
