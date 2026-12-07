package ifrn.pi.projeto.config;

import java.util.List;

import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

import ifrn.pi.projeto.models.Cargo;
import ifrn.pi.projeto.repository.CargoRepository;

@Component
public class DataInitializer implements CommandLineRunner {

	private final CargoRepository cr;

	public DataInitializer(CargoRepository cr) {
		this.cr = cr;
	}

	@Override
	public void run(String... args) {
		for (String nome : List.of("ROLE_ALUNO", "ROLE_BOLSISTA", "ROLE_PROFESSOR")) {
			if (cr.findByNome(nome) == null) {
				Cargo c = new Cargo();
				c.setNome(nome);
				cr.save(c);
			}
		}
	}

}