import java.util.ArrayDeque;
import java.util.ArrayList;

public class ContohCollection {
    public static void main(String[] args) {
        
        // 1. IMPLEMENTASI ARRAYLIST
        ArrayList<String> listMahasiswa = new ArrayList<>();
        
        listMahasiswa.add("Ferdi");
        listMahasiswa.add("Budi");
        listMahasiswa.add("Siska");
        
        System.out.println("=== PENGGUNAAN ARRAYLIST ===");
        System.out.println("Daftar Mahasiswa: " + listMahasiswa);
        // Mengakses data berdasarkan index (posisi)
        System.out.println("Mahasiswa urutan ke-2: " + listMahasiswa.get(1));
        
        System.out.println(); // Spasi antar output

        // 2. IMPLEMENTASI ARRAYDEQUE
        // ArrayDeque cocok untuk sistem antrean (Masuk-Keluar)
        ArrayDeque<String> antreanKRS = new ArrayDeque<>();
        
        // Menambah antrean dari belakang
        antreanKRS.addLast("Antrean 1");
        antreanKRS.addLast("Antrean 2");
        
        // Menambah antrean di depan (Prioritas)
        antreanKRS.addFirst("Antrean Prioritas");

        System.out.println("=== PENGGUNAAN ARRAYDEQUE ===");
        System.out.println("Urutan Antrean saat ini: " + antreanKRS);
        
        // Mengambil (menghapus) elemen paling depan
        String diproses = antreanKRS.pollFirst();
        System.out.println("Sedang Diproses: " + diproses);
        System.out.println("Sisa Antrean: " + antreanKRS);
    }
}