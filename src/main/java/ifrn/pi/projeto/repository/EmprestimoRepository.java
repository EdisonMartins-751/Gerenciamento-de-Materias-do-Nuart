package ifrn.pi.projeto.repository;

import java.util.List;
import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Lock;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import ifrn.pi.projeto.models.Emprestimo;
import jakarta.persistence.LockModeType;

public interface EmprestimoRepository extends JpaRepository<Emprestimo, Long> {

	List<Emprestimo> findAllByOrderByDataEmprestimoDesc();

	List<Emprestimo> findByDataDevolucaoIsNullOrderByDataEmprestimoDesc();

	@Lock(LockModeType.PESSIMISTIC_WRITE)
	@Query("select e from Emprestimo e where e.id = :id")
	Optional<Emprestimo> buscarParaAtualizar(@Param("id") Long id);

}
