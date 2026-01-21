package okna.dialogowe;

import javax.swing.*;
import java.util.Arrays;
import java.util.Random;

public class Main {
    public static void main(String[] args) {

        // WYSWIETLANIE INFORMACJI

        //czysta infromacja
        // BUDOWA            (rodzicielski plik)  (co sie wyswietla)  (tytul=?nazwa)  (typ okienka)
        //JOptionPane.showMessageDialog(null, "to jest info", "informacja", JOptionPane.PLAIN_MESSAGE);

        //wiadomosc informacyjna
        // rozni sie symbolem
        //JOptionPane.showMessageDialog(null, "wiecej informacji", "informacja", JOptionPane.INFORMATION_MESSAGE);

        //wiadomosc pytajaca
        //JOptionPane.showMessageDialog(null, "dlaczego tak robisz", "informacja", JOptionPane.QUESTION_MESSAGE);

        //wiadomosc ostrzegajaca
//        while (true) {
//            JOptionPane.showMessageDialog(null, "masz wirusa", "informacja", JOptionPane.WARNING_MESSAGE); // wykonuje sie bez konca
//        }

        //wiadomosc bledowa
        //JOptionPane.showMessageDialog(null, "bledne dane", "informacja", JOptionPane.ERROR_MESSAGE);

        //WIADOMOSCI POTWIERDZAJCE 60 tki

        //int odpowiedz = System.out.println(JOptionPane.showConfirmDialog(null, "kodujesz dzisiaj?", "tytul",JOptionPane.YES_NO_CANCEL_OPTION));  java: incompatible types: void cannot be converted to int

        //System.out.println(JOptionPane.showConfirmDialog(null, "kodujesz dzisiaj?", "tytul",JOptionPane.YES_NO_CANCEL_OPTION));
        // yes == 0, no == 1, cancel == 2; x(escape) == -1


        //WIADOMOSCI WYMAGAJACE ODPOWIEDZI

        //String imie = JOptionPane.showInputDialog("jak masz na imie");

        //POLACZENIE WSZYTSKIEGO

//
//        JOptionPane.showOptionDialog(
//                null,
//                "jestes gitem",
//                "tajna wiadomosc",
//                JOptionPane.YES_NO_CANCEL_OPTION, okienko i dostepne odpowiedzi
//                JOptionPane.INFORMATION_MESSAGE, typ okienka
//                null, wlasna ikona
//                null, domyslne czy wlasne
//                null); wartosc poczatkowa

        //1 napisz program ktory na podstawie twojej odpowiedzi wyswietli odpowiednie nkomunikaty

//       String[] komunikaty = {"tak, oczywiscie", "nie, lubie zjesc makowca", "???"};
//
//       int waznaOdpowiedz = JOptionPane.showOptionDialog(
//                null,
//                "jestes gitem?",
//                "tajna wiadomosc",
//                JOptionPane.YES_NO_CANCEL_OPTION,
//                JOptionPane.QUESTION_MESSAGE,
//                null,
//                komunikaty,
//               0);
//
//       if (waznaOdpowiedz == 0){
//           JOptionPane.showMessageDialog(null, "bardzo dobrze, niech tak sie trzyma", "info", JOptionPane.INFORMATION_MESSAGE);
//       } else if (waznaOdpowiedz == 1) {
//           JOptionPane.showMessageDialog(null, "chlopaki cie dojada", "ostrzezenie", JOptionPane.WARNING_MESSAGE);
//       } else if (waznaOdpowiedz == 2) {
//           JOptionPane.showMessageDialog(null, "lepiej sie zdecyduj", "error", JOptionPane.ERROR_MESSAGE);
//       }

        //2 napisz loterie ktora wybiera 2 losowe liczby calkowite w przedziale 1-10 wykorzystujac JOptionPane

//        int[] szczesliwaLiczba = new int[2];
//        Random generator = new Random();
//        boolean wygrana = false;
//
//        for (int i = 0; i < szczesliwaLiczba.length; i++) {
//            szczesliwaLiczba[i] = generator.nextInt(11);
//        }
//        System.out.println(Arrays.toString(szczesliwaLiczba));
//
//        int wybranaLiczba = Integer.parseInt(JOptionPane.showInputDialog("podaj liczbe z przedzialu [0,10]"));
//
//        for (int liczba : szczesliwaLiczba) {
//            if (liczba == wybranaLiczba) {
//                wygrana = true;
//            }
//        }
//
//
//        if (wygrana == true) {
//            JOptionPane.showMessageDialog(null, "Brawo wygrales!!!", "Wiadomosc", JOptionPane.INFORMATION_MESSAGE);
//        } else {
//            JOptionPane.showMessageDialog(null, "Niestety przegrales", "Wiadomosc", JOptionPane.INFORMATION_MESSAGE);
//        }
//
//        System.out.println("\n");

        //3 sprawdz czy w macierzy wystepuje dana liczba podana w okienku gui

//        Random generator = new Random();
//        int[][] macierz3x3 = new int[3][3];
//        int sprawdzanaLiczba = Integer.parseInt(JOptionPane.showInputDialog("podaj sprawdzana liczbe [0,30]"));
//        boolean wystepuje = false;
//
//        for (int i = 0; i < macierz3x3.length; i++) {
//            for (int j = 0; j < macierz3x3[0].length; j++) {
//                macierz3x3[i][j] = generator.nextInt(31);
//                System.out.print(macierz3x3[i][j] + " ");
//                if (macierz3x3[i][j] == sprawdzanaLiczba) {
//                    wystepuje = true;
//                }
//            }
//            System.out.println();
//        }
//
//
//        if (wystepuje == true) {
//            JOptionPane.showMessageDialog(null, "podana liczba jest w macierzy", "info o liczbie", JOptionPane.INFORMATION_MESSAGE);
//        } else {
//            JOptionPane.showMessageDialog(null, "podana liczba nie wystepuje w macierzy", "info o liczbie", JOptionPane.INFORMATION_MESSAGE);
//        }
//
//        System.out.println("\n");

        //4 napisz program gdzie uzytkownik wprowadza liczby, jesli nie wprowadzi poprawnego znaku wyswietl komunikat o bledzie

//        int wprowadzLiczbe1 = Integer.parseInt(JOptionPane.showInputDialog("wprowadz liczbe"));
//        String znakDzialania = JOptionPane.showInputDialog("wprowadz znak dzialania (+; -; /; *;)");
//        int wprowadzLiczbe2 = Integer.parseInt(JOptionPane.showInputDialog("wprowadz druga liczbe"));
//
//        if (znakDzialania.equals("+")){
//            JOptionPane.showMessageDialog(null, "wynik to " + (wprowadzLiczbe1 + wprowadzLiczbe2), "wynik",JOptionPane.INFORMATION_MESSAGE);
//        } else if (znakDzialania.equals("-")) {
//            JOptionPane.showMessageDialog(null, "wynik to " + (wprowadzLiczbe1 - wprowadzLiczbe2), "wynik",JOptionPane.INFORMATION_MESSAGE);
//        } else if (znakDzialania.equals("*")) {
//            JOptionPane.showMessageDialog(null, "wynik to " + (wprowadzLiczbe1 * wprowadzLiczbe2), "wynik",JOptionPane.INFORMATION_MESSAGE);
//        } else if (znakDzialania.equals("/") && wprowadzLiczbe2 != 0) {
//            JOptionPane.showMessageDialog(null, "wynik to " + (wprowadzLiczbe1 / wprowadzLiczbe2), "wynik",JOptionPane.INFORMATION_MESSAGE);
//        }else {
//            JOptionPane.showMessageDialog(null, "bledne dane popatrz czy druga liczba nie jest zerem, albo czy znak dzialania juest dostepny", "wynik",JOptionPane.ERROR_MESSAGE);
//        }

        //--------------------------------ZAJECIA---------------------------------------

        // 1. Wprowadz za pomoca okienka dialogowego jakis napis. Jesli jego dlugosc jest
        // wieksza niz 15, wyswietl
        // za pomoca okienka napis ze jest za dlugi tekst, a jesli nie to wyswietl ze
        // jest ok.

//        String napis = JOptionPane.showInputDialog("podaj napis");
//        if (napis.length() > 15){
//            JOptionPane.showMessageDialog(null, "za dlugi tekst", "okienko", JOptionPane.INFORMATION_MESSAGE);
//        } else  {
//            JOptionPane.showMessageDialog(null, "jest ok", "okienko", JOptionPane.INFORMATION_MESSAGE);
//        }


        // 2. Za pomoca JOPtionPane wczytaj 3 liczby i wyswietl ta ktora jest najwieksza
//
//        int liczba1 = Integer.parseInt(JOptionPane.showInputDialog("podaj liczbe1"));
//        int liczba2 = Integer.parseInt(JOptionPane.showInputDialog("podaj liczbe2"));
//        int liczba3 = Integer.parseInt(JOptionPane.showInputDialog("podaj liczbe3"));
//
//        String komunikat = "Najwieksza liczba wynosi: ";
//
//        if (liczba1 > liczba2 && liczba1 > liczba3) {
//            System.out.println(komunikat + liczba1);
//        } else if (liczba2 > liczba3 && liczba2 > liczba1) {
//            System.out.println(komunikat + liczba2);
//        } else {
//            System.out.println(komunikat + liczba3);
//        }

        // 3. Za pomoc JOptionpane (confrim dialog) zadaj pytanie uzytkownikowi o to czy
        // chce zlozyc zamowienie.
        // W zaleznosci od zaznaczonej odpowiedzi wyswietl odpowiedni napis

//        int liczba = JOptionPane.showConfirmDialog(null, "czy chcesz zlozyc zamowienie", "pytanie",JOptionPane.YES_NO_OPTION);
//
//        if (liczba == 0){
//            JOptionPane.showMessageDialog(null, "zaraz cie przekierujemy", "info", JOptionPane.INFORMATION_MESSAGE);
//        } else if (liczba == 1) {
//            JOptionPane.showMessageDialog(null, "dlaczego nie sa super promocje", "info", JOptionPane.INFORMATION_MESSAGE);
//        }else {
//            JOptionPane.showMessageDialog(null, "nie dokonanao wyboru", "info", JOptionPane.ERROR_MESSAGE);
//        }


        // Uzytkownik wybiera dwie opcje, tak lub nie dopoki nie nacisnie cancel. Policz
        // czy uzytkownik wybral wiecej razy tak, nie czy bylo ich tyle samo

//        int liczniYes = 0;
//        int licznikNO = 0;
//
//        while (true) {
//            int wybor = JOptionPane.showConfirmDialog(null, "bla bla", "info", JOptionPane.YES_NO_CANCEL_OPTION);
//            // taka petle mozna przerwac slowem kluczowym: break;
//            if (wybor == 0){
//                liczniYes++;
//            } else if (wybor == 1) {
//                licznikNO++;
//            }else {
//                break;
//            }
//        }
//
//        System.out.println("ilosc klikniec tak: " + liczniYes);
//        System.out.println("ilosc klikniec nie: " + licznikNO);


        // Za pomoca JOPtionpane uzytkwonik podaje imiona. Dopoki nie poda tomek to moze
        // je wprowadzac dalej i wypisujemy je na konsoli
        // Gdy wpisze Tomek przerywamy wprowadzanie i podajemy komunikat w okienku
        // dialogowym ze wpisano brzydkie imie.

//        while (true){
//            String imie = JOptionPane.showInputDialog(null, "podaj imie", "imie", JOptionPane.QUESTION_MESSAGE);
//            if (imie.equalsIgnoreCase("Tomek")){
//                JOptionPane.showMessageDialog(null, "podano brzydkie imie", "error", JOptionPane.ERROR_MESSAGE);
//                break;
//            }else {
//                System.out.println(imie);
//            }
//        }



        // Uzytkownik podaje najpierw ile liczb chce zsumowac, a potem podaje te liczby,
        // wypiszmy sume tych, ich srednia arytmetyczna,
        // najwieksza liczbe, najmniejsza liczbe.

//        int liczba = Integer.parseInt(JOptionPane.showInputDialog("podaj ile liczb chcesz zsumowac"));
//        int[] liczby = new int[liczba];
//
//
//        for (int i = 0; i < liczby.length; i++) {
//            liczby[i] = Integer.parseInt(JOptionPane.showInputDialog("podaj liczbe"));
//        }
//
//        System.out.println(Arrays.toString(liczby));
//
//        int suma = 0;
//        int max = liczby[0];
//        int min = liczby[0];
//
//        for (int i = 0; i < liczby.length; i++){
//            suma += liczby[i];
//            if (max < liczby[i]){
//                max = liczby[i];
//            }
//            if (min > liczby[i]){
//                min = liczby[i];
//            }
//        }
//
//        double srednia = (double) suma / liczby.length;

        // Wpisujemy imiona za pomoca JOPtionPane tak dlugo az uzytkownik nie
        // zrezygnuje. Przypisujemy te wartosci do wczesniej utworzonej
        // zmiennej typu String, wyswietlamy ja na koncu


        while (true){
            String imie = JOptionPane.showInputDialog("wprowadz imie");
            if (imie == null){
                break;
            } else {
                JOptionPane.showMessageDialog(null, imie);
            }
        }




        // TODO: Nastepne zajecia to będą: METODY
        //1. Czym są metody?
        //2. Zapoznaj się z metodą void
        //3. Zapoznaj się z metodą która zwraca deklarowany typ np. String, int, double
        //4. Na czym polega podawanie parametrów do metody?
        //bonus task: Czym jest przeciążanie metod




    }
}
