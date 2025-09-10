import java.util.*;

public class Main {
    public static void main(String[] args) {
        alumnos alum1 = new alumnos(1,"Josep",100);
        alumnos alum2 = new alumnos(2,"Leo",  70);
        alumnos alum3 = new alumnos(3,"Jorge", 90);
        alumnos alum4 = new alumnos(4,"Uzziel", 50);
        alumnos alum5 = new alumnos(5,"Angel", 80);
        alumnos alum6 = new alumnos(6,"Robert",  95);

        List<alumnos> agenda = new ArrayList<>();
        agenda.add(alum1);
        agenda.add(alum2);
        agenda.add(alum3);
        agenda.add(alum4);
        agenda.add(alum5);
        agenda.add(alum6);

        System.out.println("Lista original:");
        for (alumnos a : agenda) {
            System.out.println(a);
        }

        System.out.println("----------------------------");
//se crea una variable de suma donde mandamos a llamar la calificacion de los alumnos mediante el constructor y se van sumando en la varianle suma
        double suma = 0;
        for (alumnos a : agenda) {
            suma += a.getCalificacion();
        }
//se crea la variable promedio donde de la suma total obtenida de los alumnos se saca el promedio mediante el tamaño de la lista
        double promedio = suma /6;
        System.out.println("Promedio: " + promedio);

        agenda.remove( 3);
        System.out.println("----------------------------");


        System.out.println("Lista despues de eliminar reprobados:");
        for (alumnos a : agenda) {
            System.out.println(a);
        }
    }
}
