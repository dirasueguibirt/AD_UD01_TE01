package Ejercicios;

import java.io.File;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.io.RandomAccessFile;
/*import java.io.IOException;
import java.io.InputStream;
import java.math.BigInteger;
import java.nio.ByteBuffer;
import java.util.Arrays;*/

/**
 * Realiza un programa en java para guardar datos de personajes en un fichero aleatorio, dale el nombre Marvel.dat. 
 * Introduce la información de los personajes a partir de los arrays que se te proporcionan en la plataforma Moodle. 
 * Cuando termine de realizar la carga de datos deberá informar al usuario de que la carga se ha realizado satisfactoriamente o no. 
 * Los datos por cada personaje son: (1,5 puntos)
 * Id:			Numero Entero.
	DNI: 			String [9].
	Nombre: 		String[10].
	Identidad secreta: 	String[20].
	Tipo: 			String[10]
	Peso: 			Numero Entero.
	Altura: 		Numero Entero
	
	Arrays con los datos a insertar en el fichero
-----------------------------------------------------

SUPERHEROES
---------
	int [] ids= {1, 2, 3, 4, 5, 6, 7};
	String[] dnis= {"01010101A", "03030303C", "05050505E", "07070707G", "02020202B", "04040404D", "06060606F"};
	String[] noms= {"Spiderman", "Green Goblin", "Storm", "Wolverine", "Mystique", "IronMan", "Mandarin"};
	String[] identidades = {"Peter Parker", "Norman Osborn", "Ororo Munroe","James Howlett", "Raven Darkholme", "Tony Stark", "Zhang Tong"};
	String[] tipos = {"heroe","villano","heroe","heroe","villano","heroe","villano"};
	int[] pesos = {76,84,66,136,78,102,70};
	int[] alturas = {178,183,156,152,177,182,188};
 * @author Danel Irasuegui
 */
public class UD01_TE1_4a {
	public static void main(String[] args) {
		//Definimos el fichero de salida, que en este caso será Marvel.dat
		File outputFile = new File ("Marvel.dat");
		
		//pegamos los arrays facilitados en la Tarea de Evaluación
		int [] ids= {1, 2, 3, 4, 5, 6, 7};
		String[] dnis= {"01010101A", "03030303C", "05050505E", "07070707G", "02020202B", "04040404D", "06060606F"};
		String[] noms= {"Spiderman", "Green Goblin", "Storm", "Wolverine", "Mystique", "IronMan", "Mandarin"};
		String[] identidades = {"Peter Parker", "Norman Osborn", "Ororo Munroe","James Howlett", "Raven Darkholme", "Tony Stark", "Zhang Tong"};
		String[] tipos = {"heroe","villano","heroe","heroe","villano","heroe","villano"};
		int[] pesos = {76,84,66,136,78,102,70};
		int[] alturas = {178,183,156,152,177,182,188};
		
		//Usamos RandomAccessFile para escribir en el fichero
		try (RandomAccessFile raf = new RandomAccessFile (outputFile, "rw")) {
			//Escribimos los daots de los personajes en el ficehro
			
			//creamos una linea por cada superheroe
			for (int i = 0; i < ids.length; i++) {
				raf.writeInt(ids[i]);               // Escribimos el ID
	            raf.writeUTF(dnis[i]);              // Escribimos el DNI
	            raf.writeUTF(noms[i]);              // Escribimos el nombre
	            raf.writeUTF(identidades[i]);       // Escribimos la identidad secreta
	            raf.writeUTF(tipos[i]);             // Escribimos el tipo (héroe o villano)
	            raf.writeInt(pesos[i]);             // Escribimos el peso
	            raf.writeInt(alturas[i]);           // Escribimos la altura
			}
			
			System.out.println("La carga de los personajes ha terminado correctamente.");
		} catch (IOException e) {
            System.err.println("Error al guardar los datos en el fichero: " + e.getMessage());
        }
	}
	

}