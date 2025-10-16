package org.example;

import java.util.InputMismatchException;
import java.util.Scanner;

public class MainBiblioteca {
    private static final BibliotecaManager manager = new BibliotecaManager("biblioteca.xml");
    private static final Scanner scanner = new Scanner(System.in);
    private static Biblioteca biblioteca;

    public static void main(String[] args) {
        biblioteca = manager.carregar();
        System.out.println("Bem-Vindo ao Gerenciador de java.biblioteca!");
        System.out.println(biblioteca.getLivros().size() + " livro(s) carregado(s)");

        int opcao = 0;
        while(opcao != 3){
            exibirMenu();
            try{
                opcao = scanner.nextInt();
                switch (opcao){
                    case 1: adicionarLivro(); break;
                    case 2: listarLivros(); break;
                    case 3: System.out.println("Salvando e saindo..."); break;
                    default: System.out.println("Opção inválida!");break;
                }
            }catch (InputMismatchException e){
                System.out.println("Erro: Por favor, digite u, número.");
                scanner.nextLine();
            }
        }

        manager.salvar(biblioteca);
        System.out.println("Java.biblioteca salva em 'biblioteca.xml'. Até mais!");
        scanner.close();
    }

    private static void exibirMenu(){
        System.out.println("\n--- Menu ---");
        System.out.println("1. Adicionar novo livro");
        System.out.println("2. Listar todos os livros");
        System.out.println("3. Sair e Salvar");
        System.out.println("Escolha uma opção:");
    }

    private static void adicionarLivro(){
        System.out.println("\n--- Adicionar Java.Livro ---");
        try {
            System.out.println("Titulo: ");
            String titulo = scanner.nextLine();
            System.out.println("Autor: ");
            String autor = scanner.nextLine();
            System.out.println("Ano de Publicação: ");
            int ano = scanner.nextInt();
            scanner.nextLine();

            biblioteca.getLivros().add(new Livro(titulo, autor, ano));
            System.out.println("Java.Livro adicionado com sucesso!");

        }catch (InputMismatchException e){
            System.out.println("Erro: O ano deve ser um número.");
            scanner.nextLine();
        }
    }
    private static void listarLivros(){
        System.out.println("\n--- Livros na Java.biblioteca ---");
        if(biblioteca.getLivros().isEmpty()){
            System.out.println("Nenhym livro cadastrado");
        }else {
            biblioteca.getLivros().forEach(System.out::println);
        }
    }
}