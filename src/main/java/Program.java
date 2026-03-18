import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.Scanner;

public class Program {
    public static void main(String[] args) {
        try {
            String szoveg = Files.readString(Path.of("src/adatok"), StandardCharsets.UTF_8);

            String[] szavak = szoveg.trim().split("\\s+");

            SzavakModell modell = new SzavakModell(szavak);

            System.out.println("\n1. feladat: Hány szó van?" + "\n\tVálasz: " + modell.szoDb() + "db");

            System.out.println("\n2. feladat: Leghosszabb szó?" + "\n\tVálasz: " + modell.leghosszabbSzo());

            System.out.println("\n3. feladat: Hányban van e?" + "\n\tVálasz: " + modell.eBetusSzavakDb());

            Scanner sc = new Scanner(System.in);

            System.out.print("\n4. feladat: Adj meg egy szót: ");
            String szo = sc.nextLine();

            System.out.println("\t1 szó első utolsó betű csere?" + "\n\tVálasz: " + modell.betuCsere(szo));

        } catch (IOException e) {
            System.out.println("Hiba");
        }

        /*
        1. feladat: Hány szó van?
        2. feladat: Leghosszabb szó?
        3. feladat: Hányban van "e"?
        4. feladat: 1 szó első utolsó betű csere?
        5. feladat: Van egyforma szó?
        6. feladat: Melyik betűből mennyi - adott szó
                                          - teljes szöveg
        */
    }
}