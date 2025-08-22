import java.time.LocalDate;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

public class SistemaLojaController {
    private List<Produto> produtos = new ArrayList<>();
    private List<ClienteFiado> clientesFiado = new ArrayList<>();
    private List<Venda> vendas = new ArrayList<>();

    public void carregarDadosIniciais() {
        produtos.add(new Produto("Arroz", 5.99));
        produtos.add(new Produto("Feijão", 4.50));
        produtos.add(new Produto("Leite", 3.75));
        produtos.add(new Produto("Macarrão", 2.99));
        produtos.add(new Produto("Chocolate", 4.00));
    }

    public List<Produto> getProdutos() { return produtos; }
    public List<ClienteFiado> getClientesFiado() { return clientesFiado; }
    public List<Venda> getVendas() { return vendas; }

    public void cadastrarProduto(String nome, double preco) {
        produtos.add(new Produto(nome, preco));
    }

    public void alterarPrecoProduto(String nome, double novoPreco) {
        for (Produto produto : produtos) {
            if (produto.getNome().equalsIgnoreCase(nome)) {
                produto.setPreco(novoPreco);
                break;
            }
        }
    }

    public void excluirProduto(String nome) {
        Iterator<Produto> it = produtos.iterator();
        while (it.hasNext()) {
            Produto produto = it.next();
            if (produto.getNome().equalsIgnoreCase(nome)) {
                it.remove();
                break;
            }
        }
    }

    public void registrarFiado(String nomeCliente, double valor) {
        ClienteFiado cliente = null;
        for (ClienteFiado c : clientesFiado) {
            if (c.getNome().equalsIgnoreCase(nomeCliente)) {
                cliente = c;
                break;
            }
        }

        if (cliente == null) {
            cliente = new ClienteFiado(nomeCliente);
            clientesFiado.add(cliente);
        }

        Produto fiado = new Produto("Fiado", valor);
        cliente.adicionarProduto(fiado);
    }

    public void registrarPagamentoFiado(String nomeCliente, double valor) {
        for (ClienteFiado cliente : clientesFiado) {
            if (cliente.getNome().equalsIgnoreCase(nomeCliente)) {
                cliente.pagarFiado(valor);
                break;
            }
        }
    }

    public void registrarVenda(String nomeProduto, int quantidade, String formaPagamento) {
        Produto produtoVendido = null;
        for (Produto produto : produtos) {
            if (produto.getNome().equalsIgnoreCase(nomeProduto)) {
                produtoVendido = produto;
                break;
            }
        }

        if (produtoVendido != null) {
            Venda venda = new Venda(produtoVendido, quantidade, formaPagamento);
            vendas.add(venda);
        }
    }
}