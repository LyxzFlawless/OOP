package PROJECTTOURJAV;


public class RegularTournament extends Tournament {

    public RegularTournament(String namaTurnamen,
                             String namaGame,
                             String tanggal,
                             String jam) {

        super(namaTurnamen, namaGame, tanggal, jam);
    }

    public void tampilkanJenis() {
        System.out.println("Jenis: Turnamen Umum");
    }
}

