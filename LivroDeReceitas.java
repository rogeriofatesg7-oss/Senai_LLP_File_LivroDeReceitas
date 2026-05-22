import java.util.Scanner;
import java.io.FileOutputStream;

public class LivroDeReceitas {

    public static void main(String[] args) throws Exception {

        Scanner ler = new Scanner(System.in);

        System.out.print("Nome da receita: ");
        String nomeReceita = ler.nextLine();

        String ingredientes = "";
        int numIngrediente = 1;

        System.out.println("\n-- Ingredientes (deixe o nome em branco para parar) --");

        while (true) {
            System.out.print("Ingrediente " + numIngrediente + " - Descrição: ");
            String descricao = ler.nextLine();

            if (descricao.isEmpty()) break;

            System.out.print("Ingrediente " + numIngrediente + " - Quantidade: ");
            String quantidade = ler.nextLine();

            ingredientes += numIngrediente + ". " + descricao + " - " + quantidade + "\n";
            numIngrediente++;
        }

        String instrucoes = "";
        int numPasso = 1;

        System.out.println("\n-- Instruções (deixe em branco para parar) --");

        while (true) {
            System.out.print("Passo " + numPasso + ": ");
            String passo = ler.nextLine();

            if (passo.isEmpty()) break;

            instrucoes += numPasso + ". " + passo + "\n";
            numPasso++;
        }

        String conteudo = nomeReceita + "\n\n" + ingredientes + "\n" + instrucoes;

        FileOutputStream arquivo = new FileOutputStream(nomeReceita + ".txt");
        arquivo.write(conteudo.getBytes());
        arquivo.close();

        ler.close();

        System.out.println("\nReceita salva em: " + nomeReceita + ".txt");
    }
}
