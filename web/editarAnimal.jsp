<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ page import="adoteumamigoModel.Animal" %>
<!DOCTYPE html>
<html lang="pt-br">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <title>Editar Animal - Adote um Amigo</title>
    <link rel="stylesheet" href="css/cadastrarAnimal.css">
</head>
<body>
    <header>
        <h1>🐾 Adote um Amigo - Editar Animal</h1>
    </header>
    
    <div class="container">
        <h2>Editar Informações do Animal</h2>
        
        <%
            Animal animal = (Animal) request.getAttribute("animal");
            if (animal == null) {
                response.sendRedirect("MenuTutorServlet");
                return;
            }
        %>
        
        <form action="EditarAnimalServlet" method="POST">
            <!-- Campo oculto para enviar o ID -->
            <input type="hidden" name="id" value="<%= animal.getId() %>">
            
            <div class="form-group">
                <label>Espécie:</label>
                <select name="especie" required>
                    <option value="">Selecione</option>
                    <option value="Cachorro" <%= animal.getEspecie().equals("Cachorro") ? "selected" : "" %>>Cachorro</option>
                    <option value="Gato" <%= animal.getEspecie().equals("Gato") ? "selected" : "" %>>Gato</option>
                    <option value="Outro" <%= animal.getEspecie().equals("Outro") ? "selected" : "" %>>Outro</option>
                </select>
            </div>
            
            <div class="form-group">
                <label>Raça:</label>
                <input type="text" name="raca" value="<%= animal.getRaca() %>" required>
            </div>
            
            <div class="form-group">
                <label>Sexo:</label>
                <select name="sexo" required>
                    <option value="Macho" <%= animal.getSexo().equals("Macho") ? "selected" : "" %>>Macho</option>
                    <option value="Fêmea" <%= animal.getSexo().equals("Fêmea") ? "selected" : "" %>>Fêmea</option>
                </select>
            </div>
            
            <div class="form-group">
                <label>Idade (anos):</label>
                <input type="number" name="idade" min="0" max="30" value="<%= animal.getIdade() %>" required>
            </div>
            
            <div class="form-group">
                <label>Peso (kg):</label>
                <input type="number" step="0.01" name="peso" value="<%= animal.getPeso() %>" required>
            </div>
            
            <div class="form-group">
                <label>Status:</label>
                <select name="status" required>
                    <option value="Disponivel" <%= animal.getStatus().equals("Disponivel") ? "selected" : "" %>>Disponível para adoção</option>
                    <option value="Adotado" <%= animal.getStatus().equals("Adotado") ? "selected" : "" %>>Já foi adotado</option>
                </select>
            </div>
            
            <div class="form-group">
                <label>URL da Foto:</label>
                <input type="url" name="imagem_url" value="<%= animal.getImagemUrl() != null ? animal.getImagemUrl() : "" %>" placeholder="https://exemplo.com/foto.jpg">
            </div>
            
            <div class="form-group">
                <label>Descrição:</label>
                <textarea name="descricao" placeholder="Conte um pouco sobre o animal..." required><%= animal.getDescricao() %></textarea>
            </div>
            
            <button type="submit" class="btn">Salvar Alterações</button>
        </form>
        
        <a href="MenuTutorServlet" class="voltar">← Voltar ao Menu</a>
    </div>
</body>
</html>