
package br.edu.ifrn.biblioteca.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import br.edu.ifrn.biblioteca.Usuario;

public interface UsuarioRepository extends JpaRepository<Usuario, Long> {

    boolean existsByEmail(String email);

}
