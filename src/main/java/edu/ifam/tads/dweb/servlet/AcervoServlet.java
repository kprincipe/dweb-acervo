package edu.ifam.tads.dweb.servlet;
import edu.ifam.tads.dweb.dao.CategoriaDAO;
import edu.ifam.tads.dweb.dao.LivroDAO;
import edu.ifam.tads.dweb.model.Categoria;
import edu.ifam.tads.dweb.model.Livro;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.sql.SQLException;
public class AcervoServlet extends HttpServlet {
    private LivroDAO livroDAO = new LivroDAO();
    private CategoriaDAO categoriaDAO = new CategoriaDAO();

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        String acao = req.getParameter("acao");

        if (acao == null) {
            acao = "listar";
        }

        try {
            if (acao.equals("listar")) {
                req.setAttribute("listaLivros", livroDAO.listar());
                req.getRequestDispatcher("acervo.jsp").forward(req, resp);
            } else if (acao.equals("cadastrar")) {
                req.setAttribute("listaLivros", categoriaDAO.listar());
                req.getRequestDispatcher("cadastro.jsp").forward(req, resp);
            } else if (acao.equals("editar")) {
                int id = Integer.parseInt(req.getParameter("id"));
                req.setAttribute("pessoa", livroDAO.buscarPorId(id));
                req.setAttribute("listaCategorias", categoriaDAO.listar());
                req.getRequestDispatcher("cadastro.jsp").forward(req, resp);
            }
        } catch (SQLException e) {
            throw new ServletException("Erro ao listar pessoas", e);
        }
    }

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {

        // OBRIGATÓRIO: definir UTF-8 antes de ler qualquer parâmetro
        req.setCharacterEncoding("UTF-8");
        String acao = req.getParameter("acao");

        if ("salvar".equals(acao)) {
            String idParam = req.getParameter("id");
            String titulo = req.getParameter("titulo");
            String autor = req.getParameter("autor");
            String anoPublicacao = req.getParameter("anoPublicacao");

            String categoriaId = req.getParameter("categoriaId");

            Livro livro = new Livro();
            livro.setTitulo(titulo);
            livro.setAutor(autor);
            livro.setAnoPublicacao(anoPublicacao);

            if (categoriaId != null && !categoriaId.isEmpty()) {
                Categoria categoria = new Categoria();

//                livro.setCidade(cidade);
                resp.sendRedirect("acervo?acao=listar");
                return;
            }

            try {
                if (idParam != null && !idParam.trim().isEmpty()) {
                    livro.setId(Integer.parseInt(idParam));
                    livroDAO.atualizar(livro.getId());
                    resp.sendRedirect("acervo?acao=listar&msg=salvo");
                } else {
                    livroDAO.inserir(livro);
                    resp.sendRedirect("acervo?acao=listar&msg=cadastrado");
                }
                // Padrão Post-Redirect-Get

                } catch (SQLException e) {
                    throw new ServletException("Erro ao salvar livro no banco de dados", e);
                }
        } else if (acao.equals("remover")) {
            try {
                String idParam = req.getParameter("id");
                if (idParam != null && !idParam.isEmpty()) {
                    int id = Integer.parseInt(idParam);
                    livroDAO.remover(id);
                }
                resp.sendRedirect("pessoa?acao=listar");
            }catch(NumberFormatException e) {
                throw new ServletException("Erro ao remover pessoa com identificador não numérico", e);
            } catch (SQLException e) {
                throw new RuntimeException(e);
            }
        }
    }
}
