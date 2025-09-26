package Ejercicios;

import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.math.BigInteger;
import java.nio.ByteBuffer;
import java.util.Arrays;

/**
 * Realiza un programa en Java que lea la cabecera de un fichero PDF y 
 * verifique si realmente se trata de un archivo PDF válido. Para que un archivo sea
 *  un PDF válido, debe comenzar con la siguiente secuencia de bytes: {37, 80, 68, 70}. 
 *  Si la cabecera no coincide con esta secuencia, el programa debe informar al usuario de que el 
 *  archivo no es válido (1 punto)Este programa utiliza la clase FileInputStream para leer los
 * @author Danel Irasuegui
 */
public class UD01_TE1_03 {
 
    public static void main(String[] args) {
    	//File inputFile = new File ("fichero2.txt");
    	File inputFile = new File ("irasuegui_axpe_danel_DI01_TareaEvaluativa01.pdf");
 
        int[] pdfSignature = {37, 80, 68, 70}; //cabecera de PDF en decimal
 
        try (
            InputStream inputStream = new FileInputStream(inputFile);
        ) {
            int[] pdfHeader = new int[4];
 
            // lee los 8 primeros enteros decimales como cabecera de PNG
            for (int i = 0; i < 4; i++) {
                pdfHeader[i] = inputStream.read();
            }
 
            if (!Arrays.equals(pdfHeader, pdfSignature)) {
            	System.out.println("No es un fichero PDF");
                System.exit(-1);
            } else {
            	System.out.println("Si es un fichero PDF");
                System.exit(-1);
            }
 
 
        } catch (IOException ex) {
            ex.printStackTrace();
        }
    }
}