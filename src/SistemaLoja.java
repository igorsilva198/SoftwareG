import java.time.LocalDate;
import java.util.*;

public class SistemaLoja {
    private static LocalDate hoje;
    private static List<Produto> produtos = new ArrayList<>();
    private static List<ClienteFiado> clientes = new ArrayList<>();
    private static List<Venda> vendas = new ArrayList<>();
    private static Scanner sc = new Scanner(System.in);

    public static void main(String[] args) {
        while (true) {
            System.out.println("\n1. Cadastrar produto");
            System.out.println("2. Listar produtos");
            System.out.println("3. Alterar preço de produto");
            System.out.println("4. Registrar fiado");
            System.out.println("5. Ver fiados");
            System.out.println("6. Registrar pagamento");
            System.out.println("7. Excluir produto");
            System.out.println("8. Registrar venda");
            System.out.println("9. Ver vendas do dia");
            System.out.println("0. Sair");

            int opcao = sc.nextInt();
            sc.nextLine(); // limpar buffer

            switch (opcao) {
                case 1 -> cadastrarProduto();
                case 2 -> listarProdutos();
                case 3 -> alterarPreco();
                case 4 -> registrarFiado();
                case 5 -> verFiados();
                case 6 -> registrarPagamento();
                case 7 -> excluirProduto();
                case 8 -> registrarVenda();
                case 9 -> verVendasDoDia();
                case 0 -> System.exit(0);
                default -> System.out.println("Opção inválida!");
            }
        }
    }

    private static void cadastrarProduto() {
        System.out.print("Nome do produto: ");
        String nome = sc.nextLine();
        System.out.print("Preço: ");
        double preco = sc.nextDouble();
        produtos.add(new Produto(nome, preco));
        System.out.println("Produto cadastrado!");
    }

    private static void listarProdutos() {
        System.out.println("Produtos:");
        for (Produto p : produtos) {
            System.out.println(p);
        }
    }

    private static void alterarPreco() {
        listarProdutos();
        System.out.print("Nome do produto para alterar: ");
        String nome = sc.nextLine();
        for (Produto p : produtos) {
            if (p.getNome().equalsIgnoreCase(nome)) {
                System.out.print("Novo preço: ");
                double novoPreco = sc.nextDouble();
                p.setPreco(novoPreco);
                System.out.println("Preço atualizado!");
                return;
            }
        }
        System.out.println("Produto não encontrado.");
    }

    private static void registrarFiado() {
        System.out.print("Nome do cliente: ");
        String nomeCliente = sc.nextLine();
        ClienteFiado cliente = buscarOuCriarCliente(nomeCliente);

        listarProdutos();
        System.out.print("Nome do produto comprado no fiado: ");
        String nomeProduto = sc.nextLine();

        for (Produto p : produtos) {
            if (p.getNome().equalsIgnoreCase(nomeProduto)) {
                cliente.adicionarProduto(p);
                System.out.println("Produto registrado no fiado.");
                return;
            }
        }
        System.out.println("Produto não encontrado.");
    }

    private static ClienteFiado buscarOuCriarCliente(String nome) {
        for (ClienteFiado c : clientes) {
            if (c.getNome().equalsIgnoreCase(nome)) {
                return c;
            }
        }
        ClienteFiado novo = new ClienteFiado(nome);
        clientes.add(novo);
        return novo;
    }

    private static void verFiados() {
        System.out.println("Clientes com fiado:");
        for (ClienteFiado c : clientes) {
            System.out.println(c);
        }
    }

    private static void registrarPagamento() {
        System.out.print("Nome do cliente: ");
        String nome = sc.nextLine();
        for (ClienteFiado c : clientes) {
            if (c.getNome().equalsIgnoreCase(nome)) {
                System.out.print("Valor pago: ");
                double valor = sc.nextDouble();
                c.pagarFiado(valor);
                System.out.println("Pagamento registrado.");
                return;
            }
        }
        System.out.println("Cliente não encontrado.");
    }
    private static void excluirProduto() {
        listarProdutos();
        System.out.print("Nome do produto a excluir: ");
        String nome = sc.nextLine();
        Iterator<Produto> it = produtos.iterator();

        while (it.hasNext()) {
            Produto p = it.next();
            if (p.getNome().equalsIgnoreCase(nome)) {
                it.remove();
                System.out.println("Produto removido!");
                return;
            }
        }
        System.out.println("Produto não encontrado.");
    }
    private static void registrarVenda() {
        listarProdutos();
        System.out.print("Nome do produto vendido: ");
        String nomeProduto = sc.nextLine();
        Produto produtoSelecionado = null;

        for (Produto p : produtos) {
            if (p.getNome().equalsIgnoreCase(nomeProduto)) {
                produtoSelecionado = p;
                break;
            }
        }

        if (produtoSelecionado == null) {
            System.out.println("Produto não encontrado.");
            return;
        }

        System.out.print("Quantidade vendida: ");
        int quantidade = sc.nextInt();
        sc.nextLine(); // limpar buffer

        System.out.println("Forma de pagamento:");
        System.out.println("1 - Pix");
        System.out.println("2 - Cartão de Crédito");
        System.out.println("3 - Cartão de Débito");
        System.out.println("4 - Dinheiro");

        int opcaoPagamento = sc.nextInt();
        sc.nextLine(); // limpar buffer novamente

        String formaPagamento = switch (opcaoPagamento) {
            case 1 -> "Pix";
            case 2 -> "Cartão de Crédito";
            case 3 -> "Cartão de Débito";
            case 4 -> "Dinheiro";
            default -> "Desconhecido";
        };

        Venda venda = new Venda(produtoSelecionado, quantidade, formaPagamento);
        vendas.add(venda);

        System.out.println("Venda registrada: " + venda);
    }

    private static void verVendasDoDia() {
        LocalDate hoje = LocalDate.now();
        double totalDia = 0;

        System.out.println("\n--- Vendas de " + hoje + " ---");

        for (Venda v : vendas) {
            if (v.getData().equals(hoje)) {
                System.out.println(v);
                totalDia += v.getTotal();
            }
        }

        System.out.println("Total vendido hoje: R$ " + totalDia);
    }

}