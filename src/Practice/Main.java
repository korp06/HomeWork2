package Practice;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        
        System.out.print("Nhap ma nhan vien: ");
        String id = sc.nextLine();
        System.out.print("Nhap ten nhan vien: ");
        String name = sc.nextLine();
        System.out.print("Nhap luong co ban: ");
        double basicSalary = Double.parseDouble(sc.nextLine());
        System.out.print("Nhap so ngay lam viec: ");
        int workingDays = Integer.parseInt(sc.nextLine());
        
        Employee e = new Employee(id, name, basicSalary, workingDays);
        
        System.out.println("\n--- Thong tin nhan vien ---");
        System.out.println("Ma: " + e.getId());
        System.out.println("Ten: " + e.getName());
        System.out.printf("Luong co ban: %.0f%n", e.getBasicSalary());
        System.out.printf("So ngay lam viec: %d%n", e.getWorkingDays());
        System.out.printf("Tong luong: %.1f%n", e.getTotalSalary());
        System.out.println("Xep loai: " + e.getRank());
        System.out.println("");
        Employee.companyInfo();
    }
}
