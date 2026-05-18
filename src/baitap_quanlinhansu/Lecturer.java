package baitap_quanlinhansu;

public class Lecturer extends Staff implements ICapability {
    private int teachingHours;
    public Lecturer(int id, String name, double baseSalary, int teachingHours) {
        super(id, name, baseSalary);
        this.teachingHours = teachingHours;
    }
    public void setTeachingHours(int teachingHours) {
        this.teachingHours = teachingHours;
    }
    @Override
    public double calculateTotalSalary() {
        return baseSalary + (teachingHours * 200000);
    }
    @Override
    public void checkPerformance() {
        System.out.println("Giảng viên được đánh giá qua số giờ giảng dạy.");
    }
    @Override
    public void displayInfo() {
        super.displayInfo();
        System.out.println("Số giờ dạy: " + teachingHours);
        System.out.println("Tổng lương: " + calculateTotalSalary());
    }
}
