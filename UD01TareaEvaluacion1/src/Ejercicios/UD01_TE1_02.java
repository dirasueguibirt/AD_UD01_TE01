package Ejercicios;

import java.io.*; 

/**
 * Crea un programa en Java que lea un archivo de texto y determine 
 * cuál es la palabra más larga que contiene. El programa debe mostrar esa palabra por pantalla.
 * @author Danel Irasuegui
 */

public class UD01_TE1_02 {
	public static void main(String[] args ) throws IOException {
		File ficheroLectura = new File("fichero2.txt");
		
		String palabraLarga= "";
		
		BufferedReader br = new BufferedReader(new FileReader(ficheroLectura));
		
		String linea;
		
		while((linea = br.readLine()) != null) {
			String[] palabras = linea.split(" ");
			for (String palabra : palabras) {
				if(palabra.length() > palabraLarga.length()) {
					palabraLarga = palabra;
				}
			}
		}
		System.out.println(palabraLarga);
				
		//System.out.println("Ejercicio");
	}
	
	
}