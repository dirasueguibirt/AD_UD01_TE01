package Ejercicios;

import java.io.File;

import java.io.IOException;
import java.io.RandomAccessFile;
import java.util.Scanner;


/**
 * Desde la editorial quieren tener controlado el peso de sus personajes, ya que últimamente han hecho algún exceso que otro. 
 * Realiza un programa en java que te permita modificar los datos de un personaje. 
 * El programa recibe desde la línea de comandos el dni y el peso del último mes. Si el personaje no existe devolverá un mensaje de error, 
 * sino mostrará en la consola el nombre del personaje y cuantos kilos ha engordado, adelgazado o si se mantiene en su peso. (1,5 puntos)
 * @author Danel Irasuegui
 */
public class UD01_TE1_4b {
	public static void main(String[] args) {
		//Iniciamos la clase Scanner para poder accedr al teclado
		Scanner scanner = new Scanner(System.in);
		
		//Pedimos y guardamos los valores de DNI y peso nuevo
        System.out.print("Introduzca el DNI (con letra) del personaje para control de peso: ");
        String dniBuscado = scanner.nextLine();
        
        System.out.print("Introduzca su peso actual: ");
        int nuevoPeso = scanner.nextInt();
        
        
        //Vamos al fichero para identificar el DNI, si existe, vemos el peso y comparamos para sacar la diferencia y luego actuaizar el fichero
        File file = new File("Marvel.dat");

        try (RandomAccessFile raf = new RandomAccessFile(file, "rw")) {
            boolean encontrado = false;

            while (raf.getFilePointer() < raf.length()) {
                long posicionInicio = raf.getFilePointer();

                int id = raf.readInt();
                String dni = raf.readUTF();
                String nombre = raf.readUTF();
                String identidad = raf.readUTF();
                String tipo = raf.readUTF();
                int pesoAntiguo = raf.readInt();
                int altura = raf.readInt();

                if (dni.equals(dniBuscado)) {
                    encontrado = true;

                    int diferencia = nuevoPeso - pesoAntiguo;


                    if (diferencia > 0) {
                        System.out.println(nombre + " ha engordado " + diferencia + " kilos.");
                    } else if (diferencia < 0) {
                        System.out.println(nombre + " ha adelgazado " + (-diferencia) + " kilos.");
                    } else {
                        System.out.println(nombre + " se mantiene en su peso anterior.");
                    }

                    // Volver a la posición del peso y actualizarlo
                    long posicionPeso = raf.getFilePointer() - 8; // Retrocede para llegar al peso
                    raf.seek(posicionPeso);
                    raf.writeInt(nuevoPeso); // Escribe el nuevo peso

                    break;
                }
            }

            if (!encontrado) {
                System.out.println("No se encontró ningún personaje con el DNI " + dniBuscado);
            }

        } catch (IOException e) {
            System.err.println("Error al acceder al fichero: " + e.getMessage());
        }

        scanner.close();

	}
	

}