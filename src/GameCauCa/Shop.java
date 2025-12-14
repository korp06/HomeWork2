package GameCauCa;

import java.util.HashSet;
import java.util.Scanner;
import java.util.Set;

public class Shop { 
    Stats s = new Stats();
    
    public void show(Player p) {
        System.out.println("\n--- Shop ---");
        System.out.println("Tien: " + p.getMoney());
        System.out.println("Moi: " + p.getBait());
        System.out.println("Can cau: " + p.getRod().getName());
        System.out.println("Level: " + p.getLevel());
        System.out.println("Stat points: " + p.getStatPoints());
        System.out.println("--------------------------");
        System.out.println("1. Mua moi (+5) - 10 tien");
        System.out.println("2. Mua Coca Cola (+10 Endurance) - 10 tien");
        System.out.println("3. Nang suc manh (+10) - 1 stat point");
        System.out.println("4. Nang suc ben (+10) - 1 stat point");
        System.out.println("5. Thoat shop");
    }
    
    public void handleShop(Player p, Scanner sc) {
        while (true) {
            show(p);
            System.out.print("Choose: ");
            int c = Main.readChoice(sc, 1, 5);
            
            if (c == 5) break;
            
            switch (c) {
                case 1:
                    System.out.print("Nhap so goi moi ban muon mua: ");
                    int packs = Main.readChoice(sc, 1, 100);
                    
                    int totalCost = packs * 10;
                    int totalBait = packs * 5;
                    
                    System.out.println("Tong tien: " + totalCost + " tien");
                    System.out.print("Xac nhan mua? (1 = Yes, 0 = No): ");
                    int confirm = Main.readChoice(sc, 0, 1);
                    
                    if (p.spendMoney(totalCost)) {
                        p.addBait(totalBait);
                        System.out.println("Da mua moi!");
                    } else System.out.println("Khong du tien!");
                    break;
                    
                case 2:
                    if (p.spendMoney(10)) {
                        p.getStats().recoverEndurance(10);
                        System.out.println("Da hoi suc ben!");
                    } else System.out.println("Khong du tien!");
                    break;
                    
                case 3:
                    if (p.useStatPoint()) {
                        p.getStats().increaseStrength();
                        System.out.println("Da nang cap suc manh!");
                    } else System.out.println("Khong du stat point!");
                    break;
                
                case 4:
                    if (p.useStatPoint()) {
                        p.getStats().increaseEndurance();
                        System.out.println("Da nang cap suc ben!");
                    } else System.out.println("Khong du stat point!");
                    break;
            }
        }
    }
}
