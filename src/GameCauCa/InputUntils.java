package GameCauCa;

import java.util.Scanner;

public class InputUntils {
    public static int readChoice(Scanner sc, int min, int max) {
        while (true) {
            String input = sc.nextLine().trim();
            
            if (input.isEmpty()) {
                System.out.println("Ban chua nhap, hay nhap lai: ");
                continue;
            }
            
            try {
                int value = Integer.parseInt(input);
                if (value < min || value > max) {
                    System.out.println("Ban chi duoc nhap so tu " + min + " den " + max);
                } else {
                    return value;
                }
            } catch (NumberFormatException e) {
                System.out.println("Vui long nhap so hop le: ");
            }
        }
    }
}
