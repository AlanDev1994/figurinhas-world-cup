package br.com.figurinhasworldcup.manager;

import java.io.BufferedReader;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.FileReader;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

import org.springframework.stereotype.Service;

@Service
public class ComparaFigurinhasManager {

	public List<String> ComparaFigurinhas(String  figurinhasRepetidasAmigo, String faltantes) {
		
		String repetidasTeste= "FWC: 1 RSA: 4, 10 QAT: 10, 15 SUI: 2 BRA: 2, 11 TUR: 17 SWE: 8, 11, 12 TUN: 10, 15 CPV: 11 URU: 4 IRQ: 6 NOR: 4 ARG: 19 ALG: 5, 9, 18 AUT: 11, 20 JOR: 20 UZB: 4";
		String faltantesTeste= "FWC: 1 RSA: 4, 10 QAT: 10, 15 SUI: 2 BRA: 2, 11 TUR: 17 SWE: 8, 11, 12 TUN: 10, 15 CPV: 11 URU: 4 IRQ: 6 NOR: 4 ARG: 19 ALG: 5, 9, 18 AUT: 11, 20 JOR: 20 UZB: 4";		
		
		List<String> listaFigurinhasRepetidasAmigo = listaFigurinhas(figurinhasRepetidasAmigo.replaceAll(":\\s+", ":").replaceAll(",\\s+", ",")) ;
		List<String> listaFaltantes = listaFigurinhas(faltantes.replaceAll(":\\s+", ":").replaceAll(",\\s+", ","));
		List<String> listaFigurinhasReceber = new ArrayList<String>();
		
		for(int i=0; i<listaFaltantes.size(); i++ ) {
			if(listaFigurinhasRepetidasAmigo.contains(listaFaltantes.get(i))) {
				listaFigurinhasReceber.add(listaFaltantes.get(i));
			}
		}
				
		return listaFigurinhasReceber;
	}
	
	public List<String> lerTxtFigurinhasCopa(){
		
		List<String> listaFigurinhasLidas = new ArrayList<String>();
		
		String caminhoArquivo = "C:\\estudos\\figurinhas-txt\\figurinhas.txt";
		
		try (BufferedReader br = new BufferedReader(new FileReader(caminhoArquivo))) {
            String linha;
            
            
            while ((linha = br.readLine()) != null) {
                String prefixo = linha.split(":")[0].trim();
                String numeros = linha.split(":")[1].trim();
                
                for (String numero : numeros.split(",")) {
                    listaFigurinhasLidas.add(prefixo + numero.trim());
                }
                
            }

        } catch (IOException e) {
            e.printStackTrace();
        }
		
		return listaFigurinhasLidas;
	}
	
	public List<String> listaFigurinhas(String figurinhas) {

	    List<String> lista = new ArrayList<>();
	    String[] grupos = figurinhas.split("(?=[A-Z]{3}:)");
	    
	    for (String grupo : grupos) {
	        grupo = grupo.trim();
	        if (grupo.isEmpty()) {
	            continue;
	        }

	        String prefixo = grupo.split(":")[0].trim();
	        String numeros = grupo.split(":")[1].trim();

	        for (String numero : numeros.split(",")) {
	            lista.add(prefixo + numero.trim());
	        }
	    }

	    return lista;
	}
	
}
