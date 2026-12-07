package ifrn.pi.projeto.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.servlet.ModelAndView;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import ifrn.pi.projeto.models.Usuario;
import ifrn.pi.projeto.repository.EmprestimoRepository;
import ifrn.pi.projeto.repository.MaterialRepository;
import ifrn.pi.projeto.repository.UsuarioRepository;
import ifrn.pi.projeto.service.EmprestimoService;

@Controller
@PreAuthorize("hasAnyRole('BOLSISTA', 'PROFESSOR')")
public class EmprestimoController {

	@Autowired
	private EmprestimoService service;

	@Autowired
	private EmprestimoRepository er;

	@Autowired
	private MaterialRepository mr;

	@Autowired
	private UsuarioRepository ur;

	@GetMapping("/emp-dev")
	public ModelAndView empDev() {
		ModelAndView md = new ModelAndView("site/emp-dev");
		md.addObject("usuarios", ur.findAll());
		md.addObject("materiais", mr.findByQuantidadeGreaterThanOrderByNomeAsc(0));
		md.addObject("abertos", er.findByDataDevolucaoIsNullOrderByDataEmprestimoDesc());
		return md;
	}

	@PostMapping("/emprestimos")
	public String emprestar(@RequestParam(required = false) Long usuarioId,
			@RequestParam(required = false) Long materialId,
			@RequestParam(required = false) Integer quantidade,
			@AuthenticationPrincipal Usuario logado, RedirectAttributes ra) {
		try {
			service.emprestar(usuarioId, materialId, quantidade, logado.getId());
			ra.addFlashAttribute("sucesso", "Empréstimo registrado com sucesso.");
		} catch (IllegalArgumentException ex) {
			ra.addFlashAttribute("erro", ex.getMessage());
		}
		return "redirect:/emp-dev";
	}

	@PostMapping("/emprestimos/{id}/devolver")
	public String devolver(@PathVariable Long id, RedirectAttributes ra) {
		try {
			service.devolver(id);
			ra.addFlashAttribute("sucesso", "Devolução registrada com sucesso.");
		} catch (IllegalArgumentException ex) {
			ra.addFlashAttribute("erro", ex.getMessage());
		}
		return "redirect:/emp-dev";
	}

	@GetMapping("/emprestimos")
	public ModelAndView historico() {
		ModelAndView md = new ModelAndView("emprestimos/lista");
		md.addObject("emprestimos", er.findAllByOrderByDataEmprestimoDesc());
		return md;
	}

}
