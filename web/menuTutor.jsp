<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ page import="java.util.List, adoteumamigoModel.Animal" %>
<!DOCTYPE html>
<html lang="pt-br">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <title>Menu do Tutor - Adote um Amigo</title>
    <link rel="stylesheet" href="css/menuTutor.css">
</head>
<body>
    <header>
        <h1>🐾 Adote um Amigo - Painel do Tutor</h1>
        <a href="index.html">Home/Sair</a>
    </header>
    
    <div class="container">
        <div class="welcome">
            <h2>Olá, ${sessionScope.usuarioNome}! 👋</h2>
            <p>Bem-vindo ao seu painel. Aqui você pode gerenciar seus animais para adoção.</p>
        </div>
        
        <div class="header-flex">
            <h2>Meus Animais</h2>
            <a href="cadastrarAnimal.html" class="btn">➕ Cadastrar Novo Animal</a>
        </div>
        
        <div class="grid">
            <%
                List<Animal> animais = (List<Animal>) request.getAttribute("animais");
                if (animais != null && !animais.isEmpty()) {
                    for (Animal animal : animais) {
            %>
            <div class="card">
                <% if (animal.getImagemUrl() != null && !animal.getImagemUrl().isEmpty()) { %>
                    <img src="<%= animal.getImagemUrl() %>" alt="Foto do animal">
                <% } else { %>
                    <img src="imagens/pet-placeholder.jpg" alt="Sem imagem">
                <% } %>
                
                <div class="card-info">
                    <h3><%= animal.getEspecie() %> - <%= animal.getRaca() %></h3>
                    <p><strong>Sexo:</strong> <%= animal.getSexo() %></p>
                    <p><strong>Idade:</strong> <%= animal.getIdade() %> anos</p>
                    <p><strong>Peso:</strong> <%= animal.getPeso() %> kg</p>
                    <p><strong>Status:</strong> 
                        <span class="status status-<%= animal.getStatus().toLowerCase() %>">
                            <%= animal.getStatus() %>
                        </span>
                    </p>
                    <p><strong>Descrição:</strong> <%= animal.getDescricao() %></p>
                </div>
                
                <div class="card-actions">
                    <a href="EditarAnimalServlet?id=<%= animal.getId() %>" class="btn btn-edit">✏️ Editar</a>
                    <a href="ExcluirAnimalServlet?id=<%= animal.getId() %>" 
                       class="btn btn-danger" 
                       onclick="return confirm('Tem certeza que deseja excluir este animal?')">🗑️ Excluir</a>
                </div>
            </div>
            <%
                    }
                } else {
            %>
            <div class="empty-message">
                <p>Nenhum animal cadastrado ainda.</p>
                <a href="cadastrarAnimal.html">Clique aqui para cadastrar seu primeiro animal!</a>
            </div>
            <%
                }
            %>
        </div>
    </div>
</body>
</html>