package visao;

import controle.ProdutoController;
import modelo.Produto;
import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.util.ArrayList;
import java.util.List;

public class ProdutoView extends JFrame {
	private static final long serialVersionUID = 1L;
	private final ProdutoController controller;
    private final JTable tabela;
    private final JTextField txtPesquisa;
    private final List<Produto> produtosExibidos;

    public ProdutoView() {
        controller = new ProdutoController();
        produtosExibidos = new ArrayList<>();
        setTitle("Consulta de Estoque");
        setSize(900, 520);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        setLayout(new BorderLayout());

        JPanel painelPesquisa = new JPanel(new BorderLayout(10, 0));
        painelPesquisa.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));

        txtPesquisa = new JTextField();
        JButton btnPesquisar = new JButton("Pesquisar");

        btnPesquisar.addActionListener(e -> pesquisarProdutos());
        txtPesquisa.addActionListener(e -> pesquisarProdutos());

        painelPesquisa.add(new JLabel("Buscar por nome:"), BorderLayout.WEST);
        painelPesquisa.add(txtPesquisa, BorderLayout.CENTER);
        painelPesquisa.add(btnPesquisar, BorderLayout.EAST);

        String[] colunas = {"ID", "Nome", "Quantidade", "Valor Unitário", "Valor de Venda"};
        DefaultTableModel modeloTabela = new DefaultTableModel(colunas, 0);
        tabela = new JTable(modeloTabela);
        JScrollPane scrollPane = new JScrollPane(tabela);

        JPanel painelAcoes = new JPanel(new FlowLayout(FlowLayout.RIGHT));
        JButton btnEditar = new JButton("Editar");
        JButton btnExcluir = new JButton("Excluir");

        btnEditar.addActionListener(e -> editarProdutoSelecionado());
        btnExcluir.addActionListener(e -> excluirProdutoSelecionado());

        painelAcoes.add(btnEditar);
        painelAcoes.add(btnExcluir);

        add(painelPesquisa, BorderLayout.NORTH);
        add(scrollPane, BorderLayout.CENTER);
        add(painelAcoes, BorderLayout.SOUTH);
        carregarDados();
        setLocationRelativeTo(null);
    }

    private void carregarDados() {
        carregarDados(controller.listarProdutos());
    }

    private void carregarDados(List<Produto> produtos) {
        DefaultTableModel model = (DefaultTableModel) tabela.getModel();
        model.setRowCount(0);
        produtosExibidos.clear();

        if (produtos != null) {
            for (Produto produto : produtos) {
                produtosExibidos.add(produto);
                Object[] row = {
                    produto.getId(),
                    produto.getNome(),
                    produto.getQuantidade(),
                    String.format("R$ %.2f", produto.getValorUnitario()),
                    String.format("R$ %.2f", produto.getValorVenda())
                };
                model.addRow(row);
            }
        } else {
            JOptionPane.showMessageDialog(this, "Erro ao carregar produtos do banco de dados!");
        }
    }

    private void pesquisarProdutos() {
        String termo = txtPesquisa.getText().trim();

        if (termo.isEmpty()) {
            carregarDados();
            return;
        }

        carregarDados(controller.buscarProdutosPorNome(termo));
    }

    private Produto obterProdutoSelecionado() {
        int linhaSelecionada = tabela.getSelectedRow();

        if (linhaSelecionada < 0 || linhaSelecionada >= produtosExibidos.size()) {
            JOptionPane.showMessageDialog(this, "Selecione um produto na tabela.");
            return null;
        }

        return produtosExibidos.get(linhaSelecionada);
    }

    private void excluirProdutoSelecionado() {
        Produto produto = obterProdutoSelecionado();

        if (produto == null) {
            return;
        }

        int resposta = JOptionPane.showConfirmDialog(
            this,
            "Deseja realmente excluir o produto selecionado?",
            "Confirmar Exclusão",
            JOptionPane.YES_NO_OPTION
        );

        if (resposta == JOptionPane.YES_OPTION) {
            controller.excluirProduto(produto.getId());
            pesquisarProdutos();
        }
    }

    private void editarProdutoSelecionado() {
        Produto produto = obterProdutoSelecionado();

        if (produto == null) {
            return;
        }

        new CadastrarProdutoView(produto, this::carregarDados).setVisible(true);
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new MenuPrincipalView().setVisible(true));
    }
}