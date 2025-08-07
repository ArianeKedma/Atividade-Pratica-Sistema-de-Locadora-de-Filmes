package org.example;

import org.example.dao.AluguelDAO;
import org.example.dao.ClienteDAO;
import org.example.dao.Conexao;
import org.example.dao.FilmeDAO;
import org.example.models.Aluguel;
import org.example.models.AluguelDevolucao;
import org.example.models.Cliente;
import org.example.models.Filme;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class Main {
    static Scanner SC = new Scanner(System.in);

    public static void main(String[] args) {
        inicio();
    }

    public static void inicio(){

        boolean sair = false;

        System.out.println("===============MENU===============");
        System.out.println("1 - Cadastrar Cliente");
        System.out.println("2 - Cadastrar Filme");
        System.out.println("3 - Realizar Aluguel");
        System.out.println("4 - Devolver Filme");
        System.out.println("5 - Listar todos os clientes");
        System.out.println("6 - Listar todos os filmes");
        System.out.println("7 - Listar todos os aluguéis");
        System.out.println("8 - Listar aluguéis pendentes");
        System.out.println("9 - Listar filmes por clientes");
        System.out.println("10 - Listar clientes por filmes");
        System.out.println("0 - Sair");

        int opcao = SC.nextInt();
        SC.nextLine();

        switch (opcao){
            case 1: { cadastrarCliente();
                break;
            }
            case 2: {
                cadastrarFilme();
                break;
            }
            case 3: {
                alugarFilme();
                break;
            }
            case 4: {
                devolverFilme();
                break;
            }
            case 5: {
                listarTodosClientes();
                break;
            }
            case 6: {
                listarTodosFilmes();
                break;
            }
            case 0: {
                sair = true;
                break;
            }
        }
        if(!sair){
            inicio();
        }
    }
    public static void cadastrarCliente(){

        System.out.println("Digite o nome do cliente: ");
        String nome = SC.nextLine();

        System.out.println("Digite o email do cliente: ");
        String email = SC.nextLine();

        Cliente cliente = new Cliente(nome, email);

        ClienteDAO dao = new ClienteDAO();

        dao.cadastrarCliente(cliente);
    }

    public static void cadastrarFilme(){

        System.out.println("Digite o título do filme: ");
        String titulo = SC.nextLine();

        System.out.println("Digite o gênero do filme: ");
        String genero = SC.nextLine();

        System.out.println("Digite o ano de laçamento do filme: ");
        int anoLancamento = SC.nextInt();

        Filme filme = new Filme(titulo, genero, anoLancamento);

        FilmeDAO dao = new FilmeDAO();

        dao.cadastrarFilme(filme);
    }

    public static void alugarFilme(){

        ClienteDAO clientedao = new ClienteDAO();
        List<Cliente> clientes = clientedao.listarClientes();

        for(Cliente cliente: clientes){
            System.out.println("Id: " + cliente.getId() + " Nome: " + cliente.getNome() + " Email: " + cliente.getEmail());
        }

        System.out.println("Digite o id do cliente que irá fazer a locação: ");
        int clienteId = SC.nextInt();
        SC.nextLine();

        FilmeDAO filmedao = new FilmeDAO();

        List<Filme> filmes = filmedao.listarFilmes();

        for(Filme filme: filmes) {
            System.out.println("Id " + filme.getId() + " Titulo: " + filme.getTitulo() + " Gênero: " + filme.getGenero());
        }

        System.out.println("Digite o id do filme que será alugado: ");
        int filmeId = SC.nextInt();
        SC.nextLine();

        LocalDate data = LocalDate.now();

        Aluguel aluguel = new Aluguel(clienteId, filmeId, data, null);

        AluguelDAO alugueldao = new AluguelDAO();

        alugueldao.cadastrarAluguel(aluguel);
    }

    public static void devolverFilme(){

        AluguelDAO aluguelDAO = new AluguelDAO();

        List<AluguelDevolucao> devolucoes = aluguelDAO.listarAlugueisDevolucoes();

        for(AluguelDevolucao devolucao : devolucoes){
            System.out.println("==================================================");
            System.out.println("Id Aluguel: " + devolucao.getId() + "\n Título Filme: " + devolucao.getTituloFilme() + "\n Cliente: " + devolucao.getClienteNome() + "\n Data Aluguel: " + devolucao.getAluguel());
            System.out.println("==================================================");
        }

        System.out.println("Digite o id do Aluguel que deseja devolver: ");
        int idAluguel = SC.nextInt();
        SC.nextLine();
    }
    public static void listarTodosClientes() {
        List<Cliente> list = ClienteDAO.listarTodosClientes();
        for (Cliente c : list) {
            System.out.println(c);
        }
    }
    public static void listarTodosFilmes(){
        List<Filme> filmeList = FilmeDAO.listarTodosFilmes();
        for (Filme f : filmeList) {
            System.out.println(f);
        }
    }



}