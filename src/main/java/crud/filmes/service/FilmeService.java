package crud.filmes.service;

import crud.filmes.exception.FilmeValidator;
import crud.filmes.model.Filme;
import crud.filmes.model.FilmeDto;
import crud.filmes.model.Genero;

import java.awt.HeadlessException;
import java.io.File;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;
import javax.swing.JOptionPane;

public class FilmeService {

    FilmeValidator validacao = new FilmeValidator();
    static Scanner leitor = new Scanner(System.in);

    private static List<Filme> bancoDeFilmes = new ArrayList<>();
    private static JsonService json = new JsonService();

    public  FilmeService() throws IOException {
        Filme[] lerJson = json.objeto(new File ("banco/Filmes.json"), Filme[].class);
        for(Filme adiciona : lerJson) {
            bancoDeFilmes.add(adiciona);
        }
    }

    //METODO CRIAR
    public void Criar(FilmeDto filmedto) throws HeadlessException, Exception {

        try {
            validacao.validar(filmedto);
            Filme filme = new Filme();
            filme.setNome(filmedto.getNome());
            filme.setId(Integer.parseInt(filmedto.getId()));
            filme.setGenero(Genero.valueOf(filmedto.getGenero()));
            filme.setDescricao(filmedto.getDescricao());
            filme.setUrl(filmedto.getUrl());
            bancoDeFilmes.add(filme);
            JOptionPane.showMessageDialog(null, "Filme criado com sucesso!!!");

            json.jsonFormatado(new File("banco/Filmes.json"), bancoDeFilmes);

        } catch (Exception e) {
            JOptionPane.showMessageDialog(null, e.getMessage());
            JOptionPane.showMessageDialog(null, "O filme n�o foi criado, tente novamente!!");

        }


    }

    // METODO ALTERAR
    public void alterar(FilmeDto filmedto) throws IOException {

        FilmeValidator validacao = new FilmeValidator();
        int menu = 0;
        Filme filme = PegarUm(filmedto);

        do {
            System.out.println("-------------------------------------------");
            System.out.println("O que deseja alterar? ");
            System.out.println("> 0. FECHAR MENU");
            System.out.println("> 1. NOME");
            System.out.println("> 2. DESCRI��O");
            System.out.println("> 3. URL");
            System.out.println("> 4. G�NERO");
            menu = leitor.nextInt();

            switch (menu) {
                case 0:
                    System.out.println("VOC� SAIU DO MENU ALTERAR \n");
                    break;
                case 1:
                    try {
                        String nome = JOptionPane.showInputDialog("Nome do novo filme");
                        validacao.validarNome(nome);
                        filme.setNome(nome);
                        JOptionPane.showMessageDialog(null, "altera��o feita com sucesso!");
                    } catch (Exception e) {
                        JOptionPane.showMessageDialog(null, e.getMessage());
                    }
                    break;
                case 2:
                    try {
                        String descricao = JOptionPane.showInputDialog(" Nova descri��o do filme: ");
                        validacao.validarDescricao(descricao);
                        filme.setDescricao(descricao);
                        JOptionPane.showMessageDialog(null, "altera��o feita com sucesso!");
                    } catch (Exception e) {
                        JOptionPane.showMessageDialog(null, e.getMessage());
                    }
                    break;
                case 3:
                    try {
                        String Url = JOptionPane.showInputDialog("Nova URL do filme");
                        validacao.validarUrl(Url);
                        filme.setUrl(Url);
                        JOptionPane.showMessageDialog(null, "altera��o feita com sucesso!");
                    } catch (Exception e) {
                        JOptionPane.showMessageDialog(null, e.getMessage());
                    }
                    break;
                case 4:
                    try {
                        String genero = JOptionPane.showInputDialog("Novo genero do filme").toUpperCase();
                        validacao.validarGenero(genero);
                        filme.setGenero(Genero.valueOf(genero));
                        JOptionPane.showMessageDialog(null, "alteracao feita com sucesso!");
                    }catch(IllegalArgumentException e) {
                        JOptionPane.showMessageDialog(null, "Informacao invalida, esse genero nao existe!");
                    } catch (Exception e) {
                        JOptionPane.showMessageDialog(null, e.getMessage());
                    }
                    break;
                default:
                    System.out.println("Informacao invalida!");
            }

        } while (menu != 0);
        json.jsonFormatado(new File("banco/Filmes.json"), bancoDeFilmes);

    }

    // METODO EXCLUIR
    public void excluir(FilmeDto filmedto) {

        try {
            validacao.validarId(filmedto.getId());
            Filme aux = PegarUm(filmedto);
            bancoDeFilmes.remove(aux);
            JOptionPane.showMessageDialog(null, "O id nao foi encontrado");
        }catch(IllegalArgumentException e) {
            JOptionPane.showMessageDialog(null, "O id nao foi encontrado");
        } catch (Exception e) {
            e.printStackTrace();
        }


    }

    // METODO PEGAR UM
    public Filme PegarUm(FilmeDto filmedto) throws IllegalArgumentException{

        Filme filme = new Filme();
        filme.setId(Integer.parseInt(filmedto.getId()));

        for (Filme buscar : bancoDeFilmes) {
            if (buscar.equals(filme)) {
                return buscar;
            }
        }

        throw new IllegalArgumentException("O id nao foi encontrado!");
    }

    // METODO LISTAR
    public void listar() {

        System.out.println(bancoDeFilmes);
    }

}
