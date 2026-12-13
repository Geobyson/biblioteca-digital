
package br.edu.ifrn.biblioteca.controller;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.ModelAttribute;

import br.edu.ifrn.biblioteca.Livro;
import br.edu.ifrn.biblioteca.repository.LivroRepository;
import br.edu.ifrn.biblioteca.repository.CategoriaRepository;

@Controller
public class LivroController {

    private final LivroRepository livroRepository;
    private final CategoriaRepository categoriaRepository;

    public LivroController(
            LivroRepository livroRepository,
            CategoriaRepository categoriaRepository) {
        this.livroRepository = livroRepository;
        this.categoriaRepository = categoriaRepository;
    }

    @GetMapping("/bibliotecario/livros/novo")
    public String mostrarFormulario(Model model) {
        model.addAttribute("livro", new Livro());
        model.addAttribute("categorias", categoriaRepository.findAll());
        return "form-livro";
    }

    @PostMapping("/bibliotecario/livros/salvar")
    public String salvarLivro(@ModelAttribute Livro livro) {
        livroRepository.save(livro);
        return "redirect:/bibliotecario/livros/novo?sucesso";
    }
    @GetMapping("/bibliotecario/livros")
    public String listarLivros(Model model) {
        model.addAttribute("livros", livroRepository.findAll());
        return "lista-livros";
    }
}
