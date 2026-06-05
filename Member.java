import java.io.Serializable;

/*
 * Class Member merepresentasikan data anggota guild.
 * Implements Serializable agar objek dapat disimpan ke file biner.
 */
public class Member implements Serializable {

    private static final long serialVersionUID = 1L;

    String id;
    String nama;

    public Member(String id, String nama) {
        this.id = id;
        this.nama = nama;
    }
}