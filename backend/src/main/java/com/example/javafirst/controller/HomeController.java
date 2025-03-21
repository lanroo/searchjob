package com.example.javafirst.controller;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ResponseBody;

@Controller
public class HomeController {

    @GetMapping("/")
    @ResponseBody
    public String home() {
        return "<h1>Java First - API de Tarefas</h1>" +
               "<p>Bem-vindo à API REST de gerenciamento de tarefas.</p>" +
               "<p>Endpoints disponíveis:</p>" +
               "<ul>" +
               "<li><a href='/api/tarefas'>/api/tarefas</a> - Listar todas as tarefas</li>" +
               "<li>/api/tarefas/{id} - Obter uma tarefa específica</li>" +
               "<li>/api/tarefas?concluida=true - Filtrar tarefas concluídas</li>" +
               "<li>/api/tarefas?concluida=false - Filtrar tarefas pendentes</li>" +
               "<li>/api/tarefas?titulo=palavra - Buscar tarefas por título</li>" +
               "</ul>" +
               "<p>Utilize métodos HTTP: GET, POST, PUT, DELETE para manipular os recursos.</p>";
    }
} 