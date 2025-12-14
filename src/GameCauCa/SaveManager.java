package GameCauCa;

import java.io.*;

public class SaveManager {
    private static final String SAVE_FILE = "save.dat";
    
    public static void save(Player player) {
        try (ObjectOutputStream oos = new ObjectOutputStream(new FileOutputStream(SAVE_FILE))) {
            oos.writeObject(player);
            System.out.println("Da luu game!");
        } catch (IOException e) {
            System.out.println("Luu khong thanh cong!");
        }
    }
    
    public static Player load() {
        try (ObjectInputStream ois = new ObjectInputStream(new FileInputStream(SAVE_FILE))) {
            System.out.println("Da mo game!");
            return (Player) ois.readObject();
        } catch (IOException | ClassNotFoundException e) {
            System.out.println("Khong tim thay file luu!");
            return null;
        }
    }
}
