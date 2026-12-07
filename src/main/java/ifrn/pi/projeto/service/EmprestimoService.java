package ifrn.pi.projeto.service;

import java.time.LocalDateTime;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import ifrn.pi.projeto.models.Emprestimo;
import ifrn.pi.projeto.models.Material;
import ifrn.pi.projeto.models.Usuario;
import ifrn.pi.projeto.repository.EmprestimoRepository;
import ifrn.pi.projeto.repository.MaterialRepository;
import ifrn.pi.projeto.repository.UsuarioRepository;

@Service
public class EmprestimoService {

	private final EmprestimoRepository er;
	private final MaterialRepository mr;
	private final UsuarioRepository ur;

	public EmprestimoService(EmprestimoRepository er, MaterialRepository mr, UsuarioRepository ur) {
		this.er = er;
		this.mr = mr;
		this.ur = ur;
	}

	@Transactional
	public void emprestar(Long usuarioId, Long materialId, Integer quantidade, Long registradoPorId) {

		if (usuarioId == null) {
			throw new IllegalArgumentException("Selecione o usuário que está pegando o material.");
		}
		if (materialId == null) {
			throw new IllegalArgumentException("Selecione o material.");
		}
		if (quantidade == null || quantidade < 1) {
			throw new IllegalArgumentException("A quantidade deve ser de pelo menos 1.");
		}

		Usuario usuario = ur.findById(usuarioId)
				.orElseThrow(() -> new IllegalArgumentException("Usuário não encontrado."));
		Usuario registradoPor = ur.findById(registradoPorId)
				.orElseThrow(() -> new IllegalArgumentException("Usuário logado não encontrado."));
		Material material = mr.buscarParaAtualizar(materialId)
				.orElseThrow(() -> new IllegalArgumentException("Material não encontrado."));

		int disponivel = material.getQuantidade() == null ? 0 : material.getQuantidade();
		if (quantidade > disponivel) {
			throw new IllegalArgumentException(
					"Estoque insuficiente de \"" + material.getNome() + "\". Disponível: " + disponivel + ".");
		}

		material.setQuantidade(disponivel - quantidade);
		mr.save(material);

		Emprestimo e = new Emprestimo();
		e.setMaterial(material);
		e.setUsuario(usuario);
		e.setRegistradoPor(registradoPor);
		e.setQuantidade(quantidade);
		e.setDataEmprestimo(LocalDateTime.now());
		er.save(e);
	}

	@Transactional
	public void devolver(Long emprestimoId) {

		Emprestimo e = er.buscarParaAtualizar(emprestimoId)
				.orElseThrow(() -> new IllegalArgumentException("Empréstimo não encontrado."));

		if (e.isDevolvido()) {
			throw new IllegalArgumentException("Este empréstimo já foi devolvido.");
		}

		Material material = mr.buscarParaAtualizar(e.getMaterial().getId())
				.orElseThrow(() -> new IllegalArgumentException("Material não encontrado."));

		int atual = material.getQuantidade() == null ? 0 : material.getQuantidade();
		material.setQuantidade(atual + e.getQuantidade());
		mr.save(material);

		e.setDataDevolucao(LocalDateTime.now());
		er.save(e);
	}

}
