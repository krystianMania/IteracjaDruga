package scanner;

import java.io.BufferedReader;
import java.io.File;
import java.io.FileReader;
import java.io.FileWriter;
import java.sql.Array;
import java.util.Locale;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        // System.in - polecenie dla scannera ktore ustawia go ze dane bada zaczytywane z konsoli
        Scanner scanner = new Scanner(System.in);
        scanner.useLocale(Locale.US);

        // nextLine() wczytuje caly wiersz stringowy
//        System.out.println("wprowadz wiersz");
//        String tekstWiersza = scanner.nextLine();
//        System.out.println("wprowadzony wiersz to: " + tekstWiersza);

        // next() wczytuje pojedyncze slowo do wystapienia WhiteSpace (spacja tabulator enter)
//        System.out.println("wprowadz wiersz");
//        String tekstWiersza = scanner.next();
//        System.out.println("wprowadzony wiersz to: " + tekstWiersza);

        // nextInt() wczutuje liczbe calkowita
//        System.out.println("podaj liczbe");
//        int liczbaInt = scanner.nextInt();
//        System.out.println("wprowadzona liczba to: " + liczbaInt);

        // nextDouble() wczytuje liczbe rzeczywista
//        scanner.useLocale(Locale.US);
//        System.out.println("podaj liczbe");
//        double liczbaDouble = scanner.nextDouble();
//        System.out.println("wprowadzona liczba to: " + liczbaDouble);


//       String imie = "Grzegorz";
//
//		//metoda length() - zwraca długosc Stringa
//		System.out.println("Długosc imienia: " + imie.length());
//
//		//metoda equals() zwraca true jesli dwa stringi sa takie same, WAZNE tym porównujemy Stringi a nie ==
//		System.out.println("Czy dwa Stringi sa rowne? " + imie.equals("Grzegorz"));
//
//		//metoda charAt(x) zwraca chara o indeksie x, Stringi tez indeksujemy 0 jak tablice
//		System.out.println(imie.charAt(2));


        // ZadanieDomowe

        // 1 Wczytaj skanerem 3 napisy, wyswietl ten ktory jest najdluzszy

//        System.out.println("podaj pierwszy napis");
//        String napis1 = scanner.nextLine();
//        System.out.println("podaj drugi napis");
//        String napis2 = scanner.nextLine();
//        System.out.println("podaj trzeci napis");
//        String napis3 = scanner.nextLine();
//
//        // napis1 > napis2 && napis1 > napis3
//        // Najdluzszy napis to: + napis1
//        if (napis1.length() > napis2.length() && napis1.length() > napis3.length()) {
//            System.out.println("najdluzszy napis to:" + napis1);
//        } else if (napis2.length() > napis1.length() && napis2.length() > napis3.length()) {
//            System.out.println("najdluzszy napis to: " + napis2);
//        } else {
//            System.out.println("najdluzszy napis to: " + napis3);
//        }


        // 2 Wczytaj skanerem 3 liczby typu int, wyswietl ich sume na konsoli

//        System.out.println("podaj pierwsza liczbe: ");
//        int liczba1 = scanner.nextInt();
//        System.out.println("podaj druga liczbe: ");
//        int liczba2 = scanner.nextInt();
//        System.out.println("podaj trzecia liczbe: ");
//        int liczba3 = scanner.nextInt();
//
//        int suma = liczba1 + liczba2 + liczba3;
//
//        System.out.println("Suma z podanych liczb: " + liczba1 + "," + liczba2 + "," + liczba3 + " wynosi: " + suma);


        // 3 Stwórz kalkulator za pomocą skanera, uzytkownik wprowadza liczbe (double), znak, druga liczbe
        // w zaleznosci od tego czy poda +,-,/,* to wykonujemy taka operacje matematycna

        scanner.useLocale(Locale.US);
        System.out.println("podaj pierwsza liczbe ");
        double liczba1 = scanner.nextDouble();
        System.out.println("podaj znak dzialania (dostepne: +, -, /, *)");
        char znak = scanner.next().charAt(0);
        System.out.println("podaj druga liczbe");
        double liczba2 = scanner.nextDouble();

        if (znak == '+'){
            System.out.println("wynik dodawania to " + (liczba1+liczba2));
        } else if (znak == '-') {
            System.out.println("wynik odejmowania to " + (liczba1-liczba2));
        } else if (znak == '/') {
            System.out.println("wynik dzielenia to " + (liczba1/liczba2));
        } else if (znak == '*') {
            System.out.println("wynik mnozenia to " + (liczba1*liczba2));
        }else {
            System.out.println("nie mozna wykonac dzialania");
        }


        // * Uzytkownik wprowadza liczby. Na poczatku uzytkownik deklaruje ile liczb chce wprowadzic. Nastepnie wprowadza
        // tyle liczb ile podac. Chcemy policzyc ich sume, element najmniejsz, najwiekszy oraz srednia arytmetyczna.
        // input 4
        // 1 2 3 5
        // output suma: 11, min: 1, max: 5, srednia: 2.75

//        System.out.println("ile liczb chcesz wprowadzic");
//        int n = scanner.nextInt();
//
//        double[] array = new double[n];
//        for (int i = 0; i < array.length; i++){
//            System.out.println("podaj nastepna liczbe ");
//            array[i] = scanner.nextDouble();
//        }
//
//        double max = array[0];
//        double min = array[0];
//        double suma = 0;
//
//        for (double element : array) {
//            suma += element;
//
//            if (min > element) {
//                min = element;
//            }
//
//            if (max < element) {
//                max = element;
//            }
//        }
//
//        double srednia = suma/array.length;
//
//        System.out.println("suma: " + suma + " min: " + min + " max: " + max + " srednia : " + srednia);


        // Zapis i odczyt danych z pliku, File, FileWriter, BufferedReader oraz odczytywanie pliku za pomoca scannera ;)

        // Przy pomocy scannera
        // Scanner odczyt = new Scanner(new File(nazwaPliku))
        // String tekst = odczyt.nextLine();

        // File
        // Klasa File w Java reprezentuje ścieżkę do pliku lub katalogu w systemie plików.
        // Możesz jej użyć do operacji na plikach, takich jak sprawdzanie istnienia pliku, uzyskiwanie informacji o pliku, tworzenie/usuwanie plików itp.

        // File plik = new File(nazwapliku);
        // Scanner in = new Scanner(plik);

        // FileWriter
        // Klasa FileWriter w Java służy do zapisywania danych tekstowych do pliku. Możesz utworzyć obiekt FileWriter,
        // który odnosi się do określonego pliku i zapisuje tekst do niego.
        // Musisz pamiętać, że ta klasa nie jest zalecana do zapisywania dużych ilości danych, ponieważ nie jest zoptymalizowana pod kątem wydajności.

        //              nazwa
        // FileWriter fileWriter = new FileWriter(plik) // dodajemy to co zapiszemy w nawiasie do pliku ktory mamy zapisany pod nazwa plik
        // fileWriter.write("aksasksdskd");

        // BufferedReader
        // Klasa BufferedReader jest używana do odczytywania danych z pliku tekstowego w sposób efektywny i wydajny.
        // Pomaga uniknąć częstego dostępu do dysku poprzez buforowanie danych. Odczytuje dane w większych porcjach, co przyspiesza proces odczytu.

        //                    nazwa
        // BufferedReader bufferedReader = new BufferedReader(new FileReader(nazwaPliku))


    }
}