import java.io.*;
import java.util.ArrayList;

public class GuildSystem {
    public static void main(String[] args) {

        String filename = "guild_data.dat";

        // =========================
        // 🔥 PROSES SAVE (SERIALIZATION)
        // =========================
        ArrayList<Member> guildMembers = new ArrayList<>();

        guildMembers.add(new Member("A01", "Archer"));
        guildMembers.add(new Member("A02", "Knight"));
        guildMembers.add(new Member("A03", "Mage"));

        try (ObjectOutputStream oos = new ObjectOutputStream(
                new FileOutputStream(filename))) {

            oos.writeObject(guildMembers);
            System.out.println("Data berhasil disimpan ke " + filename);

        } catch (IOException e) {
            e.printStackTrace();
        }

        // =========================
        // 🔥 PROSES LOAD (DESERIALIZATION)
        // =========================
        try (ObjectInputStream ois = new ObjectInputStream(
                new FileInputStream(filename))) {

            // ⚠️ DOWNCASTING WAJIB (ArrayList<Member>)
            // Data dari file masih bertipe Object, harus dikembalikan ke bentuk asli
            @SuppressWarnings("unchecked")
            ArrayList<Member> loadedMembers = (ArrayList<Member>) ois.readObject();

            System.out.println("\n=== DATA HASIL LOAD ===");

            for (Member m : loadedMembers) {
                System.out.println("ID   : " + m.getId());
                System.out.println("Nama : " + m.getNama());
                System.out.println("-------------------");
            }

        } catch (IOException | ClassNotFoundException e) {
            e.printStackTrace();
        }
    }
}