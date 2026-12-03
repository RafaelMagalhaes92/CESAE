package FichasPraticas.Po06;

public class Livro {
    private String titulo;
    private String autor;
    private String categoria;
    private int numeroPaginas;
    private String isbn;

    /**
     * Método construtor de <b>Livro</b>
     * @param titulo Título do <b>Livro</b>
     * @param autor Autor/Autores do <b>Livro</b>
     * @param categoria Categoria do <b>Livro</b> (ex: Drama, Ficção, Aventura)
     * @param numeroPaginas Número de Páginas do <b>Livro</b>
     * @param isbn ISBN do <b>Livro</b> (10 ou 13 dígitos)
     */
    public Livro(String titulo, String autor, String categoria, int numeroPaginas, String isbn) {
        this.titulo = titulo;
        this.autor = autor;
        this.categoria = categoria;
        this.numeroPaginas = numeroPaginas;
        this.isbn = isbn;
    }

    public void exibirDetalhes(){
        System.out.println(this.titulo);
        System.out.println(this.autor);
        System.out.println(this.categoria);
        System.out.println(this.numeroPaginas);
        System.out.println(this.isbn);

    }
}
