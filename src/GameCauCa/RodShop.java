package GameCauCa;

import java.util.Scanner;

public class RodShop {
    private Rod[] rods = {
        new Rod("Can tre", 0, 0, 0, 1),
        new Rod("Can go", 20, 10, 1000, 1),
        new Rod("Can sat", 50, 30, 2500, 1),
        new Rod("Can vang", 100, 50, 5000, 5),
        new Rod("Can hack", 9999999, 9999999, 0, 999)
    };
    
    public void show(Player p) {
        System.out.println("\n--- Cua hang can cau ---");
        System.out.println("Tien: " + p.getMoney());
        System.out.println("Level: " + p.getLevel());
        System.out.println("Can cau hien tai: " + p.getRod().getName());
        System.out.println("--------------------------");
        
        for (int i = 1; i < rods.length; i++) {
            Rod r = rods[i];
            System.out.println((i + 1) + "."
                    + r.getName()
                    + " | +" + r.getStrengthBonus() + " suc manh"
                    + " | Gia: " + r.getPrice()
                    + " | Level yeu cau: " + r.getRequiredLevel());
        }
        
        System.out.println((rods.length + 1) + ". Exit");
    }
    
    public void handle(Player p, Scanner sc) {
        while (true) {
            show(p);
            System.out.print("Chon can: ");
            int choice = Main.readChoice(sc, 1, rods.length + 1);

            if (choice == rods.length + 1) break;

            Rod selected = rods[choice - 1];

            if (p.getLevel() < selected.getRequiredLevel()) {
                System.out.println("Level qua thap!");
                continue;
            }

            if (!p.spendMoney(selected.getPrice())) {
                System.out.println("Khong du tien!");
                continue;
            }

            p.setRod(selected);
            System.out.println("Equiped: " + selected.getName());
        }
    }
}
