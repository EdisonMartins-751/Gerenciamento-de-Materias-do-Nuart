package ifrn.pi.projeto.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import ifrn.pi.projeto.models.Material;

public interface MaterialRepository extends JpaRepository<Material, Long> {

	Material findByNome(String nome);

}