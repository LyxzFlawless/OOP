package PROJECTTOURJAV;

import java.util.Scanner;

public class Main {

    static Scanner input = new Scanner(System.in);

    public static void main(String[] args) {

        System.out.println("=== ESPORTS TOURNAMENT SYSTEM ===");

        System.out.print("Nama Turnamen: ");
        String namaTurnamen = input.nextLine();

        System.out.print("Nama Game: ");
        String namaGame = input.nextLine();

        System.out.print("Tanggal Turnamen: ");
        String tanggal = input.nextLine();

        System.out.print("Jam Mulai: ");
        String jam = input.nextLine();

        System.out.print("Wilayah Kampus: ");
        String wilayah = input.nextLine();

        // Membuat objek turnamen
        CampusTournament turnamen =
            new CampusTournament(
                namaTurnamen,
                namaGame,
                tanggal,
                jam,
                wilayah
            );

        // Input jumlah tim
        System.out.print("\nJumlah Tim: ");
        int jumlahTim = input.nextInt();
        input.nextLine();

        // Input nama tim
        for (int i = 1; i <= jumlahTim; i++) {

            System.out.print("Nama Tim " + i + ": ");
            String namaTim = input.nextLine();

            turnamen.tambahTim(namaTim);
        }

        // Menampilkan informasi turnamen
        turnamen.tampilkanInfo();
        turnamen.tampilkanJenis();

        input.close();
    }
}
