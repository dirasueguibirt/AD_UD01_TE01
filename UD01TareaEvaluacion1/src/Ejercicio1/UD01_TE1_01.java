package Ejercicio1;

import java.io.*;

public class UD01_TE1_01 {
	public static void main(String[] args) throws IOException {
		File ficheroSource = new File("fichero1.txt");
		FileReader fic = new FileReader(ficheroSource);
		
		char[] contenido = new char[(int) ficheroSource.length()];
		
		fic.read(contenido);
		for (int i = contenido.length -1; i >= 0; i--) {
			System.out.print(contenido[i]);
		}
		
		fic.close();
		
		
		//System.out.println("Hol");
	}
}