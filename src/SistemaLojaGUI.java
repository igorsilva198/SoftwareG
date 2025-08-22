import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;

public class SistemaLojaGUI {
    private SistemaLojaController controller;
    private JFrame frame;
    private JTabbedPane tabbedPane;
    private JTable tabelaProdutos, tabelaClientes, tabelaVendas;
    private DefaultTableModel modelProdutos, modelClientes, modelVendas;
    private JTextField campoNomeProduto, campoPrecoProduto;
    private JTextField campoNomeCliente, campoValorFiado;
    private JComboBox<String> comboProdutos, comboFormaPagamento;
    private JSpinner spinnerQuantidade;

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new SistemaLojaGUI().iniciar());
    }

    public void iniciar() {
        melhorarAparencia();

        controller = new SistemaLojaController();
        controller.carregarDadosIniciais();

        frame = new JFrame("Sistema de Gestão de Loja");
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setSize(900, 700);
        frame.setLocationRelativeTo(null);

        tabbedPane = new JTabbedPane();
        tabbedPane.addTab("📦 Produtos", criarPainelProdutos());
        tabbedPane.addTab("💳 Fiado", criarPainelFiado());
        tabbedPane.addTab("💰 Vendas", criarPainelVendas());
        tabbedPane.addTab("📊 Relatórios", criarPainelRelatorios());

        frame.add(tabbedPane);
        frame.setVisible(true);
    }

    private void melhorarAparencia() {
        try {
            UIManager.setLookAndFeel(UIManager.getSystemLookAndFeelClassName());
            UIManager.put("Panel.background", new Color(245, 245, 245));
            UIManager.put("TabbedPane.background", new Color(245, 245, 245));
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    private JPanel criarPainelProdutos() {
        JPanel panel = new JPanel(new BorderLayout(15, 15));
        panel.setBorder(BorderFactory.createEmptyBorder(15, 15, 15, 15));
        panel.setBackground(new Color(245, 245, 245));

        // Título
        JLabel titulo = new JLabel("CADASTRO DE PRODUTOS");
        titulo.setFont(new Font("Segoe UI", Font.BOLD, 18));
        titulo.setForeground(new Color(50, 50, 50));
        titulo.setHorizontalAlignment(SwingConstants.CENTER);
        titulo.setBorder(BorderFactory.createEmptyBorder(0, 0, 15, 0));

        // Formulário
        JPanel formulario = new JPanel(new GridLayout(2, 2, 10, 10));
        formulario.setBorder(BorderFactory.createTitledBorder("Novo Produto"));
        formulario.setBackground(Color.WHITE);

        campoNomeProduto = new JTextField();
        campoPrecoProduto = new JTextField();

        campoNomeProduto.setPreferredSize(new Dimension(250, 35));
        campoPrecoProduto.setPreferredSize(new Dimension(250, 35));

        formulario.add(criarLabel("Nome do Produto:"));
        formulario.add(campoNomeProduto);
        formulario.add(criarLabel("Preço R$:"));
        formulario.add(campoPrecoProduto);

        // Botões
        JPanel botoes = new JPanel(new FlowLayout(FlowLayout.CENTER, 15, 15));
        botoes.setBackground(new Color(245, 245, 245));

        JButton btnAdicionar = criarBotao("➕ Adicionar", new Color(65, 105, 225));
        JButton btnEditar = criarBotao("✏️ Editar", new Color(255, 140, 0));
        JButton btnExcluir = criarBotao("🗑️ Excluir", new Color(220, 20, 60));

        btnAdicionar.addActionListener(e -> adicionarProduto());
        btnEditar.addActionListener(e -> editarProduto());
        btnExcluir.addActionListener(e -> excluirProduto());

        botoes.add(btnAdicionar);
        botoes.add(btnEditar);
        botoes.add(btnExcluir);

        // Tabela
        modelProdutos = new DefaultTableModel(new Object[]{"Nome", "Preço (R$)"}, 0) {
            @Override
            public boolean isCellEditable(int row, int column) {
                return false;
            }
        };

        tabelaProdutos = new JTable(modelProdutos);
        estilizarTabela(tabelaProdutos);

        JScrollPane scroll = new JScrollPane(tabelaProdutos);
        scroll.setBorder(BorderFactory.createTitledBorder("Produtos Cadastrados"));

        // Layout
        JPanel painelSuperior = new JPanel(new BorderLayout(10, 10));
        painelSuperior.add(titulo, BorderLayout.NORTH);
        painelSuperior.add(formulario, BorderLayout.CENTER);
        painelSuperior.add(botoes, BorderLayout.SOUTH);

        panel.add(painelSuperior, BorderLayout.NORTH);
        panel.add(scroll, BorderLayout.CENTER);

        atualizarTabelaProdutos();
        return panel;
    }

    private JPanel criarPainelFiado() {
        JPanel panel = new JPanel(new BorderLayout(15, 15));
        panel.setBorder(BorderFactory.createEmptyBorder(15, 15, 15, 15));
        panel.setBackground(new Color(245, 245, 245));

        JLabel titulo = new JLabel("CONTROLE DE FIADO");
        titulo.setFont(new Font("Segoe UI", Font.BOLD, 18));
        titulo.setForeground(new Color(50, 50, 50));
        titulo.setHorizontalAlignment(SwingConstants.CENTER);
        titulo.setBorder(BorderFactory.createEmptyBorder(0, 0, 15, 0));

        // Formulário
        JPanel formulario = new JPanel(new GridLayout(2, 2, 10, 10));
        formulario.setBorder(BorderFactory.createTitledBorder("Novo Fiado"));
        formulario.setBackground(Color.WHITE);

        campoNomeCliente = new JTextField();
        campoValorFiado = new JTextField();

        campoNomeCliente.setPreferredSize(new Dimension(250, 35));
        campoValorFiado.setPreferredSize(new Dimension(250, 35));

        formulario.add(criarLabel("Nome do Cliente:"));
        formulario.add(campoNomeCliente);
        formulario.add(criarLabel("Valor R$:"));
        formulario.add(campoValorFiado);

        // Botões
        JPanel botoes = new JPanel(new FlowLayout(FlowLayout.CENTER, 15, 15));
        botoes.setBackground(new Color(245, 245, 245));

        JButton btnAdicionarFiado = criarBotao("➕ Adicionar Fiado", new Color(65, 105, 225));
        JButton btnRegistrarPagamento = criarBotao("💵 Registrar Pagamento", new Color(34, 139, 34));

        btnAdicionarFiado.addActionListener(e -> adicionarFiado());
        btnRegistrarPagamento.addActionListener(e -> registrarPagamento());

        botoes.add(btnAdicionarFiado);
        botoes.add(btnRegistrarPagamento);

        // Tabela
        modelClientes = new DefaultTableModel(new Object[]{"Cliente", "Valor Devido (R$)"}, 0);
        tabelaClientes = new JTable(modelClientes);
        estilizarTabela(tabelaClientes);

        JScrollPane scroll = new JScrollPane(tabelaClientes);
        scroll.setBorder(BorderFactory.createTitledBorder("Clientes com Fiado"));

        // Layout
        JPanel painelSuperior = new JPanel(new BorderLayout(10, 10));
        painelSuperior.add(titulo, BorderLayout.NORTH);
        painelSuperior.add(formulario, BorderLayout.CENTER);
        painelSuperior.add(botoes, BorderLayout.SOUTH);

        panel.add(painelSuperior, BorderLayout.NORTH);
        panel.add(scroll, BorderLayout.CENTER);

        atualizarTabelaClientes();
        return panel;
    }

    private JPanel criarPainelVendas() {
        JPanel panel = new JPanel(new BorderLayout(15, 15));
        panel.setBorder(BorderFactory.createEmptyBorder(15, 15, 15, 15));
        panel.setBackground(new Color(245, 245, 245));

        JLabel titulo = new JLabel("REGISTRO DE VENDAS");
        titulo.setFont(new Font("Segoe UI", Font.BOLD, 18));
        titulo.setForeground(new Color(50, 50, 50));
        titulo.setHorizontalAlignment(SwingConstants.CENTER);
        titulo.setBorder(BorderFactory.createEmptyBorder(0, 0, 15, 0));

        // PAINEL PRINCIPAL DA VENDA (mais largo)
        JPanel painelVenda = new JPanel(new BorderLayout(10, 10));
        painelVenda.setBorder(BorderFactory.createTitledBorder("Nova Venda"));
        painelVenda.setBackground(Color.WHITE);
        painelVenda.setPreferredSize(new Dimension(700, 200)); // MAIOR!

        // FORMULÁRIO com mais espaço
        JPanel formulario = new JPanel(new GridLayout(3, 2, 15, 15));
        formulario.setBorder(BorderFactory.createEmptyBorder(15, 15, 15, 15));
        formulario.setBackground(Color.WHITE);

        comboProdutos = new JComboBox<>();
        spinnerQuantidade = new JSpinner(new SpinnerNumberModel(1, 1, 100, 1));
        comboFormaPagamento = new JComboBox<>(new String[]{"Pix", "Cartão de Crédito", "Cartão de Débito", "Dinheiro"});

        // TORNANDO OS CAMPOS MAIORES
        comboProdutos.setPreferredSize(new Dimension(350, 40)); // 🔥 MAIOR!
        comboFormaPagamento.setPreferredSize(new Dimension(350, 40)); // 🔥 MAIOR!
        spinnerQuantidade.setPreferredSize(new Dimension(100, 40)); // 🔥 MAIOR!

        // FONTES MAIORES para melhor legibilidade
        comboProdutos.setFont(new Font("Segoe UI", Font.PLAIN, 14));
        comboFormaPagamento.setFont(new Font("Segoe UI", Font.PLAIN, 14));
        spinnerQuantidade.setFont(new Font("Segoe UI", Font.PLAIN, 14));

        formulario.add(criarLabel("Produto:"));
        formulario.add(comboProdutos);
        formulario.add(criarLabel("Quantidade:"));
        formulario.add(spinnerQuantidade);
        formulario.add(criarLabel("Forma de Pagamento:"));
        formulario.add(comboFormaPagamento);

        // BOTÃO GRANDE E VISÍVEL
        JButton btnRegistrarVenda = criarBotao("💰 REGISTRAR VENDA", new Color(34, 139, 34));
        btnRegistrarVenda.setFont(new Font("Segoe UI", Font.BOLD, 14)); // Fonte maior
        btnRegistrarVenda.setPreferredSize(new Dimension(250, 45)); // Botão maior
        btnRegistrarVenda.addActionListener(e -> registrarVenda());

        // Tabela com colunas mais largas
        modelVendas = new DefaultTableModel(new Object[]{
                "Data",
                "Produto",
                "Quantidade",
                "Total R$",
                "Forma Pagamento"  // Nome mais completo
        }, 0);

        tabelaVendas = new JTable(modelVendas);
        estilizarTabela(tabelaVendas);

        // DEFININDO LARGURAS DAS COLUNAS para melhor visualização
        tabelaVendas.getColumnModel().getColumn(0).setPreferredWidth(100); // Data
        tabelaVendas.getColumnModel().getColumn(1).setPreferredWidth(150); // Produto
        tabelaVendas.getColumnModel().getColumn(2).setPreferredWidth(80);  // Quantidade
        tabelaVendas.getColumnModel().getColumn(3).setPreferredWidth(100); // Total
        tabelaVendas.getColumnModel().getColumn(4).setPreferredWidth(150); // Pagamento

        JScrollPane scroll = new JScrollPane(tabelaVendas);
        scroll.setBorder(BorderFactory.createTitledBorder("Vendas Realizadas"));
        scroll.setPreferredSize(new Dimension(800, 250)); // Área da tabela maior

        // LAYOUT ORGANIZADO
        JPanel painelBotoes = new JPanel(new FlowLayout(FlowLayout.CENTER));
        painelBotoes.setBackground(Color.WHITE);
        painelBotoes.add(btnRegistrarVenda);

        painelVenda.add(formulario, BorderLayout.CENTER);
        painelVenda.add(painelBotoes, BorderLayout.SOUTH);

        // Layout principal
        JPanel painelCentral = new JPanel(new BorderLayout(15, 15));
        painelCentral.add(painelVenda, BorderLayout.NORTH);
        painelCentral.add(scroll, BorderLayout.CENTER);

        panel.add(titulo, BorderLayout.NORTH);
        panel.add(painelCentral, BorderLayout.CENTER);

        atualizarComboProdutos();
        atualizarTabelaVendas();
        return panel;
    }

    private JPanel criarPainelRelatorios() {
        JPanel panel = new JPanel(new BorderLayout(15, 15));
        panel.setBorder(BorderFactory.createEmptyBorder(15, 15, 15, 15));
        panel.setBackground(new Color(245, 245, 245));

        String dataHoje = LocalDate.now().format(DateTimeFormatter.ofPattern("dd/MM/yyyy"));
        JLabel titulo = new JLabel("RELATÓRIO DE VENDAS - " + dataHoje);
        titulo.setFont(new Font("Segoe UI", Font.BOLD, 18));
        titulo.setForeground(new Color(50, 50, 50));
        titulo.setHorizontalAlignment(SwingConstants.CENTER);
        titulo.setBorder(BorderFactory.createEmptyBorder(0, 0, 15, 0));

        // Tabela de relatório
        DefaultTableModel modelRelatorio = new DefaultTableModel(new Object[]{"Produto", "Quantidade", "Total R$"}, 0);
        JTable tabelaRelatorio = new JTable(modelRelatorio);
        estilizarTabela(tabelaRelatorio);

        JScrollPane scroll = new JScrollPane(tabelaRelatorio);
        scroll.setBorder(BorderFactory.createTitledBorder("Vendas do Dia"));

        // Calcular total do dia
        double totalDia = 0;
        for (Venda venda : controller.getVendas()) {
            if (venda.getData().equals(LocalDate.now())) {
                modelRelatorio.addRow(new Object[]{
                        venda.getProduto().getNome(),
                        venda.getQuantidade(),
                        String.format("R$ %.2f", venda.getTotal())
                });
                totalDia += venda.getTotal();
            }
        }

        JLabel lblTotal = new JLabel("TOTAL DO DIA: R$ " + String.format("%.2f", totalDia));
        lblTotal.setFont(new Font("Segoe UI", Font.BOLD, 16));
        lblTotal.setForeground(new Color(0, 100, 0));
        lblTotal.setHorizontalAlignment(SwingConstants.CENTER);
        lblTotal.setBorder(BorderFactory.createEmptyBorder(15, 0, 0, 0));

        panel.add(titulo, BorderLayout.NORTH);
        panel.add(scroll, BorderLayout.CENTER);
        panel.add(lblTotal, BorderLayout.SOUTH);

        return panel;
    }

    private JLabel criarLabel(String texto) {
        JLabel label = new JLabel(texto);
        label.setFont(new Font("Segoe UI", Font.PLAIN, 12));
        return label;
    }

    private JButton criarBotao(String texto, Color cor) {
        JButton botao = new JButton(texto);
        botao.setBackground(cor);
        botao.setForeground(Color.WHITE);
        botao.setFocusPainted(false);
        botao.setBorder(BorderFactory.createEmptyBorder(10, 20, 10, 20));
        botao.setFont(new Font("Segoe UI", Font.BOLD, 12));

        botao.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseEntered(java.awt.event.MouseEvent evt) {
                botao.setBackground(cor.darker());
            }
            public void mouseExited(java.awt.event.MouseEvent evt) {
                botao.setBackground(cor);
            }
        });

        return botao;
    }

    private void estilizarTabela(JTable tabela) {
        tabela.setSelectionBackground(new Color(70, 130, 180, 100));
        tabela.setSelectionForeground(Color.BLACK);
        tabela.setRowHeight(35); // 🔥 LINHAS MAIS ALTAS (era 30)
        tabela.setShowGrid(true);
        tabela.setGridColor(new Color(220, 220, 220));
        tabela.setFont(new Font("Segoe UI", Font.PLAIN, 13)); // 🔥 FONTE MAIOR (era 12)
        tabela.getTableHeader().setFont(new Font("Segoe UI", Font.BOLD, 14)); // 🔥 CABEÇALHO MAIOR
        tabela.getTableHeader().setBackground(new Color(70, 130, 180));
        tabela.getTableHeader().setForeground(Color.WHITE);
        tabela.setAutoResizeMode(JTable.AUTO_RESIZE_OFF); // Permite ajustar largura manualmente
    }

    private void adicionarProduto() {
        try {
            String nome = campoNomeProduto.getText().trim();
            double preco = Double.parseDouble(campoPrecoProduto.getText().trim());

            if (nome.isEmpty()) {
                JOptionPane.showMessageDialog(frame, "Informe o nome do produto", "Erro", JOptionPane.ERROR_MESSAGE);
                return;
            }

            controller.cadastrarProduto(nome, preco);
            atualizarTabelaProdutos();
            atualizarComboProdutos();

            campoNomeProduto.setText("");
            campoPrecoProduto.setText("");

            JOptionPane.showMessageDialog(frame, "Produto cadastrado com sucesso!", "Sucesso", JOptionPane.INFORMATION_MESSAGE);
        } catch (NumberFormatException ex) {
            JOptionPane.showMessageDialog(frame, "Informe um preço válido", "Erro", JOptionPane.ERROR_MESSAGE);
        }
    }

    private void editarProduto() {
        int linha = tabelaProdutos.getSelectedRow();
        if (linha == -1) {
            JOptionPane.showMessageDialog(frame, "Selecione um produto para editar", "Aviso", JOptionPane.WARNING_MESSAGE);
            return;
        }

        String nome = (String) modelProdutos.getValueAt(linha, 0);
        String novoPreco = JOptionPane.showInputDialog(frame, "Novo preço para " + nome + ":", modelProdutos.getValueAt(linha, 1));

        if (novoPreco != null && !novoPreco.trim().isEmpty()) {
            try {
                double preco = Double.parseDouble(novoPreco);
                controller.alterarPrecoProduto(nome, preco);
                atualizarTabelaProdutos();
                atualizarComboProdutos();
                JOptionPane.showMessageDialog(frame, "Preço atualizado com sucesso!", "Sucesso", JOptionPane.INFORMATION_MESSAGE);
            } catch (NumberFormatException ex) {
                JOptionPane.showMessageDialog(frame, "Preço inválido", "Erro", JOptionPane.ERROR_MESSAGE);
            }
        }
    }

    private void excluirProduto() {
        int linha = tabelaProdutos.getSelectedRow();
        if (linha == -1) {
            JOptionPane.showMessageDialog(frame, "Selecione um produto para excluir", "Aviso", JOptionPane.WARNING_MESSAGE);
            return;
        }

        String nome = (String) modelProdutos.getValueAt(linha, 0);
        int confirm = JOptionPane.showConfirmDialog(frame, "Tem certeza que deseja excluir o produto '" + nome + "'?", "Confirmação", JOptionPane.YES_NO_OPTION);

        if (confirm == JOptionPane.YES_OPTION) {
            controller.excluirProduto(nome);
            atualizarTabelaProdutos();
            atualizarComboProdutos();
            JOptionPane.showMessageDialog(frame, "Produto excluído com sucesso!", "Sucesso", JOptionPane.INFORMATION_MESSAGE);
        }
    }

    private void adicionarFiado() {
        try {
            String nome = campoNomeCliente.getText().trim();
            double valor = Double.parseDouble(campoValorFiado.getText().trim());

            if (nome.isEmpty()) {
                JOptionPane.showMessageDialog(frame, "Informe o nome do cliente", "Erro", JOptionPane.ERROR_MESSAGE);
                return;
            }

            controller.registrarFiado(nome, valor);
            atualizarTabelaClientes();

            campoNomeCliente.setText("");
            campoValorFiado.setText("");

            JOptionPane.showMessageDialog(frame, "Fiado registrado com sucesso!", "Sucesso", JOptionPane.INFORMATION_MESSAGE);
        } catch (NumberFormatException ex) {
            JOptionPane.showMessageDialog(frame, "Informe um valor válido", "Erro", JOptionPane.ERROR_MESSAGE);
        }
    }

    private void registrarPagamento() {
        int linha = tabelaClientes.getSelectedRow();
        if (linha == -1) {
            JOptionPane.showMessageDialog(frame, "Selecione um cliente", "Aviso", JOptionPane.WARNING_MESSAGE);
            return;
        }

        String nome = (String) modelClientes.getValueAt(linha, 0);
        String valorPago = JOptionPane.showInputDialog(frame, "Valor pago por " + nome + ":");

        if (valorPago != null && !valorPago.trim().isEmpty()) {
            try {
                double valor = Double.parseDouble(valorPago);
                controller.registrarPagamentoFiado(nome, valor);
                atualizarTabelaClientes();
                JOptionPane.showMessageDialog(frame, "Pagamento registrado com sucesso!", "Sucesso", JOptionPane.INFORMATION_MESSAGE);
            } catch (NumberFormatException ex) {
                JOptionPane.showMessageDialog(frame, "Valor inválido", "Erro", JOptionPane.ERROR_MESSAGE);
            }
        }
    }

    private void registrarVenda() {
        if (comboProdutos.getSelectedIndex() == -1) {
            JOptionPane.showMessageDialog(frame, "Nenhum produto disponível", "Aviso", JOptionPane.WARNING_MESSAGE);
            return;
        }

        String produto = (String) comboProdutos.getSelectedItem();
        String nomeProduto = produto.split(" - R\\$ ")[0];
        int quantidade = (Integer) spinnerQuantidade.getValue();
        String formaPagamento = (String) comboFormaPagamento.getSelectedItem();

        controller.registrarVenda(nomeProduto, quantidade, formaPagamento);
        atualizarTabelaVendas();

        // Atualizar aba de relatórios
        tabbedPane.setComponentAt(3, criarPainelRelatorios());

        JOptionPane.showMessageDialog(frame, "Venda registrada com sucesso!", "Sucesso", JOptionPane.INFORMATION_MESSAGE);
    }

    private void atualizarTabelaProdutos() {
        modelProdutos.setRowCount(0);
        for (Produto p : controller.getProdutos()) {
            modelProdutos.addRow(new Object[]{p.getNome(), String.format("R$ %.2f", p.getPreco())});
        }
    }

    private void atualizarTabelaClientes() {
        modelClientes.setRowCount(0);
        for (ClienteFiado c : controller.getClientesFiado()) {
            modelClientes.addRow(new Object[]{c.getNome(), String.format("R$ %.2f", c.getTotalFiado())});
        }
    }

    private void atualizarTabelaVendas() {
        modelVendas.setRowCount(0);
        for (Venda v : controller.getVendas()) {
            modelVendas.addRow(new Object[]{
                    v.getDataFormatada(),
                    v.getProduto().getNome(),
                    v.getQuantidade(),
                    String.format("R$ %.2f", v.getTotal()),
                    formatarFormaPagamento(v.getFormaPagamento()) // 🔥 NOME COMPLETO
            });
        }
    }

    // 🔥 NOVO MÉTODO para formatar melhor a forma de pagamento
    private String formatarFormaPagamento(String forma) {
        switch (forma) {
            case "Pix": return "PIX";
            case "Cartão de Crédito": return "CARTÃO CRÉDITO";
            case "Cartão de Débito": return "CARTÃO DÉBITO";
            case "Dinheiro": return "DINHEIRO";
            default: return forma;
        }
    }

    private void atualizarComboProdutos() {
        comboProdutos.removeAllItems();
        for (Produto p : controller.getProdutos()) {
            comboProdutos.addItem(p.getNome() + " - R$ " + String.format("%.2f", p.getPreco()));
        }
    }
}