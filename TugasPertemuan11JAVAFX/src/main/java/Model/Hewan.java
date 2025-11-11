package Model;

import java.time.LocalDate;

public class Hewan {
    private String nama;
    private String jenis;
    private int umur;
    private LocalDate tanggal;

    public Hewan(String nama, String jenis, int umur, LocalDate tanggal) {
        this.nama = nama;
        this.jenis = jenis;
        this.umur = umur;
        this.tanggal = tanggal;
    }

    // constructor lama (optional, biar compatible kalau masih kepakai di tempat lain)
    public Hewan(String nama, String jenis, int umur) {
        this(nama, jenis, umur, null);
    }

    public String getNama() {
        return nama;
    }

    public void setNama(String nama) {
        this.nama = nama;
    }

    public String getJenis() {
        return jenis;
    }

    public void setJenis(String jenis) {
        this.jenis = jenis;
    }

    public int getUmur() {
        return umur;
    }

    public void setUmur(int umur) {
        this.umur = umur;
    }

    public LocalDate getTanggal() {
        return tanggal;
    }

    public void setTanggal(LocalDate tanggal) {
        this.tanggal = tanggal;
    }
}
