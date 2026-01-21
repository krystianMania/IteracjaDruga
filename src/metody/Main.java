package metody;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
    dodawanie(5,15);
    dodawanie(-6,8);
        System.out.println("\n");
        System.out.println("Kwadrat liczby to " + policzKwadrat(9));
        System.out.println("\n");
        System.out.println("Wynik potegowania to " + policzPotege(2.5, 3));
        System.out.println("\n");
        prawo("Prawo podatkowe ", "Niemcy");
    }

    //1. Czym są metody?
    //2. Zapoznaj się z metodą void
    //3. Zapoznaj się z metodą która zwraca deklarowany typ np. String, int, double
    //4. Na czym polega podawanie parametrów do metody?
    //bonus task: Czym jest przeciążanie metod


    //1. CZYM SA METODY I ICH BUDOWA
    // Metoda to fragmenty kodu, ktore wykonuja pewne zadania nie moga znajdowac sie w ciele innej metody PAMIETAJ ZEBY ODDZIELAC
    // Argumenty zawsze mają postać <typ argumentu> <nazwa argumentu>,
    // jeśli występuje więcej argumentów oddzielone są one przecinkiem

    // BUDOWA METODY
    //               zwracany typ    nazwa metody    argumenty metody
    //public static      void           main          (String[] args){
    //                                             <--- cialo metody
    //}

    // bez void na koncu znajduje sie RETURN a za nim co ma nam zwracac dana metoda

    //STATIC
    // -moga byc wywolywane bez tworzenia obiektu danej klasy
    // -moga byc wykorzystawane tylko do innych statycznych skaldowaych klasy (musza miec static)

    //2. METODA VOID
    // Metoda void odnosi sie do do braku zwracanej wartosci przez nasza metode lub zwracaniu null
    // rownowazne temu ze zwraca undefined, ale wykonuje to co w niej zawarte
    // wazne przy woidzie musimu uzywac sout
    public static void dodawanie(int numer1, int numer2){
        System.out.println(numer1 + numer2);
    }

    //3. Metdoy zwracajace deklarowany typ

    // INT
    public static int policzKwadrat(int liczba){
        System.out.println("Liczymy liczbe1 do liczby2 " + liczba);
        return liczba * liczba; // Math.pow odnosi sie do double
    }

    // DOUBLE

    public static double policzPotege(double liczba1, double liczba2){
        System.out.println("Liczymy szescian z liczby " + liczba1 + " do " + liczba2);
        return Math.pow(liczba1, liczba2);
    }

    // STRING

    public static String prawo(String nazwa, String autor){
        System.out.println(nazwa + " " + autor);
        return nazwa + autor;
    }


    //4. PODAWANIE PARAMETROW
    // Podawanie parametrow polega na przypisaniu ich w odpowiednicm miesjcu tak jak w przypadku JOptionPane
    // nie wiem do konca jak to opisac ???
    // nie mozna mieszac typow danych w metodach


    //5. PRZECIAZENIE METOD
    // Jest to tworzenie metody o tej samej nazwie jednak o innych typach argumentow

}