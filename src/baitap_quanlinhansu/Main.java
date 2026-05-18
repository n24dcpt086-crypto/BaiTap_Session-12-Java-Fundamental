package baitap_quanlinhansu;
import java.util.ArrayList;
import java.util.Scanner;
public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        ArrayList<Staff> staffList = new ArrayList<>();
        int choice;
        do {
            System.out.println("\n===== HỆ THỐNG EDUCAREER =====");
            System.out.println("1. Thêm nhân sự");
            System.out.println("2. Hiển thị danh sách");
            System.out.println("3. Cập nhật nhân sự");
            System.out.println("4. Xóa nhân sự");
            System.out.println("5. Thoát");
            System.out.print("Nhập lựa chọn: ");
            choice = Integer.parseInt(sc.nextLine());
            switch (choice) {
                case 1:
                    System.out.println("\n1. Giảng viên");
                    System.out.println("2. Nhân viên hành chính");
                    System.out.print("Chọn loại: ");
                    int type = Integer.parseInt(sc.nextLine());
                    System.out.print("Nhập ID: ");
                    int id = Integer.parseInt(sc.nextLine());
                    System.out.print("Nhập tên: ");
                    String name = sc.nextLine();
                    System.out.print("Nhập lương cơ bản: ");
                    double salary = Double.parseDouble(sc.nextLine());
                    if (type == 1) {
                        System.out.print("Nhập số giờ dạy: ");
                        int hours = Integer.parseInt(sc.nextLine());
                        Lecturer lecturer = new Lecturer(id, name, salary, hours);
                        staffList.add(lecturer);
                        System.out.println("Đã thêm giảng viên!");
                    } else if (type == 2) {
                        System.out.print("Nhập thưởng: ");
                        double bonus = Double.parseDouble(sc.nextLine());
                        AdminStaff admin = new AdminStaff(id, name, salary, bonus);
                        staffList.add(admin);
                        System.out.println("Đã thêm nhân viên hành chính!");
                    }
                    break;
                case 2:
                    if (staffList.isEmpty()) {
                        System.out.println("Danh sách trống!");
                    } else {
                        System.out.println("\n===== DANH SÁCH NHÂN SỰ =====");
                        for (Staff s : staffList) {
                            s.displayInfo();
                            System.out.println("-------------------");
                        }
                    }
                    break;
                case 3:
                    System.out.print("Nhập ID cần cập nhật: ");
                    int updateId = Integer.parseInt(sc.nextLine());
                    boolean foundUpdate = false;
                    for (Staff s : staffList) {
                        if (s.getId() == updateId) {
                            System.out.print("Nhập tên mới: ");
                            String newName = sc.nextLine();
                            System.out.print("Nhập lương mới: ");
                            double newSalary = Double.parseDouble(sc.nextLine());
                            s.setName(newName);
                            s.setBaseSalary(newSalary);
                            if (s instanceof Lecturer) {
                                System.out.print("Nhập số giờ dạy mới: ");
                                int newHours = Integer.parseInt(sc.nextLine());
                                ((Lecturer) s).setTeachingHours(newHours);
                            } else if (s instanceof AdminStaff) {
                                System.out.print("Nhập thưởng mới: ");
                                double newBonus = Double.parseDouble(sc.nextLine());
                                ((AdminStaff) s).setBonus(newBonus);
                            }
                            System.out.println("Cập nhật thành công!");
                            foundUpdate = true;
                            break;
                        }
                    }
                    if (!foundUpdate) {
                        System.out.println("Không tìm thấy ID!");
                    }
                    break;
                case 4:
                    System.out.print("Nhập ID cần xóa: ");
                    int deleteId = Integer.parseInt(sc.nextLine());
                    boolean foundDelete = false;
                    for (int i = 0; i < staffList.size(); i++) {
                        if (staffList.get(i).getId() == deleteId) {
                            staffList.remove(i);
                            System.out.println("Xóa thành công!");
                            foundDelete = true;
                            break;
                        }
                    }
                    if (!foundDelete) {
                        System.out.println("Không tìm thấy ID!");
                    }
                    break;
                case 5:
                    System.out.println("Thoát chương trình!");
                    break;
                default:
                    System.out.println("Lựa chọn không hợp lệ!");
            }
        } while (choice != 5);
    }
}
