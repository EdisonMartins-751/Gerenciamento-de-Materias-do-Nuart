package ifrn.pi.projeto.config;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;

import ifrn.pi.projeto.models.Usuario;
import ifrn.pi.projeto.repository.UsuarioRepository;

@Service
public class UsuarioDetailServiceImpl implements UserDetailsService{

	@Autowired
	private UsuarioRepository ur;

	@Override
	public UserDetails loadUserByUsername(String username) throws UsernameNotFoundException {
		
		Usuario u = ur.findByMatricula(username);
		
		if(u == null) {
			throw new UsernameNotFoundException("Usuário não encontrado.");
		}
		
		return u;
	}
	
}
