package pd.dwuwymiarowe;

public class Main {
    public static void main(String[] args) {

        // ZAD 1 zadeklaruj tablice dwuwymiarowa nastpenie oblicz sume jej elementow

        int[][] tabelaZad1 = {{1, 2, 3}, {8, 4, 2}, {6, 7, 9}};
        int suma = 0;

        for (int i = 0; i < tabelaZad1.length; i++) {
            for (int j = 0; j < tabelaZad1[0].length; j++) {
                suma += tabelaZad1[i][j];
            }
        }
        System.out.println("suma wynosi: " + suma);

        // ZAD 2 przeszukaj tablice i zoabcz czy podany element w niej wystepuje

        System.out.println("\n");

        int element = 3;
        boolean wskaznik = false;

        for (int i = 0; i < tabelaZad1.length; i++) {
            for (int j = 0; j < tabelaZad1[0].length; j++) {
                if (tabelaZad1[i][j] == element) {
                    wskaznik = true;
                }
            }
        }

        if (wskaznik = true) {
            System.out.println(element + " wystepuje w tablicy");
        } else {
            System.out.println(element + " nie wystepuje w tablicy");
        }

        System.out.println("\n");

        // ZAD 3

    }
}
