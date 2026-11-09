package ifrn.pi.projeto.controller;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.servlet.ModelAndView;

import ifrn.pi.projeto.models.Cargo;
import ifrn.pi.projeto.models.Usuario;
import ifrn.pi.projeto.repository.CargoRepository;
import ifrn.pi.projeto.repository.UsuarioRepository;

@Controller
@RequestMapping("/usuarios")
public class ProjetoController {

	@Autowired
	UsuarioRepository ur;
	
	@Autowired
	CargoRepository cr;
	
	@GetMapping("/form")
	public String form() {
		return "usuarios/form";
	}
	
	@PostMapping
	public String salvar(Usuario usuario) {
		

		String senha = usuario.getSenha();
		String senhaCrypto = new BCryptPasswordEncoder().encode(senha);
		
		usuario.setSenha(senhaCrypto);
		
		Cargo c = cr.findByNome("ROLE_BOLSISTA");
		List<Cargo> cargos = new ArrayList<Cargo>();
		cargos.add(c);
		usuario.setPapeis(cargos);
		
		
		System.out.println(usuario);

		ur.save(usuario);
		
		return "redirect:/"; 
	}
	
	@GetMapping
	@PreAuthorize("hasRole('PROFESSOR')")
	public ModelAndView lista() {
		List<Usuario> usuarios = ur.findAll();
		ModelAndView md = new ModelAndView("usuarios/lista");
		md.addObject("usuarios", usuarios);
		return md;
	}
	
	@GetMapping("/{id}")
	@PreAuthorize("hasRole('PROFESSOR')")
	public ModelAndView selecionarUsuario (@PathVariable Long id) {
		ModelAndView md = new ModelAndView();
		
		Optional<Usuario> usuarioOpt = ur.findById(id);
		if(usuarioOpt.isEmpty()) {
			md.setViewName("redirect:/usuarios");
			return md;
		}
		
		md.setViewName("usuarios/edit");
		md.addObject("usuario", usuarioOpt.get());
		md.addObject("cargos", cr.findAll());
		
		return md;
		
	}
	
	@PostMapping("/{id}")
	@PreAuthorize("hasRole('PROFESSOR')")
	public String salvarPapeis(Usuario usuarioForm) {
		
		Optional<Usuario> usuarioOpt = ur.findById(usuarioForm.getId());
		if(usuarioOpt.isEmpty()) {
			return "redirect:/usuarios";
		}
		
		Usuario usuario = usuarioOpt.get();
		usuario.setPapeis(usuarioForm.getCargos());
		
		ur.save(usuario);
		
		return "redirect:/usuarios/{id}";
	}
}
