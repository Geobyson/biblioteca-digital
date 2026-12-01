package br.edu.ifrn.biblioteca.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import br.edu.ifrn.biblioteca.Livro;

public interface LivroRepository extends JpaRepository<Livro, Long> {

}