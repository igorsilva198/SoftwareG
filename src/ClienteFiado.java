import java.util.ArrayList;
import java.util.List;

public class ClienteFiado {
    private String nome;
    private List<Produto> produtosFiado = new ArrayList<>();
    private double totalFiado = 0.0;

    public ClienteFiado(String nome) {
        this.nome = nome;
    }

    public String getNome() { return nome; }
    public void setNome(String nome) { this.nome = nome; }

    public double getTotalFiado() { return totalFiado; }
    public List<Produto> getProdutosFiado() { return produtosFiado; }

    public void adicionarProduto(Produto produto) {
        produtosFiado.add(produto);
        totalFiado += produto.getPreco();
    }

    public void pagarFiado(double valor) {
        totalFiado -= valor;
        if (totalFiado < 0) totalFiado = 0;
    }

    @Override
    public String toString() {
        return nome + " deve R$ " + totalFiado;
    }
}