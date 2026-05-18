package baitap_quanlinhansu;

public class AdminStaff extends Staff implements ICapability {
    private double bonus;
    public AdminStaff(int id, String name, double baseSalary, double bonus) {
        super(id, name, baseSalary);
        this.bonus = bonus;
    }
    public void setBonus(double bonus) {
        this.bonus = bonus;
    }
    @Override
    public double calculateTotalSalary() {
        return baseSalary + bonus;
    }
    @Override
    public void checkPerformance() {
        System.out.println("Nhân viên hành chính được đánh giá qua hiệu suất làm việc.");
    }
    @Override
    public void displayInfo() {
        super.displayInfo();
        System.out.println("Thưởng: " + bonus);
        System.out.println("Tổng lương: " + calculateTotalSalary());
    }
}
