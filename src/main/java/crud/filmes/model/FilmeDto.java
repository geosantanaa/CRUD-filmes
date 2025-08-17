package crud.filmes.model;

public class FilmeDto {
    private String id;
    private String nome;
    private String descricao;
    private String url;
    private String genero;

    public FilmeDto() {

    }

    public FilmeDto(String nome) {
        this.nome = nome;
    }

    public FilmeDto(String id, String nome, String descricao, String url, String genero) {
        this.id = id;
        this.nome = nome;
        this.descricao = descricao;
        this.url = url;
        this.genero = genero;
    }

    public String getId() {
        return id;
    }

    public void setId(String id) {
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

    public String getGenero() {
        return genero;
    }

    public void setGenero(String genero) {
        this.genero = genero;
    }

    @Override
    public String toString() {
        return "Filme [id=" + id + ", nome=" + nome + ", descricao=" + descricao + ", url=" + url + ", genero=" + genero
                + "]";
    }

}
