package ifrn.pi.projeto.controller;

import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class IdexController {
	
	@GetMapping("/")
	public String index() {
		System.out.println("Chamou o método index");
		return "site/home";
	}
	
	@GetMapping("/administrativo")
	@PreAuthorize("hasRole('PROFESSOR')")
	public String administrativo() {
		return "site/materiais";
	}
	
	@GetMapping("/estoque")
	@PreAuthorize("hasRole('ALUNO')")
	public String estoque() {
		return "site/alunos";
	}
	
	@GetMapping("/vendas")
	@PreAuthorize("hasRole('BOLSISTA')")
	public String vendas() {
		return "site/emp-dev";
	}
	
	@GetMapping("/login")
	public String login() {
		return "login/login";
	}
	
	@GetMapping("/logout")
	public String logout() {
		return "login/logout";
	}
}
