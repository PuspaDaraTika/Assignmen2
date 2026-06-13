import java.util.Scanner;

class Mahasiswa {
    String nama;
    String nim;
    String jurusan;
    private double ipk;

    public Mahasiswa(String nama, String nim, String jurusan, double ipk) {
        this.nama = nama;
        this.nim = nim;
        this.jurusan = jurusan;
        this.ipk = ipk;
    }

    public double getIpk() {
        return this.ipk;
    }

    public void setIpk(double ipk) {
        if (ipk >= 0.0 && ipk <= 4.0) {
            this.ipk = ipk;
        }
    }

    public String cekKelulusan() {
        return (this.ipk >= 3.00) ? "lulus" : "Belum Lulus";
    }

    public void tampilkanInfo() {
        System.out.println("Nama   : " + this.nama);
        System.out.println("NIM    : " + this.nim);
        System.out.println("Jurusan: " + this.jurusan);
        System.out.println("IPK    : " + String.format("%.2f", this.ipk));
        System.out.println("Status : " + this.cekKelulusan());
        System.out.println();
    }
}

public class Main {
    public static void main(String[] args) {
        Mahasiswa[] daftarMhs = new Mahasiswa[5];
        daftarMhs[0] = new Mahasiswa("Kawashima Narumi", "2440001", "Teknik Industri", 3.80);
        daftarMhs[1] = new Mahasiswa("Taguchi", "2440002", "Teknik Elektro", 3.78);
        daftarMhs[2] = new Mahasiswa("Hakuta", "2440003", "Teknik Informatika", 3.65);
        daftarMhs[3] = new Mahasiswa("Nemoto", "2440004", "Sistem Informasi", 3.70);
        daftarMhs[4] = new Mahasiswa("Kishida", "2440005", "Akuntansi", 3.65);

        Scanner input = new Scanner(System.in);
        System.out.println("Masukkan NIM mahasiswa yang ingin diupdate: ");
        String nimDicari = input.nextLine();
        System.out.println("Masukkan IPK baru: ");
        double ipkBaru = input.nextDouble();

        for (Mahasiswa mhs : daftarMhs) {
            if (mhs.nim.equals(nimDicari)) {
                mhs.setIpk(ipkBaru);
                System.out.println("Data berhasil diperbarui! \n\n === Data Mahasiswa ===");
                mhs.tampilkanInfo();
                break;
            }
        }
        input.close();

    }

}
