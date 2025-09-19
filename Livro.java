
package aula1809;

public class Livro {
    private String titulo;
    private int ano_pub;
    private Autor autor;
    private Genero genero;

    public String getTitulo() {
        return titulo;
    }

    public void setTitulo(String titulo) {
        this.titulo = titulo;
    }

    public int getAno_pub() {
        return ano_pub;
    }

    public void setAno_pub(int ano_pub) {
        this.ano_pub = ano_pub;
    }

    public Autor getAutor() {
        return autor;
    }

    public void setAutor(Autor autor) {
        this.autor = autor;
    }

    public Genero getGenero() {
        return genero;
    }

    public void setGenero(Genero genero) {
        this.genero = genero;
    }
    
    public void imprimirInfos(){
        System.out.println("Titulo: " + getTitulo());
        System.out.println("Ano de publicação: " + getAno_pub());
        System.out.println("Autor: " + getAutor().getNome());
        System.out.println("Gênero: " + getGenero().getNome());
        System.out.println("Descrição: " + getGenero().getDesc());
    }
    
}
