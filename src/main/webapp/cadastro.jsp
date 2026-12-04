<%@ page contentType="text/html;charset=UTF-8" pageEncoding="UTF-8"
language="java" %>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>
<!DOCTYPE html>
<html lang="pt-br">
    <head>
    <meta charset="UTF-8">
    <title>${not empty pessoa ? 'Editar Livro' : 'Cadastrar Livro'} - JSTL</title>
    </head>
    <body>
        <h2>${not empty pessoa ? 'Editar Livro' : 'Cadastrar Livro'}</h2>

        <form method="POST" action="acervo" accept-charset="UTF-8">
            <!-- Campo oculto: vazio no cadastro; preenchido com o ID do banco na edição -->
            <input type="hidden" name="id" value="${livro.id}">

            <label for="nome">Título:</label><br>
            <input type="text" id="titulo" name="titulo" value="${ empty livro ? titulo : titulo.nome }" ><br><br>
            <label for="autor">Autor:</label><br>
            <input type="text" id="autor" name="autor" value="${ empty livro ? telefone : livro.autor }" required><br><br>
            <label for="anoPublicacao">Ano de Publicação:</label><br>
            <input type="anoPublicacao" id="anoPublicacao" name="anoPublicacao" value="${ empty livro ? livro : livro.anoPublicacao }"
            required><br><br>

            <label for="categoria">Categoria:</label><br>
            <select id="categoria" name="categoriaId">
            <option value="">Selecione uma categoria...</option>
            <c:forEach var="c" items="${listaCategorias}">
                <option value="${c.id}" ${livro.categoria.id == c.id ? 'selected' : ''}>
                    <c:out value="${c.nome}" />
                </option>
            </c:forEach>
            </select><br><br>
            <!-- mudança do botao para edicao ou para cadastrp-->
            <button type="submit" name="acao" value="salvar">${not empty pessoa ? 'Atualizar' : 'Cadastrar'}</button>

            <!-- Constrói a URL de listar -->

            <c:url var="urlListar" value="acervo">
                <c:param name="acao" value="listar" />
            </c:url>
            <a href="${urlListar}">Cancelar</a>
        </form>
    </body>
</html>