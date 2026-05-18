package baitap_quanlitaisan;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        
        AssetManager manager = new AssetManager();
        int choice;
        do {
            System.out.println("\n===== TECH ASSET =====");
            System.out.println("1. Nhập tài sản");
            System.out.println("2. Xuất báo cáo");
            System.out.println("3. Tìm kiếm");
            System.out.println("4. Sửa giá mua");
            System.out.println("5. Thoát");
            System.out.print("Chọn: ");
            choice = Integer.parseInt(sc.nextLine());
            switch (choice) {
                case 1:
                    System.out.println("1. Computer");
                    System.out.println("2. Network Device");
                    System.out.print("Chọn loại: ");
                    int type = Integer.parseInt(sc.nextLine());
                    System.out.print("Nhập mã tài sản: ");
                    String code = sc.nextLine();
                    System.out.print("Nhập tên tài sản: ");
                    String name = sc.nextLine();
                    System.out.print("Nhập giá mua: ");
                    double price = Double.parseDouble(sc.nextLine());
                    if (type == 1) {
                        System.out.print("Nhập RAM: ");
                        int ram = Integer.parseInt(sc.nextLine());
                        System.out.print("Nhập CPU: ");
                        String cpu = sc.nextLine();
                        Computer c = new Computer(code, name, price, ram, cpu);
                        manager.addAsset(c);
                        System.out.println("Đã thêm Computer!");
                    } else if (type == 2) {
                        System.out.print("Nhập số cổng kết nối: ");
                        int ports = Integer.parseInt(sc.nextLine());
                        NetworkDevice nd = new NetworkDevice(code, name, price, ports);
                        manager.addAsset(nd);
                        System.out.println("Đã thêm Network Device!");
                    }
                    break;
                case 2:
                    manager.report();
                    break;
                case 3:
                    System.out.println("1. Tìm theo mã");
                    System.out.println("2. Tìm theo giá");

                    System.out.print("Chọn: ");
                    int searchChoice = Integer.parseInt(sc.nextLine());
                    if (searchChoice == 1) {
                        System.out.print("Nhập mã: ");
                        String searchCode = sc.nextLine();
                        manager.search(searchCode);
                    } else if (searchChoice == 2) {
                        System.out.print("Nhập giá tối thiểu: ");
                        double minPrice =
                                Double.parseDouble(sc.nextLine());
                        manager.search(minPrice);
                    }
                    break;
                case 4:
                    System.out.print("Nhập mã tài sản: ");
                    String updateCode = sc.nextLine();
                    System.out.print("Nhập giá mới: ");
                    double newPrice =
                            Double.parseDouble(sc.nextLine());
                    manager.updatePrice(updateCode, newPrice);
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
