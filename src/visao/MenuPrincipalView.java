package visao;

import controle.ProdutoController;
import javax.swing.*;
import java.awt.*;

public class MenuPrincipalView extends JFrame {
    private static final long serialVersionUID = 1L;
    public MenuPrincipalView() {
        setTitle("Sistema de Controle de Estoque");
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        setSize(520, 320);
        setLocationRelativeTo(null);

        JPanel painelPrincipal = new JPanel(new BorderLayout(0, 16));
        painelPrincipal.setBorder(BorderFactory.createEmptyBorder(25, 25, 25, 25));

        JPanel painelTitulo = new JPanel(new BorderLayout());

        JLabel titulo = new JLabel("Controle de Estoque - Papelaria", SwingConstants.CENTER);
        titulo.setFont(new Font("SansSerif", Font.BOLD, 22));

        painelTitulo.add(titulo, BorderLayout.CENTER);

        JPanel painelBotoes = new JPanel(new GridLayout(2, 1, 0, 12));

        JButton btnConsultar = new JButton("Consultar Estoque");
        JButton btnNovoProduto = new JButton("Novo Produto");

        btnConsultar.setFont(new Font("SansSerif", Font.BOLD, 16));
        btnNovoProduto.setFont(new Font("SansSerif", Font.BOLD, 16));

        btnConsultar.addActionListener(e -> new ProdutoView().setVisible(true));
        btnNovoProduto.addActionListener(e -> new CadastrarProdutoView().setVisible(true));

        painelBotoes.add(btnConsultar);
        painelBotoes.add(btnNovoProduto);

        painelPrincipal.add(painelTitulo, BorderLayout.NORTH);
        painelPrincipal.add(painelBotoes, BorderLayout.CENTER);

        setContentPane(painelPrincipal);
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new MenuPrincipalView().setVisible(true));
    }
}