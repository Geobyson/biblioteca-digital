package br.edu.ifrn.biblioteca.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import br.edu.ifrn.biblioteca.Categoria;

public interface CategoriaRepository extends JpaRepository<Categoria, Long> {

}