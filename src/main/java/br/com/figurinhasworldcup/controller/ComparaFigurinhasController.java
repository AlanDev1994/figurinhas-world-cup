package br.com.figurinhasworldcup.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;
import br.com.figurinhasworldcup.manager.ComparaFigurinhasManager;
import br.com.figurinhasworldcup.response.ComparaFigurinhasResponse;

@CrossOrigin(origins = "http://localhost:5173")
@RestController
public class ComparaFigurinhasController {

	@Autowired
	private ComparaFigurinhasManager comparaFigurinhasManager;
	
	@PostMapping("/ler-figurinhas")
	public ResponseEntity<List<String> > lerFigurinhasTxt(@RequestBody ComparaFigurinhasResponse comparaFigurinhasResponse) {
				
		 List<String> result = comparaFigurinhasManager.ComparaFigurinhas(comparaFigurinhasResponse.getFigurinhasRepetidasAmigo(), comparaFigurinhasResponse.getFigurinhasFaltantes());
		
		return new ResponseEntity<>(result, HttpStatus.OK);
	}

}
