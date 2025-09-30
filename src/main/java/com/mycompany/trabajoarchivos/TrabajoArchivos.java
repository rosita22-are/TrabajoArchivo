

package com.mycompany.trabajoarchivos;


import java.io.FileWriter;
import java.io.FileReader;
import java.io.BufferedReader;
import java.io.IOException;

public class TrabajoArchivos {
    public static void main(String[] args) {
        // Nombre del archivo
        String nombreArchivo = "my_notes.txt";

        // Escritura en el archivo
        try {
            // FileWriter permite escribir texto en un archivo
            FileWriter escritor = new FileWriter(nombreArchivo);

            // Escribimos al menos tres líneas en el archivo
            escritor.write("Primera nota personal: aprender Java.\n");
            escritor.write("Segunda nota personal: practicar con archivos.\n");
            escritor.write("Tercera nota personal: mejorar la lógica de programación.\n");

            // Cerramos el archivo después de escribir
            escritor.close();
            System.out.println("Archivo creado y notas escritas correctamente.");
        } catch (IOException e) {
            System.out.println("Ocurrió un error al escribir en el archivo.");
            e.printStackTrace();
        }

        // Lectura del archivo
        try {
            // FileReader abre el archivo y BufferedReader permite leer línea por línea
            FileReader lector = new FileReader(nombreArchivo);
            BufferedReader buffer = new BufferedReader(lector);

            String linea;

            System.out.println("\nContenido del archivo:");
            // Leemos cada línea hasta que no haya más (null)
            while ((linea = buffer.readLine()) != null) {
                System.out.println(linea);
            }

            // Cerramos el archivo después de leer
            buffer.close();
            lector.close();

        } catch (IOException e) {
            System.out.println("Ocurrió un error al leer el archivo.");
            e.printStackTrace();
        }
    }
}    

