package ifrn.pi.projeto.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import ifrn.pi.projeto.models.Cargo;

public interface CargoRepository extends JpaRepository<Cargo, Long>{
	
	Cargo findByNome(String nome);

}