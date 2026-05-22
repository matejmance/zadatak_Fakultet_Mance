import java.util.ArrayList;
import java.util.Collections;

public class Fakultet {
    public static void main(String[] args){
        ArrayList<Osoba> clanoviFakulteta = new ArrayList<>();

        Student s1 = new Student("Luka",21,"Horvat","024589731", 2);
        Student s2 = new Student("Marta",22,"Kovačević","019846275", 3);
        Profesor p1 = new Profesor("Ivan", 48, "Babić", "Programiranje u Javi", 1800.50);
        Profesor p2 = new Profesor("Ana", 42, "Petrović", "Baze podataka", 1950.75);

        clanoviFakulteta.add(s1);
        clanoviFakulteta.add(s2);
        clanoviFakulteta.add(p1);
        clanoviFakulteta.add(p2);

        for(Osoba osoba : clanoviFakulteta){
            System.out.println(osoba.predstaviSe());
        }

        System.out.println("NAKON SORTIRANJA: ");

        Collections.sort(clanoviFakulteta);

        for(Osoba osoba : clanoviFakulteta){
            System.out.println(osoba.predstaviSe());
        }


    }
}
