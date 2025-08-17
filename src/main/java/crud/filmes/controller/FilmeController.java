package crud.filmes.controller;

import crud.filmes.model.Filme;
import crud.filmes.model.FilmeDto;
import crud.filmes.service.FilmeService;

import java.awt.HeadlessException;
import java.io.IOException;


public class FilmeController {

    FilmeService servico = new FilmeService();
    FilmeDto filmedto = new FilmeDto();
    Filme filme = new Filme();


    public  FilmeController() throws IOException {

    }

    // METODO CRIAR RECEBE UM OBJETO DA CLASSE FILME E IMPRIME UMA MESAGEM;
    public void Criar(FilmeDto filmedto) throws HeadlessException, Exception {

        servico.Criar(filmedto);
    }

    // METODO ALTERAR RECEBE UM OBJETO DA CLASSE FILME E IMPRIME UMA MENSAGEM;
    public void alterar(String id) throws Exception {

        servico.alterar(new FilmeDto(id));
    }

    // METODO EXCLUIR RECEBE UM OBJETO DA CLASSEE FILME E IMPRIME UMA MENSAGEM;
    public void excluir(FilmeDto filmedto) {

        servico.excluir(filmedto);
    }

    // METODO PEGAR UM RECEBE UM OBJETO DA CLASSE FILME E IMPRIME UMA MENSAGEM;
    public Filme PegarUm(FilmeDto filmedto) throws Exception {

        return servico.PegarUm(filmedto);
    }

    // METODO LISTAR RECEBE UM OBJETO DA CLASSE FILME E IMPRIME UMA MENSAGEM;
    public void listar() {

        servico.listar();
    }

}
