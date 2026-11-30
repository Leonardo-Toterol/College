import java.sql.SQLOutput;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Scanner;
import java.util.Set;


public class Exercicios {



    public static void exercicio1(){

        HashSet<String> alunos = new HashSet<>();

        alunos.add("Lucas");
        alunos.add("Leonardo");
        alunos.add("João");
        alunos.add("Julia");
        alunos.add("Ramon");



        for (String aluno : alunos){
            System.out.println(aluno);
        }

        if (alunos.contains("Rafael")){
            System.out.println("Tem");
        }
        else {
            System.out.println("Não tem");
        }

        alunos.remove("joão");

        System.out.println("Total " + alunos.size());

        if (alunos.add("Lucas")){
            System.out.println("Aluno adicionado.");
        }
        else {
            System.out.println("Aluno já existe.");
        }
    }

    public static void exercicio2(){

        Scanner scanner = new Scanner(System.in);

        System.out.println("digite uma frase: ");
        String frase = scanner.nextLine();

        String[] palavras = frase.split(" ");

        Set<String> listaPalavras = new HashSet<>();

        for (String palavra : palavras){
            listaPalavras.add(palavra);
        }

        for (String palavra : listaPalavras){
            System.out.println(palavra);
        }

        System.out.println("Total de palavras: " + listaPalavras.size());
    }

    public static void exercicio3(){

        HashMap<String, String> agenda = new HashMap<>();

        Scanner scanner = new Scanner(System.in);

        System.out.println("Qual o nome? ");
        String nome = scanner.nextLine();

        System.out.println("Qual o telefone? ");
        String telefone = scanner.nextLine();

        agenda.put(nome, telefone);

        agenda.put("Roberto", "123456");
        agenda.put("Rafael", "1234");

        System.out.println("Telefone: " + agenda.get(nome));

        agenda.put(nome, "12345");

        agenda.remove(nome);

        int cont = 0;

        for (String contato : agenda.keySet()){
            System.out.println(contato + " " + agenda.get(contato));
            cont++;
        }
        System.out.println("Há " + cont + " contatos cadastrados.");

    }

    public static void exercicio4(){

        HashMap<String, String> dicionario = new HashMap<>();

        Scanner scanner = new Scanner(System.in);

        System.out.println("Qual a palavra?");
        String palavra = scanner.nextLine();

        System.out.println("Qual a tradução? ");
        String traducao = scanner.nextLine();

        dicionario.put(palavra,traducao);

        System.out.println(dicionario.get("casa"));

        dicionario.put("banco", "bank");
        dicionario.put("aviao", "plane");

        int cont = 0;

        for (String palavras : dicionario.keySet()){
            System.out.println(palavras + " " + dicionario.get(palavras));
            cont++;
        }

        dicionario.remove("casa");

        System.out.println("Há " + (cont-1) + " palavras cadastradas.");
    }
}
