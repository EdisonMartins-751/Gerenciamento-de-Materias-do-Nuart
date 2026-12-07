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
	
	@GetMapping("/login")
	public String login() {
		return "login/login";
	}
	
	@GetMapping("/logout")
	public String logout() {
		return "login/logout";
	}
}
