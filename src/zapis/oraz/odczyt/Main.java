package zapis.oraz.odczyt;

import java.io.*;
import java.util.Arrays;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) throws IOException {

        // File - odpowiada za przechowanie sciezki badz nazwy pliku
        // jesli podasz tylko sama nazwe pliku to plik zostanie pobrany z katalogu projektu
//        File plik = new File("pliczek_tekstowy");
//
//        if(!plik.exists()) {
//            plik.createNewFile();
//        }
//
//        // FileWriter - sluzy do zapisywania wartosci do pliku
//        FileWriter zapis = new FileWriter(plik, false); // append ->  if true, then bytes will be written to the end of the file rather than the beginning
//        zapis.write("Ala\nEwelina\nMonika\nPola\nLena\nPatryk\n");
//
//        // close
//        zapis.close();
//
//
//        // Scanner
//        Scanner scan = new Scanner(plik);
//
//        while(scan.hasNext()) {
//            System.out.println(scan.next());
//        }
//
//
//        System.out.println("\n");
//
//        // BufferedReader + FileReadera
//
//        // FileReader - sluzy do odczytania znak po znaku
//        // BufferedReader - sluzy do odczytania wiersz po wierszu
//
//        // FileReader fr = new FileReader(plik);
//        BufferedReader br = new BufferedReader(new FileReader(plik));
//
//        String wierszZPliku;
//
//
//        while((wierszZPliku = br.readLine()) != null) {
//            System.out.println(wierszZPliku);
//        }
//
//        System.out.println("\n");

        // Zapisz do pliku kilka nazw zwierzat, odczytaj je i wypisz te dane na konsoli

//        File plikTestowy = new File("zwierzeta-tekst");
//
//        if (!plikTestowy.exists()){
//            plikTestowy.createNewFile();
//        }
//
//        FileWriter zapisZwierzeta = new FileWriter(plikTestowy);
//        zapisZwierzeta.write("slon\nzebra\nlew\ntygrys\nlama\nkrowa\nwaz");
//        zapisZwierzeta.close();
//
//
//        BufferedReader br2 = new BufferedReader(new FileReader(plikTestowy));
//        String wiersztestowy;
////
////        while((wiersztestowy = br2.readLine()) != null){
////            System.out.println(wiersztestowy);
////        }
//
//        Scanner scanner = new Scanner(plikTestowy);
//
//        while (scanner.hasNext()){
//            scanner.nextLine();
//        }
//
//
//        System.out.println("\n");


        // Stwórzmy program ktory pozwala zapisac do pliku 3 imiona podane przez
        // uzytkownika. Nastepnie odczytajmy te imiona i
        // wyswietlmy najdluzsze z nich

//        Scanner skan = new Scanner(System.in);
//        System.out.println("wprowadz imie");
//        String imie1 = skan.next();
//        System.out.println("wprowadz imie");
//        String imie2 = skan.next();
//        System.out.println("wprowadz imie");
//        String imie3 = skan.next();
//
//        File plikImiona = new File("imiona");
//
//        FileWriter zapisImiona = new FileWriter(plikImiona);
//        zapisImiona.write(imie1 + "\n" + imie2 + "\n" + imie3);
//        zapisImiona.close();
//
//        BufferedReader odczyt = new BufferedReader(new FileReader(plikImiona));
//
//        // trojelementowa tablice stringow
//        String[] tab = new String[3];
//
//        for (int i = 0; i < tab.length; i++) {
//            tab[i] = odczyt.readLine();
//        }
//
//        System.out.println(Arrays.toString(tab));
//
//        String najdluzszy = tab[0];
//        String najkrotszy = tab[0];
//        for (String element : tab) {
//            if (najdluzszy.length() < element.length()) {
//                najdluzszy = element;
//            }
//            if (najkrotszy.length() < element.length()) {
//                najkrotszy = element;
//            }
//        }
//        System.out.println("najdluzsze imie to:" + najdluzszy);
//        System.out.println("najkrotsze imie to" + najkrotszy);

        //ZadDom

        // 1. Stworz plik z 10 liczbami, wczytaj je i przypisz do tablicy, wyswietl cala tablice

//        File liczby = new File("liczbyPlik");
//
//        if (!liczby.exists()) {
//            liczby.createNewFile();
//        }
//
////        FileWriter zapisZad1 = new FileWriter(liczby);
////        zapisZad1.write("1\n2\n3\n4\n5\n6\n7\n8\n9\n10");
////        zapisZad1.close();
//
//        BufferedReader bfzad1 = new BufferedReader(new FileReader(liczby));
//
//        int[] tablicaLiczb = new int[10];
//
//        for (int i = 0; i < tablicaLiczb.length; i++) {
//            tablicaLiczb[i] = Integer.parseInt(bfzad1.readLine());
//        }
//
//        for (int element : tablicaLiczb) {
//            System.out.println(element);
//        }

        //tabZad1[i] = Integer.parseInt(odczyt.bfzad1.readLine()); -> zmiana Stringa na Int


        // 2. Stworz plik slownik z kilkunastoma wyrazami. Wsrod tych wyrazów wsadz kilka
        // kurde, kurcze i kurka.
        // Program ma za zadanie kazdy wyraz brzydki zastapic **
        // i zapisac całosc do nowego pliku ktory sie nazywa slownikPoprawiony

//        File slownik = new File("slownik");
//        if (!slownik.exists()) {
//            slownik.createNewFile();
//        }
//
//        FileWriter zapisWs = new FileWriter(slownik); // false -> zmienia dane a nie dodaje nowe/ true -> dopisuje jeszcze raz
//        zapisWs.write("stadion\nmurawa\npilka\nmecz\nkurwa\njebac\npies\nsedzia\nkalosz\nrzucic\nrece\nnoga\npaski\nlagi\nopona\nkot\nkrowa\nszmata\nstadion\nkutas\ncipa\ndupa");
//        zapisWs.close();
//
//        File slownikPoprawiony = new File("slownikPoprawiony");
//
//        if (!slownikPoprawiony.exists()) {
//            slownikPoprawiony.createNewFile();
//        }
//
//        FileWriter zapisWsP = new FileWriter(slownikPoprawiony, false);
//
//        String odczytZad2;
//        BufferedReader bfZad2 = new BufferedReader(new FileReader(slownik));
//
////        String odczytSlownikPoprawiony;
////        BufferedReader bfSlownikPoprawiony = new BufferedReader(new FileReader(slownikPoprawiony));
//
//        String[] cenzurowaneSlowa = {"szmata", "kurwa", "ja pierdole", "jebac", "dupa", "cipa", "kutas"};
//
//        while ((odczytZad2 = bfZad2.readLine()) != null) {
//            for (String cenzura : cenzurowaneSlowa) {
//                // jesli odczytZad2 jest taka sama jak cenzura (nieuwzgledniajac wielkosci liter)
//                // to do odczytZad2 przypisujemy ****
//                if (odczytZad2.equalsIgnoreCase(cenzura)){
//                    odczytZad2 = "****";
//                }
//            }
//
//            zapisWsP.write(odczytZad2);
//            zapisWsP.write("\n");
//        }
//        zapisWsP.close();

//        while ((odczytSlownikPoprawiony = bfSlownikPoprawiony.readLine()) != null) {
//            System.out.println(odczytSlownikPoprawiony);
//        }


        // 3. W pliku tekstowym sa wyrazy. Wypisz te ktore sa palindromami np kajak, ala

        File palindromy = new File("palindromy");

        if (!palindromy.exists()) {
            palindromy.createNewFile();
        }

        FileWriter zapisZad3 = new FileWriter(palindromy);
        zapisZad3.write("maslo\nanna\nprzeszcep\nkajak\npalindrom\nuczelnia\nstatystyka\nlaboratorium\nala");
        zapisZad3.close();

        BufferedReader bfZad3 = new BufferedReader(new FileReader(palindromy));
        String palindrom;

        while ((palindrom = bfZad3.readLine()) != null) {
            if (palindrom.equals(new StringBuilder(palindrom).reverse().toString())) {
                System.out.println(palindrom);
            }

        }


//        FileReader czytanie = new FileReader("palindromy");
//        BufferedReader odczytanie = new BufferedReader(czytanie);
//
//        String wyraz;
//        boolean flaga;
//        int koniec;
//
//        // kajak dbccbd
//        while ((wyraz = odczytanie.readLine()) != null) {
//            flaga = true;
//            koniec = wyraz.length() - 1;// ostatni indeks slowa (za 1 razem)
//
//            for (int i = 0; i < wyraz.length() / 2; i++) {
//                if (wyraz.charAt(i) != wyraz.charAt(koniec)) {
//                    flaga = false;// nie jest palindromem
//                    break;
//                }
//                koniec--;
//            }
//
//            if (flaga) {
//                System.out.println(wyraz);
//            }
//        }


        // Stworz manualnie plik o nazwie imiona zapisz w nim dowalona liczbe imion damskich oraz meskich
        // napisz program ktory odczyta nasz plik z imionami oraz w rezultacie wypisze ile jest iomion  meskich oraz damskich

        BufferedReader odczyt = new BufferedReader(new FileReader("imiona.meskie.damskie"));
        String imie;
        int meskie = 0;
        int damskie = 0;

        while ((imie = odczyt.readLine()) != null) {
            if (imie.endsWith("a")) {
                damskie++;
            } else {
                meskie++;
            }
        }

        System.out.println("Ilosc damskich iomion w pliku to " + damskie + " ,a ilosc meskich iomion w pliku to " + meskie);


    }
}
