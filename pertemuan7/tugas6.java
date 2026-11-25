package pertemuan7;

class Civitas {
    protected String nama;
    protected String status;

    public Civitas(String nama, String status) {
        this.nama = nama;
        this.status = status;
    }

    public void tampilkanData() {
        System.out.println("Nama: " + nama + " | Status: " + status + " (Civitas Akademika FT)");
    }
}

class Dosen extends Civitas {
    public Dosen(String nama) {
        super(nama, "Dosen");
    }
}

class Mahasiswa extends Civitas {
    public Mahasiswa(String nama) {
        super(nama, "Mahasiswa");
    }
}

class Staff extends Civitas {
    public Staff(String nama) {
        super(nama, "Staff");
    }
}

public class tugas6 {
    public static void jalankan() {
        Dosen dsn = new Dosen("Dr. Budi Santoso, M.T.");
        Mahasiswa mhs = new Mahasiswa("Muhammad Marza Ananda");
        Staff stf = new Staff("Siti Aminah, S.Kom.");

        dsn.tampilkanData();
        mhs.tampilkanData();
        stf.tampilkanData();
    }
}
