package PROJECTTOURJAV;


public class CampusTournament extends Tournament {

    private String wilayahKampus;

    public CampusTournament(String namaTurnamen,
                            String namaGame,
                            String tanggal,
                            String jam,
                            String wilayahKampus) {

        super(namaTurnamen, namaGame, tanggal, jam);
        this.wilayahKampus = wilayahKampus;
    }

    public void tampilkanJenis() {
        System.out.println("Jenis: Turnamen Kampus");
        System.out.println("Wilayah Kampus: " + wilayahKampus);
    }
}

