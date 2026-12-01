package br.edu.ifrn.biblioteca.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import br.edu.ifrn.biblioteca.Emprestimo;

public interface EmprestimoRepository extends JpaRepository<Emprestimo, Long> {

}