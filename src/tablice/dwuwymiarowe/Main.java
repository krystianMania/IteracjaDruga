package tablice.dwuwymiarowe;

import java.util.Arrays;
import java.util.Random;

public class Main {
    public static void main(String[] args) {

        /*
         *     2 4 1 9 5
         *     9 1 2 5 0
         *     3 4 2 5 4
         *     8 2 8 3 1
         */

        // deklaracja tablicy dwuwymiarowej 4 wiersze 5 kolumn
        int[][] macierz = new int[4][5];

        // ilosc wierszy
        System.out.println("Ilosc wierszy: " + macierz.length);

        // ilosc kolumn
        System.out.println("Ilosc kolumn: " + macierz[0].length);


        // przypisanie elementow do tablicy dwuwymiarowej
        macierz[0][0] = 2;
        macierz[0][1] = 4;
        macierz[0][2] = 1;
        macierz[0][3] = 9;
        macierz[0][4] = 5;

        macierz[1][0] = 9;
        macierz[1][1] = 1;
        macierz[1][2] = 2;
        macierz[1][3] = 5;
        macierz[1][4] = 0;

        macierz[2][0] = 3;
        macierz[2][1] = 4;
        macierz[2][2] = 2;
        macierz[2][3] = 5;
        macierz[2][4] = 4;

        macierz[3][0] = 8;
        macierz[3][1] = 2;
        macierz[3][2] = 8;
        macierz[3][3] = 3;
        macierz[3][4] = 1;

        System.out.println("\n");

        // petli for

        // petla zewnetrzna - iteruje po wierszach
        for (int i = 0; i < macierz.length; i++) {
            // petla wewnetrzna - iteruje po kolumnach
            for (int j = 0; j < macierz[i].length; j++) {
                System.out.print(macierz[i][j] + " ");
            }
            System.out.println();
        }

        System.out.println("\n");

        int[][] macierz2 = {{1, 2, 3}, {4, 5, 6}, {7, 8, 9}};

        // petla zewnetrzna - iteruje po wierszach
        for (int i = 0; i < macierz2.length; i++) {
            // petla wewnetrzna - iteruje po kolumnach
            for (int j = 0; j < macierz2[i].length; j++) {
                System.out.print(macierz2[i][j] + " ");
            }
            System.out.println();
        }

        System.out.println("\n");

        //Zadeklaruj tablice dwuwymiarowa 4x6 typu String. Przypsiz do niej kilka elementów,
        //wypisz jej liczbe wierszy i liczbę kolumn, wypisz jakis przykladowy wyraz Wypisz cała macierz

        String[][] zad1 = {
                {"adasd", "asdasfd", "dsadd", "dsadasf"},
                {"dasfsdf", "sfdggdfgfd", "sfdfsdf", "dfkhkfg"},
                {"sfgdfg", "fssdgffsd", "gdfhddh", "YWYUEFDS"},
                {"asdsfdsf", "sffggfd", "adsfdsfsd", "pertiire"}
        };

        System.out.println("liczba wierszy to " + zad1.length);
        System.out.println("\n");
        System.out.println("liczba kolumn to" + zad1[0].length);
        System.out.println("\n");

        for (int i = 0; i < zad1.length; i++) {
            for (int j = 0; j < zad1[i].length; j++) {
                System.out.print(zad1[i][j] + " ");
            }
            System.out.println();
        }


        // Zadeklaruj macierz 6x6 i wypełnij ja liczbami od 10 w gore
        // policzyc sume wszystkich elementow w macierzy

        int[][] macierz6x6 = new int[6][6];
        int wypelniacz = 10;

        for (int i = 0; i < macierz6x6.length; i++) {
            for (int j = 0; j < macierz6x6[0].length; j++) {
                macierz6x6[i][j] = wypelniacz;
                wypelniacz++;
            }
        }

        System.out.println("\n");

        for (int i = 0; i < macierz6x6.length; i++) {
            for (int j = 0; j < macierz6x6[0].length; j++) {
                System.out.print(macierz6x6[i][j] + " ");
            }

            System.out.println();
        }

        System.out.println("\n");

        // Napisz petle ktora wyswietli powyzsza tablice ale odwrotnie czyli od ostatniego indeksu (45-10)
        int suma = 0;

        for (int i = macierz6x6.length - 1; i >= 0; i--) {
            for (int j = macierz6x6[i].length - 1; j >= 0; j--) {
                System.out.print(macierz6x6[i][j] + " ");
                suma += macierz6x6[i][j];
            }
            System.out.println();
        }

        System.out.println("Suma wynosi: " + suma);

        System.out.println("\n");

        // wypisz z powyzszej macierzy przekatna od lewej górnej do prawej dolnej

        // czyli element z tablicy bedziemy wyswietlac tylko wtedy gdy i == j

        for (int i = macierz6x6.length - 1; i >= 0; i--) {
            for (int j = macierz6x6[i].length - 1; j >= 0; j--) {
                if (i == j) {
                    System.out.print(macierz6x6[i][j] + " ");
                } else {
                    System.out.print("   ");
                }
            }
            System.out.println();
        }
        System.out.println("\n");

        //ZAD DOM

        System.out.println("ZAD DOM");
        System.out.println("\n");

        //1. Stwórzmy macierz 4x4 i wpiszmy do niej liczby podzielne przez 3 zaczynajac od 10.

        System.out.println("ZAD 1");
        System.out.println("\n");

        int[][] macierz4x4 = new int[4][4];
        int liczbawypelniajca = 10;

        for (int i = 0; i < macierz4x4.length; i++) {
            for (int j = 0; j < macierz4x4[0].length; j++) {
                if(liczbawypelniajca % 3 == 0) {
                    macierz4x4[i][j] = liczbawypelniajca;
                } else {
                    j--;
                }
                liczbawypelniajca++;
            }
        }

        for (int i = 0; i < macierz4x4.length; i++) {
            for (int j = 0; j < macierz4x4[0].length; j++) {
                System.out.print(macierz4x4[i][j] + " ");
            }
            System.out.println();
        }

        System.out.println("\n");




        /* 2.
		 *  Następnie wypisz macierz w ten sposób, że liczby podzielne przez 4 wypisujemy,
	        a jezeli nie to wstawiamy w ich miejsce liczbę -1 i tez ja wypisujemy.
		 */
        System.out.println("ZAD 2");
        System.out.println("\n");


        for (int i = 0; i < macierz4x4.length; i++) {
            for (int j = 0; j < macierz4x4[0].length; j++) {
                if (macierz4x4[i][j] % 4 != 0) {
                    macierz4x4[i][j] = -1;
                }
                System.out.print(macierz4x4[i][j] + " ");
            }
            System.out.println();
        }
        System.out.println("\n");


        //3. * zadeklaruj macierz o wymiarach 5x8, wypelnij ja liczbami losowymi z zakresu   (Random)
        // 10-90 oraz znajdz element min i max

        System.out.println("ZAD 3");
        System.out.println("\n");

        int[][] macierz5x8 = new int[5][8];
        Random generator = new Random();

        for (int i = 0; i < macierz5x8.length; i++) {
            for (int j = 0; j < macierz5x8[0].length; j++) {
                macierz5x8[i][j] = generator.nextInt(81)+10; // od 0 do liczby mniejszej podanej w nawiasie (<)
                System.out.print(macierz5x8[i][j] + " ");
            }
            System.out.println();
        }

        int max = macierz5x8[0][0];
        int min = macierz5x8[0][0];

        for (int i = 0; i < macierz5x8.length; i++) {
            for (int j = 0; j < macierz5x8[0].length; j++) {
                if (macierz5x8[i][j] > max) {
                    max = macierz5x8[i][j];
                }
                if (macierz5x8[i][j] < min) {
                    min = macierz5x8[i][j];
                }
            }
        }
        System.out.println();

        System.out.println("najmniejsza wartosc macierzy5x8 to: " + min + " ,a najwieksza wartosc to: " + max);


        // TODO: JOptionPane - tworzenie okien dialogowych GUI


    }
}
