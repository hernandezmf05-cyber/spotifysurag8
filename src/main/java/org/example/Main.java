package org.example;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {

        // NECESIDADES (Intentar no pasarme de 50 lineas de codigo)
        Scanner pedirDato = new Scanner(System.in);
        ArrayList<HashMap< String, Object >> canciones = new ArrayList<>();

        String decision= "entrar";

        while(!decision.equals("salir")){

            System.out.print("Digita SALIR si quieres terminar de lo contrario digita cualquier cosar: ");
            decision= pedirDato.nextLine();
            System.out.println("digitaste " + decision);

            if (decision.equals("salir")){
                break;
            }
            //llenando o cargando el diccionario
            HashMap<String,Object> cancion = new HashMap<>();

            System.out.print("Digita el nombre de la canción: ");
            cancion.put("nombre", pedirDato.nextLine());

            System.out.print("Digita el artista de la canción: ");
            cancion.put("artista", pedirDato.nextLine());

            System.out.print("Digita el genero de la canción: ");
            cancion.put("genero", pedirDato.nextLine());

            System.out.print("Digita el año del lanzamiento: ");
            cancion.put("añoLanzamiento", pedirDato.nextLine());

            System.out.print("Digita la clasificacion de la edad: ");
            cancion.put("clasificacion",pedirDato.nextLine());

            System.out.print("Digita el id de la canción: ");
            cancion.put("id", pedirDato.nextInt());

            System.out.print("Digita la duración de la canción en minutos: ");
            cancion.put("duracion", pedirDato.nextDouble());

            pedirDato.nextLine();

            // se carga lista
            canciones.add(cancion);
            System.out.println("cancion agregada a la lista con exito");

            //mostrando la lista
            System.out.println(canciones);


        }

    }
}