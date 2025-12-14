package GameCauCa;

import java.util.Random;
import java.util.Scanner;

public class Main {
    static Fish[] fishes = {
        new Fish("Ca 1kg", 1, 10),
        new Fish("Ca 2kg", 2, 20),
        new Fish("Ca 5kg", 5, 50),
        new Fish("Ca 10kg", 10, 100),
        new Fish("Ca 20kg", 20, 200),
        new Fish("Ca 50kg", 50, 500),
        new Fish("Ca 100kg", 100, 1000)
    };
    
    public static int readChoice(Scanner sc, int min, int max) {
        while (true) {
            String input = sc.nextLine().trim();

            if (input.isEmpty()) {
                System.out.print("Ban chua nhap, hay nhap lai:");
                continue;
            }

            try {
                int choice = Integer.parseInt(input);
                if (choice < min || choice > max) {
                    System.out.println("Ban chi duoc nhap tu " + min + " den " + max);
                } else {
                    return choice;
                }
            } catch (NumberFormatException e) {
                System.out.print("Vui long nhap mot so hop le:");
            }
        }
    }

    
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        Random rd = new Random();
        
        Player player = new Player();
        Shop shop = new Shop();
        RodShop rodShop = new RodShop();

            System.out.println("CHAO MUNG DEN VOI GameCauCa 2.0!");
        
        while (true) {
            System.out.println("\n----------------------");
            System.out.println("Tien: " + player.getMoney());
            System.out.println("Moi: " + player.getBait());
            System.out.println("Suc ben: " + player.getStats().getCurrentEndurance());
            System.out.println("Can cau: " + player.getRod().getName());
            System.out.println("Score: " + player.getScore());
            System.out.println("Level: " + player.getLevel());
            System.out.println("Rank: " + Rank.getRankByScore(player.getScore()).getTitle());
            System.out.println("------------------------");
            System.out.println("1. Cau ca");
            System.out.println("2. Cua hang");
            System.out.println("3. Cua hang can cau");
            System.out.println("4. Stats");
            System.out.println("5. Save game");
            System.out.println("6. Load game");
            System.out.println("7. Thoat game");
            System.out.print("Chon: ");
            
            int c = readChoice(sc, 1, 7);
            
            if (c == 7) break;
            
            if (c == 1) {
                if (player.getStats().getCurrentEndurance() <= 0) {
                    System.out.println("Ban dang met! Hay uong Coca Cola");
                    continue;
                }
                
                if (!player.useBait()) {
                    System.out.println("Ban khong co moi!");
                    continue;
                }
                
                player.getStats().consumeEndurance(10);
                int baseChance = 10;
                int totalChance = baseChance + player.getRod().getChanceBonus();
                
                int roll = rd.nextInt(100);
                Fish fish;
                
                if (roll < totalChance) {
                    int index = rd.nextInt(fishes.length / 2) + fishes.length / 2;
                    fish = fishes[index];
                } else {
                    fish = fishes[rd.nextInt(fishes.length / 2)];
                }
                
                if (player.getEffectiveStrength() >= fish.getRequiredStrength()) {
                    System.out.println("Bat duoc: " + fish.getName());
                    System.out.println("Nhan duoc: " + fish.getScore() + " score");
                    player.addFish(fish);
                } else {
                    System.out.println("Dut day cau! Ca qua manh! Ban can manh hon!");
                }
            }
            
            if (c == 2) {
                shop.handleShop(player, sc);
            }
            
            if (c == 3) {
                rodShop.handle(player, sc);
            }
            
            if (c == 4) {
                player.showStats();
            }
            
            if (c == 5) {
                SaveManager.save(player);
            }
            
            if (c == 6) {
                Player loaded = SaveManager.load();
                if (loaded != null) {
                    player = loaded;
                }
            }
        }
        
        System.out.println("Cam on da choi game!");
    }
}
