import java.sql.Array;
import java.sql.SQLOutput;
import java.util.*;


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

    public static void exercicio5(){

        Scanner scanner = new Scanner(System.in);

        Map<String, Set<String>> eventos = new HashMap<>();

        eventos.put("Balonismo", new HashSet<>());
        eventos.put("Olimpiada", new HashSet<>());

        eventos.get("Balonismo").add("Leonardo");
        eventos.get("Balonismo").add("Lucas");
        eventos.get("Olimpiada").add("Leonardo");


        int cont = 0;

        for (String pessoa : eventos.keySet()){
            System.out.println(pessoa + " " + eventos.get(pessoa));
        }

        Map<String, Integer> inscricoes = new HashMap<>();

        for (Set<String> participantes : eventos.values()) {
            for (String participante : participantes) {
                inscricoes.put(participante, inscricoes.getOrDefault(participante, 0) + 1);
            }
        }

        for (String participante : inscricoes.keySet()) {
            System.out.println(participante + " está inscrito em "
                    + inscricoes.get(participante) + " eventos.");
        }
    }

    public static void exercicio6(){

        HashMap<Integer, String> estoque = new HashMap<>();

        Scanner scanner = new Scanner(System.in);

        System.out.println("Qual o nome do produto? ");
        String produto = scanner.nextLine();

        System.out.println("Qual o código dele? ");
        int codigo = scanner.nextInt();

        estoque.put(codigo, produto);
        estoque.put(2, "Arroz");
        estoque.put(3, "Banana");

        scanner.nextLine();
        System.out.println("Qual produto quer consultar? ");
        String produto2 = scanner.nextLine();

        if (estoque.containsValue(produto2)){
            System.out.println("Tem");
        }
        else {
            System.out.println("Não tem");
        }

        System.out.println("Qual código quer remover? ");
        int codigo2 = scanner.nextInt();

        estoque.remove(codigo2);
        estoque.put(2, "Maça");

        for (int produto3 : estoque.keySet()){
            System.out.println(estoque.get(produto3));
        }
    }
}
