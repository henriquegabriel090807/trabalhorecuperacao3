import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner entrada = new Scanner(System.in);
        Produto[] estoque = new Produto[3];

        for (int i = 0; i < estoque.length; i++) {
            System.out.println("\nCadastro do produto " + (i + 1));
            System.out.print("Nome: ");
            String nome = entrada.nextLine();

            System.out.print("Quantidade em estoque: ");
            int quantidade = entrada.nextInt();

            while (quantidade < 0) {
                System.out.print("A quantidade não pode ser negativa. Informe novamente: ");
                quantidade = entrada.nextInt();
            }

            entrada.nextLine();
            estoque[i] = new Produto(nome, quantidade);
        }

        int totalUnidades = 0;
        int totalReposicao = 0;

        System.out.println("\n--- Relatório do estoque ---");

        for (int i = 0; i < estoque.length; i++) {
            System.out.println("\nProduto: " + estoque[i].getNome());
            System.out.println("Quantidade disponível: " + estoque[i].getQuantidade());

            if (estoque[i].precisaReposicao()) {
                System.out.println("Situação: precisa de reposição.");
                totalReposicao++;
            } else {
                System.out.println("Situação: estoque OK.");
            }

            totalUnidades += estoque[i].getQuantidade();
        }

        System.out.println("\nTotal de unidades em estoque: " + totalUnidades);
        System.out.println("Produtos que precisam de reposição: " + totalReposicao);

        entrada.close();
    }
}
