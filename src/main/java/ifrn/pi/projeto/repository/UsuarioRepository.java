package ifrn.pi.projeto.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import ifrn.pi.projeto.models.Usuario;

public interface UsuarioRepository extends JpaRepository<Usuario, Long> {
	
	Usuario findByMatricula(String matricula);

}