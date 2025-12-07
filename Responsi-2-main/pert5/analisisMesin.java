class analisisMesin {
    public static void main(String[] args) {

        // Buat array untuk menyimpan berbagai jenis mesin
        defaultMesin[] list = new defaultMesin[5];

        // Isi array dengan objek mesinMotor
        // Isi array dengan objek mesinTraktor
        // Isi array dengan objek mesinTraktorListrik
        list[0] = new mesinMotor("Honda Supra X", 125, "Bebek");
        list[1] = new mesinTraktor("Kubota MX5200", 520, 5.0);
        list[2] = new mesinTraktorListrik("EcoTrac Z900", 300, 4.2, 70);
        list[3] = new mesinMotor("Yamaha R25", 250, "Sport");
        list[4] = new mesinTraktorListrik("Volta FarmX", 200, 3.5, 80);


        System.out.println("=== DATA MESIN MEGATECH ===");

        // Loop untuk menampilkan info masing-masing mesin
        for (defaultMesin m : list) {
            m.tampilInfo();
            System.out.println("Kategori: " + m.kategoriMesin());
            System.out.println("Performa: " + m.nilaiPerforma());
            System.out.println();
        }
        // Loop untuk menampilkan kategori dan performa

        System.out.println("=== SUARA MESIN ===");

        // Loop untuk menghasilkan suara tiap mesin (instanceof)
        for (defaultMesin m : list) {
            if (m instanceof mesinMotor) {
                ((mesinMotor) m).suaraMesin();
            } else if (m instanceof mesinTraktorListrik) {
                ((mesinTraktorListrik) m).suaraMesin();
            } else if (m instanceof mesinTraktor) {
                ((mesinTraktor) m).suaraMesin();
            }
        }

        System.out.println("\n=== MESIN PERFORMA TERTINGGI ===");

        // Logika menemukan mesin dengan performa tertinggi
        defaultMesin max = list[0];
        for (defaultMesin m : list) {
            if (m.nilaiPerforma() > max.nilaiPerforma()) {
                max = m;
            }
        }
        System.out.println(max.namaMesin + " -> " + max.nilaiPerforma());

        System.out.println("\n=== TOP 3 MESIN TERBAIK ===");

        // Logika sorting 3 performa tertinggi
        java.util.Arrays.sort(list, (a, b) -> Double.compare(b.nilaiPerforma(), a.nilaiPerforma()));

        for (int i = 0; i < 3; i++) {
            System.out.println((i + 1) + ". " + list[i].namaMesin + " -> " + list[i].nilaiPerforma());
        }
    }
}
