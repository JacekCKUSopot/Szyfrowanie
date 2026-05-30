import java.util.Scanner;

/**
 * Program szyfrujący metodą Gaderypoluki
 */

public class Szyfrowanie {
    /**
     * Główna metoda
     * @param args - nie używane
     */
    public static void main(String[] args) {
        // wczytujemy szyfrowany napis
        String napis = wczytajNapis("Podaj tekst do zaszyfrowania: ");
        // szyfrujemy napis
        String zaszyfrowany = szyfruj(napis);
        // wypisujemy napis po zaszyfrowaniu
        System.out.printf("Napis %s po zaszyfrowaniu ma postać: %s\n", napis, zaszyfrowany);
        // odszyfrowujemy napis
        String odszyfrowany = szyfruj(zaszyfrowany);
        // wypisujemy odszyfrowany napis
        System.out.printf("Zaszyfrowany tekst %s po odszyfrowaniu ma postać %s\n", zaszyfrowany, odszyfrowany);
    }

    /**
     * Metoda szyfruj służąca do szyfrowania Gaderypoluki
     * @param napis - szyfrowany napis
     * @return - zaszyfrowany napis
     * @author - Jacek Uczeń
     */
    private static String szyfruj(String napis) {
        // kod szyfrujący
        final String KOD = "GADERYPOLUKI";
        // zamieniamy szyfrowany napis na wielkie litery
        napis = napis.toUpperCase(); // Program
        // tu znajdzie się zaszyfrowany napis
        String zaszyfrowany = "";
        // szyfrujemy napis literka po literce
        for (int i = 0; i < napis.length(); i++) {
            // odczytujemy literę
            char litera = napis.charAt(i);
            // szukamy litery w kodzie szyfrującym
            int pozycja = KOD.indexOf(litera);
            // jeżeli nie znajdziemy litery w kodzie szyfrującym
            // to dopisujemy ją do szyfrowanego ciągu
            if (pozycja < 0) zaszyfrowany += litera;
            else { // znaleźliśmy literę w kodzie szyfrującym
                // jeżeli w kodzie szyfrującym znaleciona litera jest na pozycji parzystej
                if (pozycja % 2 == 0) pozycja++; // jeżeli pozycja jest parzysta to weź następną literkę
                else pozycja--; // weź do zaszyfrowania poprzednią literkę
                // dodaj literę do zaszyfrowanego ciągu
                zaszyfrowany += KOD.charAt(pozycja);
            }
        }
        return zaszyfrowany;
    }


    /**
     * Metoda wczytująca napis z klawiatury
     * @param s - zachęta do wprowadzenia napisu
     * @return - wprowadzony z klawiatury napis
     * @author - Jacek Uczeń
     */
    private static String wczytajNapis(String s) {
        System.out.printf("%s", s);
        Scanner scanner = new Scanner(System.in);
        return scanner.nextLine();
    }
}