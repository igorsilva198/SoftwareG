import java.time.LocalDate;
import java.time.format.DateTimeFormatter;

public class Venda {
    private Produto produto;
    private int quantidade;
    private LocalDate data;
    private String formaPagamento;

    public Venda(Produto produto, int quantidade, String formaPagamento) {
        this.produto = produto;
        this.quantidade = quantidade;
        this.formaPagamento = formaPagamento;
        this.data = LocalDate.now();
    }

    public Produto getProduto() { return produto; }
    public int getQuantidade() { return quantidade; }
    public LocalDate getData() { return data; }
    public String getFormaPagamento() { return formaPagamento; }

    public double getTotal() {
        return produto.getPreco() * quantidade;
    }

    public String getDataFormatada() {
        return data.format(DateTimeFormatter.ofPattern("dd/MM/yyyy"));
    }

    @Override
    public String toString() {
        return produto.getNome() + " | Quantidade: " + quantidade +
                " | Total: R$ " + getTotal() + " | Pagamento: " + formaPagamento;
    }
}