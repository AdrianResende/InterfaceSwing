package controle;

import modelo.Produto;
import modelo.dao.ProdutoDAO;
import java.util.List;

public class ProdutoController {
    private final ProdutoDAO produtoDAO = new ProdutoDAO();

    public List<Produto> listarProdutos() {
        return produtoDAO.listarTodos();
    }

    public List<Produto> buscarProdutosPorNome(String nome) {
        return produtoDAO.buscarPorNome(nome);
    }

    public void salvarProduto(Produto produto) {
        produtoDAO.salvar(produto);
    }

    public void excluirProduto(int id) {
        produtoDAO.excluir(id);
    }
}