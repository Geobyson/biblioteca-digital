
package br.edu.ifrn.biblioteca.controller;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class InicioController {

    @GetMapping("/")
    public String mostrarInicio() {
        return "inicio";
    }

    @GetMapping("/aluno/teste")
    public String testeAluno() {
        return "teste-aluno";
    }
   
    @GetMapping("/bibliotecario/teste")
    public String testeBibliotecario() {
        return "teste-bibliotecario";
    }

    @GetMapping("/admin/teste")
    public String testeAdmin() {
        return "teste-admin";
    }
}
