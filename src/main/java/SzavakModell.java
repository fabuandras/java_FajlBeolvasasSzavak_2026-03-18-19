public class SzavakModell {
    private String[] szavak;

    public SzavakModell(String[] szavak) {
        this.szavak = szavak;
    }

    // 1.feladat: Hány szó van?
    public int szoDb() {
        return szavak.length;
    }

    // 2. feladat: Leghosszabb szó?
    public String leghosszabbSzo() {

        String leghosszabb = szavak[0];

        for (int i = 1; i < szavak.length; i++) {
            if (szavak[i].length() > leghosszabb.length()) {
                leghosszabb = szavak[i];
            }
        }
        return leghosszabb;
    }

    // 3. feladat: Hány szóban van "e"?
    public int eBetusSzavakDb() {

        int db = 0;

        for (int i = 0; i < szavak.length; i++) {
            if (szavak[i].contains("e")) {
                db++;
            }
        }
        return db;
    }

    // 4. feladat: 1 szó első utolsó betű csere?
    public String betuCsere(String szo) {

        if (szo.length() < 2) {
            return szo;
        }

        char elso = szo.charAt(0);
        char utolso = szo.charAt(szo.length() - 1);

        String kozep = szo.substring(1, szo.length() - 1);

        return utolso + kozep + elso;
    }
}
