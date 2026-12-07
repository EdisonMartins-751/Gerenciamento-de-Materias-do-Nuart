package ifrn.pi.projeto.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.servlet.ModelAndView;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import ifrn.pi.projeto.models.Material;
import ifrn.pi.projeto.repository.MaterialRepository;

@Controller
@RequestMapping("/materiais")
public class MaterialController {

	@Autowired
	private MaterialRepository mr;

	@GetMapping
	@PreAuthorize("hasAnyRole('ALUNO', 'BOLSISTA', 'PROFESSOR')")
	public ModelAndView lista() {
		ModelAndView md = new ModelAndView("materiais/lista");
		md.addObject("materiais", mr.findAllByOrderByNomeAsc());
		return md;
	}

	@GetMapping("/novo")
	@PreAuthorize("hasAnyRole('BOLSISTA', 'PROFESSOR')")
	public String form() {
		return "materiais/form";
	}

	@PostMapping
	@PreAuthorize("hasAnyRole('BOLSISTA', 'PROFESSOR')")
	public String salvar(@RequestParam(required = false) String nome,
			@RequestParam(required = false) Integer quantidade, RedirectAttributes ra) {

		String nomeLimpo = nome == null ? "" : nome.trim();

		if (nomeLimpo.isEmpty() || quantidade == null || quantidade < 0) {
			ra.addFlashAttribute("erro", "Informe um nome e uma quantidade válida (0 ou mais).");
			return "redirect:/materiais/novo";
		}
		if (mr.findByNome(nomeLimpo) != null) {
			ra.addFlashAttribute("erro", "Já existe um material com esse nome.");
			return "redirect:/materiais/novo";
		}

		Material m = new Material();
		m.setNome(nomeLimpo);
		m.setQuantidade(quantidade);
		mr.save(m);

		ra.addFlashAttribute("sucesso", "Material cadastrado com sucesso.");
		return "redirect:/materiais";
	}

}
