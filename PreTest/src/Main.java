class Mahasiswa {
    String nama;
    int umur;
    String jurusan;

    public Mahasiswa(String nama, int umur, String jurusan) {
        this.nama = nama;
        this.umur = umur;
        this.jurusan = jurusan;
    }

    public void tampilkanInfo() {
        System.out.println("Nama    : " + this.nama);
        System.out.println("Umur    : " + this.umur + " tahun");
        System.out.println("Jurusan : " + this.jurusan);
        System.out.println("------------------------------");
    }
}

public class Main {
    public static void main(String[] args) {
        
        Mahasiswa mhsBaru = new Mahasiswa("Budi Santoso", 20, "Teknik Informatika");
        
        Mahasiswa mhsLama = new Mahasiswa("Siti Aminah", 22, "Sistem Informasi");

        System.out.println("--- Data Mahasiswa Baru ---");
        mhsBaru.tampilkanInfo();

        System.out.println("--- Data Mahasiswa Lama ---");
        mhsLama.tampilkanInfo();
    }
}