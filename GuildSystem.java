import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.util.ArrayList;

public class GuildSystem {

    public static void main(String[] args) {

        // =========================
        // MEMBUAT DATA GUILD
        // =========================

        ArrayList<Member> guildMembers = new ArrayList<>();

        guildMembers.add(new Member("G001", "Yulya"));
        guildMembers.add(new Member("G002", "Yapri"));
        guildMembers.add(new Member("G003", "Juandi"));

        // =========================
        // SAVE DATA (SERIALIZATION)
        // =========================

        try (
                FileOutputStream fos =
                        new FileOutputStream("guild_data.dat");

                ObjectOutputStream oos =
                        new ObjectOutputStream(fos)
        ) {

            oos.writeObject(guildMembers);

            System.out.println("=== SAVE BERHASIL ===");
            System.out.println("Data Guild tersimpan ke guild_data.dat");

        } catch (Exception e) {

            System.out.println("Gagal menyimpan data!");
            e.printStackTrace();
        }

        // =========================
        // LOAD DATA (DESERIALIZATION)
        // =========================

        try (
                FileInputStream fis =
                        new FileInputStream("guild_data.dat");

                ObjectInputStream ois =
                        new ObjectInputStream(fis)
        ) {

        // DOWNCASTING
// Method readObject() mengembalikan tipe Object.
// Oleh karena itu hasil deserialization harus di-cast kembali
// menjadi ArrayList<Member> agar dapat digunakan sebagai
// koleksi Member dan mendukung Generic Member.
            @SuppressWarnings("unchecked")
            ArrayList<Member> loadedMembers =
                    (ArrayList<Member>) ois.readObject();

            System.out.println("\n=== DATA MEMBER GUILD ===");

            for (Member member : loadedMembers) {

                System.out.println(
                        "ID   : " + member.id +
                        "\nNama : " + member.nama +
                        "\n"
                );
            }

        } catch (Exception e) {

            System.out.println("Gagal memuat data!");
            e.printStackTrace();
        }
    }
}