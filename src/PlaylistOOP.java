/* === Identitas Kelompok ===
Muhammad Akbar Felda - 2902702656
Syarifah Jilan Dzikra - 2902704270
Panca Dio Sunjaya - 2902703311
Yoga Febrian - 2902703274 */

// class lagu untuk mempresentasikan setiap lagu
class Lagu {
    // menggunakan modifier private untuk atribut (enkapsulasi)
    private String judul;
    private String artis;
    private double durasi;

    // constructor untuk menginisialisasi data lagu
    public Lagu(String judul, String artis, double durasi) {
        this.judul = judul;
        this.artis = artis;
        this.durasi = durasi;
    }

    // getter untuk mengakses data private
    public String getJudul() {return judul;}
    public String getArtis() {return artis;}
    public double getDurasi() {return durasi;}

    // setter untuk modifikasi data private
    public void setJudul(String judul) {this.judul = judul;}
    public void setArtis(String artis) {this.artis = artis;}
    public void setDurasi(double durasi) {this.durasi = durasi;}

    // method untuk menampilkan data lagu
    public void tampilkanInfo() {
        System.out.println("Title: " + this.judul);
        System.out.println("Artist: " + this.artis);
        System.out.println("Duration: " + String.format("%.2f", this.durasi) + " minutes");
    }
}

// class user sebagai Inheritance
abstract class User {
    protected String username;

    public User(String username) {
        this.username = username;
    }

    public abstract void tampilkanAkses();
}

// class admin (child class)
class Admin extends User{
    public Admin(String username) {
        super(username);
    }

    @Override
    public void tampilkanAkses() {
        System.out.println("User: " + username + " (Role: Admin) - Akses: Kelola & Tambah Lagu");
    }

    //method untuk nambah lagu
    public int tambahLagu(Lagu[] playlist, int size, Lagu laguBaru) {
        if (size < playlist.length) {
            playlist[size] = laguBaru;
            System.out.println("Lagu '" + laguBaru.getJudul() + "' berhasil ditambahkan oleh Admin.");
            return size + 1;
        } else {
            System.out.println("Playlist penuh!");
            return size;
        }
    }
}

// class member (child class)
class Member extends User{
    public Member(String username) {
        super(username);
    }

    @Override
    public void tampilkanAkses() {
        System.out.println("User: " + username + " (Role: Member) - Akses: Lihat & Cari Lagu");
    }

    // method untuk melihat daftar lagu
    public void lihatDaftarLagu(Lagu[] playlist, int size) {
        System.out.println("\n--- Daftar Lagu (Dilihat oleh Member) ---");
        for (int i = 0; i < size; i++) {
            playlist[i].tampilkanInfo();
        }
    }

    //method mencari lagu berdasarkan judul
    public void cariLagu(Lagu[] playlist, int size, String judulLagu) {
        System.out.println("\nHasil Pencarian untuk: " + judulLagu);
        boolean ditemukan = false;
        for (int i = 0; i < size; i++) {
            if (playlist[i].getJudul().equalsIgnoreCase(judulLagu)) {
                playlist[i].tampilkanInfo();
                ditemukan = true;
                break;
            }
        }
        if (!ditemukan) System.out.println("Lagu tidak ditemukan.");
    }
}

// main class untuk mengeksekusi program
public class PlaylistOOP {
    public static void main(String[] args) {
        // menginisialisasi array untuk menyimpan data lagu dengan kapasitas 50
        Lagu[] playlist = new Lagu[50];
        int size = 0; // variabel size untuk jumlah lagu yang sudah ditambahkan ke dalam playlist

        //insialisasi User (Polymorphism)
        User newAdmin = new Admin("Reza Candika");
        User newMember = new Member("Syifa Anastasia");

        // menampilkan akses masing-masing role
        newAdmin.tampilkanAkses();
        newMember.tampilkanAkses();

        // Admin menambahkan lagu
        Admin adminAction = (Admin) newAdmin;
        size = adminAction.tambahLagu(playlist, size, new Lagu("Story of My Life", "One Direction", 4.05));
        size = adminAction.tambahLagu(playlist, size, new Lagu("Golden", "HUNTR/X:EJAE, Audrey Nuna & Rei Ami", 3.28));

        // Member melihat dan mencari lagu
        Member memberAction = (Member) newMember;
        memberAction.lihatDaftarLagu(playlist, size);
        memberAction.cariLagu(playlist, size, "Golden");
    }
}