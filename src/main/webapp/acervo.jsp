<%@ page contentType="text/html;charset=UTF-8" pageEncoding="UTF-8"
language="java" %>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>
<!DOCTYPE html>
<html lang="pt-br">
    <head>
        <meta charset="UTF-8">
        <title>Gerenciamento de Acervo</title>
    </head>
    <body>
        <h2>Gerenciamento de Acervo</h2>

        <c:choose>
            <c:when test="${param.msg == 'salvo'}">
                <p>Edição salva</p>
            </c:when>
            <c:when test="${param.msg == 'deletado'}">
                <p>Dado removida</p>
            </c:when>
            <c:when test="${param.msg == 'cadastrado'}">
                <p>Cadastro criado</p>
            </c:when>
        </c:choose>

        <!-- Verifica se a lista está vazia antes de desenhar a tabela -->
        <c:choose>
            <c:when test="${listaLivros.size() == 0}">
                <h3>Base vazia</h3>
            </c:when>
            <c:otherwise>
                <c:choose>
                    <c:when test="${listaLivros.size() == 1}">
                        <h3><c:out value="${listaPessoas.size()}"/> livro cadastrado</h3>
                    </c:when>
                    <c:when test="${listaPessoas.size() > 1}">
                        <h3><c:out value="${listaPessoas.size()}"/> livros cadastrados</h3>
                    </c:when>
                </c:choose>

                <table border="1" cellpadding="5">
                    <tr>
                        <th>ID</th>
                        <th>Título</th>
                        <th>Autor</th>
                        <th>Publicação</th>
                        <th>Categoria</th>
                        <th>Ações</th>
                    </tr>
                    <!-- adição do varStatus -->
                    <c:forEach var="l" items="${listaLivros}" varStatus="status">

                        <!-- condição para deixar as linhas listradas -->
                            <c:choose>
                                <c:when test="${status.index % 2 == 0}">
                                    <tr style="background-color: #f2f2f2;">
                                </c:when>
                                <c:otherwise>
                                    <tr>
                                </c:otherwise>
                            </c:choose>

                            <td>${l.id}</td>
                            <!-- c:out protege a página contra ataques XSS -->
                            <td><c:out value="${l.titulo}" /></td>
                            <td><c:out value="${l.autor}" /></td>
                            <td><c:out value="${l.anoPublicacao}" /></td>
                            <td><c:out value="${l.categoria.nome}" /></td>=
                            <td>
                                <!-- Constrói a URL de edição -->
                                <c:url var="urlEditar" value="acervo">
                                    <c:param name="acao" value="editar" />
                                    <c:param name="id" value="${l.id}" />
                                </c:url>

                                <a href="${urlEditar}">Editar</a> |

                                <form method="POST" action="acervo?acao=remover" style="display:inline;">
                                    <input type="hidden" name="id" value="${p.id}">
                                    <button type="submit">Remover</button>
                                </form>
                            </td>
                        </tr>
                    </c:forEach>
                </table>
            </c:otherwise>
        </c:choose>
        <br>

        <!-- Constrói a URL de cadastro -->
        <c:url var="urlCadastrar" value="acervo">
            <c:param name="acao" value="cadastrar" />
        </c:url>
        <a href="${urlCadastrar}">Cadastrar Livro</a>
    </body>
</html>
