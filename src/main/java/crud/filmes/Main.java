package crud.filmes;

import crud.filmes.controller.FilmeController;
import crud.filmes.model.Filme;
import crud.filmes.model.FilmeDto;

import java.util.Scanner;
import javax.swing.JOptionPane;

public class Main {

    public static void main(String[] args) throws Exception {
        Scanner leitor = new Scanner(System.in);

        FilmeController filmes = new FilmeController();

        String id = "0";
        String nome = "", descricao = "", url = "", genero = "";
        Filme aux;

        int menu;

        do {
            System.out.println("BEM VINDO AO SISTEMA DE CADASTRO DE FILME: ");
            System.out.println("-------------------------------------------");
            System.out.println("> 0. SAIR DO SISTEMA");
            System.out.println("> 1. CRIAR FILME");
            System.out.println("> 2. ALTERAR NOME DO FILME");
            System.out.println("> 3. EXCLUIR FILME");
            System.out.println("> 4. PEGAR UM FILME");
            System.out.println("> 5. LISTAR FILMES");
            System.out.println();
            System.out.println("---------------------------------------------");
            System.out.println("SELECIONE UMA OPCAO: ");
            menu = leitor.nextInt();

            switch (menu) {
                case 0:
                    System.out.println("OBRIGADA POR ACESSAR O SISTEMA, ATE A PROXIMA!!");
                    break;
                case 1:
                    id = JOptionPane.showInputDialog("Informe o Id do filme: ");
                    System.out.println("Id do filme: " + id);
                    nome = JOptionPane.showInputDialog("Informe o nome do filme que deseja criar: ");
                    System.out.println("Nome do filme: " + nome);
                    descricao = JOptionPane.showInputDialog("Informe a descricao do filme: ");
                    System.out.println("Descricao do filme: " + descricao);
                    url = JOptionPane.showInputDialog("Informe a URL do filme: ");
                    System.out.println("URL do filme: " + url);
                    genero = JOptionPane.showInputDialog("Informe o Genero do filme: ").toUpperCase();
                    System.out.println("Genero do filme: " + genero);

                    try {
                        FilmeDto criarfilme = new FilmeDto(id, nome, descricao, genero, url);
                        filmes.Criar(criarfilme);
                    }catch(IllegalArgumentException e) {
                        JOptionPane.showMessageDialog(null, "Informacao invalida, esse genero nao existe!");
                    }
                    break;

                case 2:
                    try {
                        id = JOptionPane.showInputDialog("Id do filme que deseja alterar");
                        filmes.alterar(id);
                    }catch(IllegalArgumentException e) {
                        JOptionPane.showMessageDialog(null, " O Id nao foi encontrado!");

                    }
                    break;
                case 3:
                    id = JOptionPane.showInputDialog("Id do filme que deseja excluir");
                    filmes.excluir(new FilmeDto(id));
                    break;
                case 4:
                    try {
                        id = JOptionPane.showInputDialog("Id do filme que deseja buscar");
                        aux = filmes.PegarUm(new FilmeDto(id));
                        System.out.println(aux);
                    }catch(IllegalArgumentException e) {
                        JOptionPane.showMessageDialog(null, " O Id nao foi encontrado!");

                    }
                    break;
                case 5:
                    filmes.listar();
                    break;
                default:
                    System.out.println("OPCAO INVALIDA DIGITE NOVAMENTE: ");
            }
        } while (menu != 0);
        leitor.close();

    }
}
