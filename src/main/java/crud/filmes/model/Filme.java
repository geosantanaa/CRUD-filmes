package crud.filmes.model;

public class Filme {
    private Integer id;
    private String nome;
    private String descricao;
    private String url;
    private Genero genero;

    public Filme() {

    }

    public Filme(String nome) {
        this.nome = nome;
    }

    public Filme(Integer id, String nome, String descricao, String url, Genero genero) {
        this.id = id;
        this.nome = nome;
        this.descricao = descricao;
        this.url = url;
        this.genero = genero;
    }

    public Integer getId() {
        return id;
    }

    public void setId(Integer id) {
        this.id = id;
    }

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public String getDescricao() {
        return descricao;
    }

    public void setDescricao(String descricao) {
        this.descricao = descricao;
    }

    public String getUrl() {
        return url;
    }

    public void setUrl(String url) {
        this.url = url;
    }

    public Genero getGenero() {
        return genero;
    }

    public void setGenero(Genero genero) {
        this.genero = genero;
    }

    @Override
    public String toString() {
        return "Filme [id=" + id + ", nome=" + nome + ", descricao=" + descricao + ", url=" + url + ", genero=" + genero
                + "]";
    }

}
