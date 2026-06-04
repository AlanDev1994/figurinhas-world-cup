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
		
		List<String> listaFigurinhasRepetidasAmigo = listaFigurinhas(figurinhasRepetidasAmigo) ;
		List<String> listaFaltantes = listaFigurinhas(faltantes);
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
	
	public List<String> listaFigurinhas (String figurinhas){
		
		List<String> listaFigurinhasLidas = new ArrayList<String>();
		
        String prefixo = figurinhas.split(":")[0].trim();
        String numeros = figurinhas.split(":")[1].trim();
        for (String numero : numeros.split(",")) {
            listaFigurinhasLidas.add(prefixo + numero.trim());
        }
		
		return listaFigurinhasLidas;
	}
	
}
