package Ejercicios;

import java.io.*; 

/**
 * Escribe un programa en Java que lea una línea de texto desde un archivo y 
 * devuelva la misma línea, pero con las palabras invertidas individualmente. 
 * Es decir, si el archivo contiene "Hola Mundo", el archivo de salida debería contener "aloH odnuM".
 * @author Danel Irasuegui
 */

public class UD01_TE1_01 { 
	public static void main(String[] args) throws IOException {
		//Creamos los ficheros en la clase file correspondiente y su FileWriter y FileRead correspondiente. 
		File ficheroSource = new File("fichero1.txt"); 
		FileReader ficLectura = new FileReader(ficheroSource); 
		File ficheroSalida = new File("ficheroSalida1.txt"); 
		FileWriter ficEscritura = new FileWriter(ficheroSalida); 
		
		//Creamos un array con la longitud de caracteres que encuentra en el fichero de origen. 
		char[] contenido = new char[(int) ficheroSource.length()]; 
		
		//leemos el ficheroe introducimos los caracteres en el array 
		ficLectura.read(contenido); 
		
		//por cada caracter, escribimos en el fichero de destino 
		for (int i = contenido.length -1; i >= 0; i--) { 
			//System.out.print(contenido[i]); 
			ficEscritura.write(contenido[i]); 
		} 
		
		ficLectura.close(); 
		ficEscritura.close(); 
	} 
}