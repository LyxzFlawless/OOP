package PROJECTTOURJAV;


import java.util.ArrayList;

public class Tournament {

    protected String namaTurnamen;
    protected String namaGame;
    protected String tanggal;
    protected String jam;

    protected ArrayList<String> daftarTim =
        new ArrayList<>();

    // Constructor
    public Tournament(String namaTurnamen,
                      String namaGame,
                      String tanggal,
                      String jam) {

        this.namaTurnamen = namaTurnamen;
        this.namaGame = namaGame;
        this.tanggal = tanggal;
        this.jam = jam;
    }

    // Method menambahkan tim
    public void tambahTim(String namaTim) {
        daftarTim.add(namaTim);
    }

    // Method menampilkan informasi turnamen
    public void tampilkanInfo() {
        System.out.println("\n=== INFORMASI TURNAMEN ===");
        System.out.println("Nama Turnamen: " + namaTurnamen);
        System.out.println("Game: " + namaGame);
        System.out.println("Tanggal: " + tanggal);
        System.out.println("Jam: " + jam);

        System.out.println("Daftar Tim:");

        for (String tim : daftarTim) {
            System.out.println("- " + tim);
        }
    }
}

