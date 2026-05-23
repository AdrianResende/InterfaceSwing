package visao;

import javax.swing.*;

import controle.ProdutoController;
import modelo.Produto;

import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class CadastrarProdutoView extends JFrame {
    private JTextField txtId;
    private JTextField txtNome;
    private JTextField txtQuantidade;
    private JTextField txtValorUnitario;
    private JButton btnCadastrar;
    private final ProdutoController produtoController = new ProdutoController();
    private final Runnable posSalvar;
    private final boolean modoEdicao;

    public CadastrarProdutoView() {
        this(null, null);
    }

    public CadastrarProdutoView(Produto produto) {
        this(produto, null);
    }

    public CadastrarProdutoView(Produto produto, Runnable posSalvar) {
        this.posSalvar = posSalvar;
        this.modoEdicao = produto != null;
        initComponents();
        configurarLayout();
        configurarJanela();
        if (modoEdicao) {
            preencherCampos(produto);
        }
    }

    private void configurarJanela() {
        setTitle(modoEdicao ? "Editar Produto" : "Cadastro de Produtos");
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        pack();
        setLocationRelativeTo(null);

        if (modoEdicao) {
            txtId.setEnabled(false);
        }
    }

    private void initComponents() {
        txtId = new JTextField(10);
        txtNome = new JTextField(20);
        txtQuantidade = new JTextField(10);
        txtValorUnitario = new JTextField(10);
        btnCadastrar = new JButton(modoEdicao ? "Salvar Alterações" : "Cadastrar");

        btnCadastrar.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                salvarProduto();
            }
        });
    }

    private void configurarLayout() {
        JPanel mainPanel = new JPanel(new GridBagLayout());
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(5, 5, 5, 5);
        gbc.anchor = GridBagConstraints.WEST;
        gbc.fill = GridBagConstraints.HORIZONTAL;

        gbc.gridy = 0;
        gbc.gridx = 0;
        mainPanel.add(new JLabel("ID:"), gbc);
        
        gbc.gridx = 1;
        mainPanel.add(txtId, gbc);

        gbc.gridy = 1;
        gbc.gridx = 0;
        mainPanel.add(new JLabel("Nome:"), gbc);
        
        gbc.gridx = 1;
        mainPanel.add(txtNome, gbc);

        gbc.gridy = 2;
        gbc.gridx = 0;
        mainPanel.add(new JLabel("Quantidade:"), gbc);
        
        gbc.gridx = 1;
        mainPanel.add(txtQuantidade, gbc);

        gbc.gridy = 3;
        gbc.gridx = 0;
        mainPanel.add(new JLabel("Valor Unitário:"), gbc);
        
        gbc.gridx = 1;
        mainPanel.add(txtValorUnitario, gbc);

        gbc.gridy = 4;
        gbc.gridx = 1;
        gbc.anchor = GridBagConstraints.CENTER;
        mainPanel.add(btnCadastrar, gbc);

        this.add(mainPanel);
    }

    private void preencherCampos(Produto produto) {
        if (produto == null) {
            return;
        }

        txtId.setText(String.valueOf(produto.getId()));
        txtNome.setText(produto.getNome());
        txtQuantidade.setText(String.valueOf(produto.getQuantidade()));
        txtValorUnitario.setText(String.valueOf(produto.getValorUnitario()));
    }

    private void salvarProduto() {
        try {
            String textoId = txtId.getText().trim();
            int id = textoId.isEmpty() ? 0 : Integer.parseInt(textoId);
            String nome = txtNome.getText();
            int quantidade = Integer.parseInt(txtQuantidade.getText());
            double valorUnitario = Double.parseDouble(txtValorUnitario.getText());

            if (nome == null || nome.trim().isEmpty()) {
                JOptionPane.showMessageDialog(this, "Informe o nome do produto.", "Validação", JOptionPane.WARNING_MESSAGE);
                return;
            }

            Produto produto = new Produto(id, nome.trim(), quantidade, valorUnitario);
            produtoController.salvarProduto(produto);

            JOptionPane.showMessageDialog(this,
                modoEdicao ? "Produto atualizado com sucesso!" : "Produto cadastrado com sucesso!",
                "Sucesso",
                JOptionPane.INFORMATION_MESSAGE);

            if (posSalvar != null) {
                posSalvar.run();
            }

            if (modoEdicao) {
                dispose();
            } else {
                limparCampos();
            }
            
        } catch (NumberFormatException ex) {
            JOptionPane.showMessageDialog(this,
                "Erro de formato nos campos numéricos!\n" +
                "ID e Quantidade devem ser números inteiros\n" +
                "Valor Unitário deve ser um número decimal",
                "Erro de Formato",
                JOptionPane.ERROR_MESSAGE);
        } catch (RuntimeException ex) {
            JOptionPane.showMessageDialog(this,
                ex.getMessage(),
                "Erro",
                JOptionPane.ERROR_MESSAGE);
        }
    }

    private void limparCampos() {
        txtId.setText("");
        txtNome.setText("");
        txtQuantidade.setText("");
        txtValorUnitario.setText("");
        txtId.requestFocus();
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new MenuPrincipalView().setVisible(true));
    }
}