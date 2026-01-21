package pdpliki;

import java.io.*;
import java.util.Random;

public class Main {
    public static void main(String[] args) throws IOException {

        // TODO: zadania
        // ZAD 1: Stworz 2 tablice ktore zawieraja liczby calkowite po czym dodaj te 2 tablice nastepnie zapisz wyniki w pliku

//        int[] liczby1 = new int[7];
//        int[] liczby2 = new int[7];
//        int[] sumaliczb = new int[7];
//
//        for (int i = 0; i < (liczby1.length); i++) {
//            liczby1[i] = i + 1;
//        }
//
//        for (int i = 0; i < (liczby2.length); i++) {
//            liczby2[i] = i + 3;
//        }
//
//        for (int i = 0; i < (sumaliczb.length); i++) {
//            sumaliczb[i] = liczby1[i] + liczby2[i];
//        }
//
//        File plikLiczbyZad1 = new File("plikLiczbyZad1.txt");
//        if (!plikLiczbyZad1.exists()) {
//            plikLiczbyZad1.createNewFile();
//        }
//
//        FileWriter zapisSuma = new FileWriter(plikLiczbyZad1, false);
//
//        for (int liczba : sumaliczb) {
//            zapisSuma.write(liczba + "\n");
//        }
//        zapisSuma.close();


        // ZAD 2: Stwórz kalkulator, który pozwala użytkownikowi wykonywać podstawowe operacje matematyczne
        // (dodawanie, odejmowanie, mnożenie, dzielenie) i zapisuje historię operacji w pliku. Użytkownik może również odczytać historię operacji.

//        Scanner scanner = new Scanner(System.in);
//
//        scanner.useLocale(Locale.US);
//        System.out.println("podaj pierwsza liczbe ");
//        double liczba1 = scanner.nextDouble();
//        System.out.println("podaj znak dzialania (dostepne: +, -, /, *)");
//        char znak = scanner.next().charAt(0);
//        System.out.println("podaj druga liczbe");
//        double liczba2 = scanner.nextDouble();
//
//        Double suma = liczba1 + liczba2;
//        Double roznica = liczba1 - liczba2;
//        Double iloraz = liczba1 / liczba2;
//        Double iloczyn = liczba1 * liczba2;
//
        File kalkulator = new File("kalkulator.wyniki.txt");
//
//        FileWriter zapisWynikow = new FileWriter(kalkulator, true);
//
//        if (znak == '+') {
//            System.out.println("wynik dodawania to " + (liczba1+liczba2));
//            zapisWynikow.write("wynik dodawania to: " + suma.toString() + "\n");
//            zapisWynikow.close();
//        } else if (znak == '-') {
//            System.out.println("wynik odejmowania to " + (liczba1-liczba2));
//            zapisWynikow.write("wynik odejmowania to: " + roznica.toString() + "\n");
//            zapisWynikow.close();
//        } else if (znak == '/') {
//            System.out.println("wynik dzielenia to " + (liczba1/liczba2));
//            zapisWynikow.write("wynik dzielenia to: " + iloraz.toString() + "\n");
//            zapisWynikow.close();
//        } else if (znak == '*') {
//            System.out.println("wynik mnozenia to " + (liczba1*liczba2));
//            zapisWynikow.write("wynik mnozenia to: " + iloczyn.toString() + "\n");
//            zapisWynikow.close();
//        } else {
//            System.out.println("nie mozna wykonac dzialania");
//            zapisWynikow.write("nie mozna wykonac dzialania" + "\n");
//            zapisWynikow.close();
//        }

        // ZAD 3 zapytaj o tekst i zapisz w pliku


//        Scanner scanner1 = new Scanner(System.in);
//
//        File zad3 = new File("zad3ZD");
//        if (!zad3.exists()){
//            zad3.createNewFile();
//        }
//        FileWriter zapisZad3 = new FileWriter(zad3, true);
//
//        System.out.println("podaj wyrazenie ");
//        zapisZad3.write(scanner1.nextLine());
//        zapisZad3.close();

        // ZAD 4 wyswietl w konsoli dane z pliku


//        BufferedReader odczytZad4 = new BufferedReader(new FileReader(kalkulator));
//        String wynikiZad4;
//
//        while ((wynikiZad4 = odczytZad4.readLine()) != null){
//            System.out.println(wynikiZad4);
//        }

        // ZAD 5 stworz plik z liczbami, odczytaj go i oblicz sume tych liczb

//        File numery = new File("numbers.txt");
//
//        if (!numery.exists()){
//            numery.createNewFile();
//        }
//
//        FileWriter zapisNumbers = new FileWriter(numery, false);
//        zapisNumbers.write("1\n2\n4\n15\n32");
//        zapisNumbers.close();
//
//        BufferedReader odczytZad5 = new BufferedReader(new FileReader(numery));
//        String liczbyZad5;
//        int suma = 0;
//
//        while ((liczbyZad5 = odczytZad5.readLine()) != null){
//            System.out.println(liczbyZad5);
//            suma += Integer.parseInt(liczbyZad5);
//        }
//
//        System.out.println("\n" + "Suma " + suma);

        // ZAD 6 Skopiuj plik

//        File kopiowanieZad6 = new File("skopiwonyPlik.txt");
//        if (!kopiowanieZad6.exists()) {
//            kopiowanieZad6.createNewFile();
//        }
//        FileWriter zapisWKopiowanie = new FileWriter(kopiowanieZad6, false);
//        BufferedReader odczytZad6 = new BufferedReader(new FileReader(kalkulator));
//        String tresc;
//
//        while ((tresc = odczytZad6.readLine()) != null) {
//            zapisWKopiowanie.write(tresc + "\n");
//        }
//        zapisWKopiowanie.close();


        // ZAD 7 Zabezpieczony zapis:
        //
        //Poproś użytkownika o wprowadzenie hasła.
        //Zapisz to hasło do pliku "password.txt" w formie zaszyfrowanej.

//        Scanner scan = new Scanner(System.in);
//
//        File hasla = new File("hasla.txt");
//        if (!hasla.exists()){
//            hasla.createNewFile();
//        }
//
//        FileWriter zapisHasla = new FileWriter(hasla, true);
//
//        System.out.println("podaj haslo");
//        String podaneHaslo = scan.next();
//
//        zapisHasla.write(podaneHaslo.replace(podaneHaslo, "haslo zastrzezone"));
//        zapisHasla.close();


        // ZAD 8 Statystyki słów:
        //
        //Wczytaj tekst z pliku "text.txt".
        //Podaj liczbę słów, znaków białych i znaków interpunkcyjnych w tekście.

//        File statystyka = new File("Statystyki.slow.txt");
//        if (!statystyka.exists()) {
//            statystyka.createNewFile();
//        }
//
//        int wystepujaceSlowa = 0;
//        int liczbaZnakowBialych = 0;
//        int liczbaZnakowInterpunkcyjnych = 0;
//
//        BufferedReader odczyt = new BufferedReader(new FileReader(statystyka));
//        String statyskaOdczyt;
//
//        while ((statyskaOdczyt = odczyt.readLine()) != null) {
//            String[] slowa = statyskaOdczyt.split("\\s+");   // "\\s+" jedna lub wiecej spacji badz innych bialych znakow
//
//            wystepujaceSlowa += slowa.length;
//            liczbaZnakowBialych += statyskaOdczyt.length() - statyskaOdczyt.replaceAll("\\s", "").length();  //
//            liczbaZnakowInterpunkcyjnych += statyskaOdczyt.length() - statyskaOdczyt.replaceAll("\\p{Punct}", "").length(); // "\\p" klasa znaku
//        }

//        System.out.println("liczba slow to: " + wystepujaceSlowa + "\n" + "liczba znakow bialych: " + liczbaZnakowBialych + "\n" + "liczba znakow interpunkcyjnych: " + liczbaZnakowInterpunkcyjnych);

        // TABLICE DWUWYMIAROWE

        // ZAD 9 zapisz tablice dwuwymiarowa w pliku
//
//        System.out.println("\n");
//
//        File tablicaDwuwymiarowa = new File("tablica.dwuwymiarowa.txt");
//        if (!tablicaDwuwymiarowa.exists()) {
//            tablicaDwuwymiarowa.createNewFile();
//        }
//        BufferedWriter zapis = new BufferedWriter(new FileWriter(tablicaDwuwymiarowa));
//
//        Random generator = new Random();
//        int[][] macierzDoZapisania = new int[5][5];
//
//        for (int i = 0; i < macierzDoZapisania.length; i++) {
//            for (int j = 0; j < macierzDoZapisania[0].length; j++) {
//                macierzDoZapisania[i][j] = generator.nextInt(101);
//                zapis.write(String.valueOf(macierzDoZapisania[i][j]) + " "); // zamienia wartosci intowe w Stringa, aby moc zamienic je w stringa
//                System.out.print(macierzDoZapisania[i][j] + " ");
//            }
//            zapis.newLine();
//            System.out.println();
//        }
//        zapis.close();
//
//        System.out.println("\n");

        // ZAD 10 przypisz wartosci z pliku do tablicy dwuwymiarowej

        File zad10Plik = new File("tablica.dwuwymiarowa.zad10.txt");
        if (!zad10Plik.exists()) {
            zad10Plik.createNewFile();
        }

        BufferedReader odczyt = new BufferedReader(new FileReader("tablica.dwuwymiarowa.zad10.txt"));
        String liczby;

        int[][] tabelaZad10 = new int[4][3];

        for (int i = 0; i < tabelaZad10.length; i++) {
            while ((liczby = odczyt.readLine()) != null) {
                String[] liczbyWPliku = liczby.split(" ");
                for (int j = 0; j < tabelaZad10[0].length; j++) {
                    tabelaZad10[i][j] = Integer.parseInt(liczbyWPliku[j]);
                    System.out.print(tabelaZad10[i][j] + " ");
                }
                System.out.println();
            }
        }

        //


    }
}

