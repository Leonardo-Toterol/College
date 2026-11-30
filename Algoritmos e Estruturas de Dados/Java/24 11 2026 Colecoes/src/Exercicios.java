import java.sql.SQLOutput;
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
}
