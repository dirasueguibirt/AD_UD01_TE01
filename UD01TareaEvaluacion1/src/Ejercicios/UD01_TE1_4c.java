package Ejercicios;

import java.io.File;

import java.io.IOException;
import java.io.RandomAccessFile;
import java.util.Scanner;


/**
 * Realiza un programa en Java que te permita visualizar los personajes de un tipo concreto (héroe o villano). 
 * El programa recibe desde la línea de comandos el tipo de personaje y visualiza cuantos personajes hay de dicho tipo y 
 * todos los datos de dichos personajes. Verifica que exista dicho tipo en el fichero, 
 * si no existe saca un mensaje de error por pantalla. (1,5 puntos)
 * @author Danel Irasuegui
 */
public class UD01_TE1_4c {
	public static void main(String[] args) {
		
		Scanner scanner = new Scanner(System.in);

        // Pedir tipo al usuario
        System.out.print("Introduce el tipo de personaje que deseas buscar: ");
        String tipoBuscado = scanner.nextLine().toLowerCase().trim();

        File fichero = new File("Marvel.dat");

        int contador = 0;

        try (RandomAccessFile raf = new RandomAccessFile(fichero, "r")) {
            // Primera pasada: contar personajes del tipo
            while (raf.getFilePointer() < raf.length()) {
                raf.readInt();      // id
                raf.readUTF();      // dni
                raf.readUTF();      // nombre
                raf.readUTF();      // identidad secreta
                String tipo = raf.readUTF();
                raf.readInt();      // peso
                raf.readInt();      // altura

                if (tipo.equalsIgnoreCase(tipoBuscado)) {
                    contador++;
                }
            }
        } catch (IOException e) {
            System.err.println("Error al acceder al fichero: " + e.getMessage());
            scanner.close();
            return;
        }

        if (contador == 0) {
            System.out.println("No se encontraron personajes del tipo '" + tipoBuscado + "'.");
        } else {
            System.out.println("Se han encontrado " + contador + " " + tipoBuscado + "s.");

            try (RandomAccessFile raf = new RandomAccessFile(fichero, "r")) {
                while (raf.getFilePointer() < raf.length()) {
                    int id = raf.readInt();
                    String dni = raf.readUTF();
                    String nombre = raf.readUTF();
                    String identidadSecreta = raf.readUTF();
                    String tipo = raf.readUTF();
                    int peso = raf.readInt();
                    int altura = raf.readInt();

                    if (tipo.equalsIgnoreCase(tipoBuscado)) {
                        // Imprimir en formato pedido
                        System.out.println("Personaje[dni=" + dni +
                                ", nombre=" + nombre +
                                ", identidadSecreta=" + identidadSecreta +
                                ", tipo=" + tipo +
                                ", peso=" + peso +
                                ", altura=" + altura + "]");
                    }
                }
            } catch (IOException e) {
                System.err.println("Error al leer el fichero: " + e.getMessage());
            }
        }

        scanner.close();
    }
	

}