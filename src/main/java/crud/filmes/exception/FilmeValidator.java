package crud.filmes.exception;

import crud.filmes.model.FilmeDto;

public class FilmeValidator {

    FilmeDto filmedto = new FilmeDto();


    public boolean validar(FilmeDto filmedto) throws Exception {
        if(filmedto.getId() == "0"){
            throw new Exception("Erro, informe o id do filme que deseja excluir");
        }if(filmedto.getNome() == null  || filmedto.getNome().isEmpty()) {
            throw new Exception("Erro, o nome � obrigat�rio!!");

        }if(filmedto.getDescricao().length() > 500){
            throw new Exception("Erro, a descri��o n�o � compativel com o formato!!");

        }if(filmedto.getGenero().toString().length() < 4 || filmedto.getGenero().toString().length() >20) {
            throw new Exception("Erro, o genero n�o � compativel com o formato!!");

        }if(filmedto.getUrl() == null || filmedto.getNome().isEmpty()) {
            throw new Exception("Erro, a URL � obrigat�rio!!");
        }
        return true;


    }

    public boolean validarId(String id) throws Exception {
        if (id == "0") {
            throw new Exception("ERRO, o id � obrigat�rio!!");
        }
        return true;

    }

    public boolean validarNome(String nome) throws Exception  {
        if (nome == null || nome.isEmpty()) {
            throw new Exception("ERRO, o nome � obrigat�rio!!");
        }

        return true;
    }

    public boolean validarDescricao(String descricao) throws Exception {
        if (descricao.length() > 500) {
            throw new Exception ("ERRO, a descri��o � obrigat�ria!!");
        }
        return true;
    }

    public boolean validarGenero(String genero) throws Exception {
        if (genero.toString().length() < 4 || genero.toString().length() > 20) {
            throw new Exception ("ERRO, o g�nero � obrigat�rio!!");
        }
        return true;
    }

    public boolean validarUrl(String url) throws Exception {
        if (url == null || url.isEmpty()) {
            throw new Exception("ERRO, a URL � obrigat�ria!!");
        }
        return true;


    }

    public boolean validacao(FilmeDto filmedto) throws Exception {
        if (validarNome(filmedto.getNome()) == false) {
            return false;
        }
        if (validarDescricao(filmedto.getDescricao()) == false) {
            return false;
        }
        if (validarGenero(filmedto.getGenero()) == false) {
            return false;
        }
        if (validarUrl(filmedto.getUrl()) == false) {
            return false;
        }
        return true;
    }
}
