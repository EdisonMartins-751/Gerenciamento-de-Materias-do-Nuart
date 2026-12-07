package ifrn.pi.projeto.repository;

import java.util.List;
import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Lock;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import ifrn.pi.projeto.models.Material;
import jakarta.persistence.LockModeType;

public interface MaterialRepository extends JpaRepository<Material, Long> {

	Material findByNome(String nome);

	List<Material> findAllByOrderByNomeAsc();

	List<Material> findByQuantidadeGreaterThanOrderByNomeAsc(Integer quantidade);

	@Lock(LockModeType.PESSIMISTIC_WRITE)
	@Query("select m from Material m where m.id = :id")
	Optional<Material> buscarParaAtualizar(@Param("id") Long id);

}
