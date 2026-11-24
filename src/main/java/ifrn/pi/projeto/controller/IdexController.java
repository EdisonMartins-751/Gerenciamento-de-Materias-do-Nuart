package ifrn.pi.projeto.controller;

import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class IdexController {
	
	@GetMapping("/")
	public String index() {
		return "site/home";
	}
	
	@GetMapping("/alunos")
	@PreAuthorize("hasRole('PROFESSOR')")
	public String administrativo() {
		return "site/alunos";
	}
	
	@GetMapping("/materiais")
	@PreAuthorize("hasAnyRole('ALUNO', 'BOLSISTA', 'PROFESSOR')")
	public String materiais() {
		return "site/materiais";
	}
	
	@GetMapping("/emp-dev")
	@PreAuthorize("hasAnyRole('BOLSISTA', 'PROFESSOR')")
	public String empdev() {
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
