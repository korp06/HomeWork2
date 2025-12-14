package Practice;

public class Employee {
    String id, name;
    double basicSalary;
    int workingDays;

    public Employee(String id, String name, double basicSalary, int workingDays) {
        this.id = id;
        this.name = name;
        this.basicSalary = basicSalary;
        this.workingDays = workingDays;
    }
    
    //Tính lương 1 tháng
    public double getTotalSalary() {
        double salaryPerDay = basicSalary / 26;
        return salaryPerDay * (double)workingDays;
    }
    
    //Xếp loại nhân viên
    public String getRank() {
        String a = "Excellent";
        String b = "Good";
        String c = "Average";
        if (workingDays >= 26) return a;
        else if (workingDays >= 22 && workingDays < 26) return b;
        else return c;
    }
    
    //In ra infor công ty
    public static void companyInfo() {
        System.out.println("Cong ty Funnycode Software");
    }

    public String getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public double getBasicSalary() {
        return basicSalary;
    }

    public int getWorkingDays() {
        return workingDays;
    } 
}
