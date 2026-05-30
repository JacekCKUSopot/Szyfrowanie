import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        String napis = wczytajNapis("Podaj tekst do zaszyfrowania: ");
        String zaszyfrowany = szyfruj(napis);
        System.out.printf("Napis %s po zaszyfrowaniu ma postać: %s\n", napis, zaszyfrowany);
        String odszyfrowany = szyfruj(zaszyfrowany);
        System.out.printf("Zaszyfrowany tekst %s po odszyfrowaniu ma postać %s\n", zaszyfrowany, odszyfrowany);


    }

    private static String szyfruj(String napis) {
        final String KOD = "GADERYPOLUKI";
        napis = napis.toUpperCase(); // Program
        String zaszyfrowany = "";
        for (int i = 0; i < napis.length(); i++) {
            char litera = napis.charAt(i);
            int pozycja = KOD.indexOf(litera);
            if (pozycja < 0) zaszyfrowany += litera;
            else {
                if (pozycja % 2 == 0) pozycja++; // jeżeli pozycja jest parzysta to weź następna literkę
                else pozycja--; // weź poprzednią literkę
                zaszyfrowany += KOD.charAt(pozycja);
            }
        }
        return zaszyfrowany;
    }

    private static String wczytajNapis(String s) {
        System.out.printf("%s", s);
        Scanner scanner = new Scanner(System.in);
        return scanner.nextLine();
    }
}